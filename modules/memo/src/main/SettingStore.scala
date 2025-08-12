package lila.memo

import scala.util.matching.Regex
import scala.util.Try
import reactivemongo.api.bson.BSONHandler

import lila.db.dsl._
import play.api.data._, Forms._

final class SettingStore[A: BSONHandler: SettingStore.StringReader: SettingStore.Formable] private (
    coll: Coll,
    val id: String,
    val default: A,
    val text: Option[String],
    persist: Boolean,
    init: SettingStore.Init[A],
    onSet: A => Funit
)(implicit ec: scala.concurrent.ExecutionContext) {

  import SettingStore.{ dbField, ConfigValue, DbValue }

  private var value: A = default

  def get(): A = value

  def set(v: A): Funit = {
    value = v
    persist ?? coll.update.one(dbId, $set(dbField -> v), upsert = true).void
  } >> onSet(v)

  def form: Form[_] = implicitly[SettingStore.Formable[A]] form value

  def setString(str: String): Funit = (implicitly[SettingStore.StringReader[A]] read str) ?? set

  private val dbId = $id(id)

  persist ?? coll.primitiveOne[A](dbId, dbField) map2 { (v: A) =>
    value = init(ConfigValue(default), DbValue(v))
  }
}

object SettingStore {

  case class ConfigValue[A](value: A)
  case class DbValue[A](value: A)

  type Init[A] = (ConfigValue[A], DbValue[A]) => A

  final class Builder(db: lila.db.Db, config: MemoConfig)(implicit ec: scala.concurrent.ExecutionContext) {
    val coll = db(config.configColl)
    def apply[A: BSONHandler: StringReader: Formable](
        id: String,
        default: A,
        text: Option[String] = None,
        persist: Boolean = true,
        init: Init[A] = (_: ConfigValue[A], db: DbValue[A]) => db.value,
        onSet: A => Funit = (_: A) => funit
    ) = new SettingStore[A](coll, id, default, text, persist = persist, init = init, onSet = onSet)
  }

  final class StringReader[A](val read: String => Option[A])

  object StringReader {
    implicit val booleanReader: lila.memo.SettingStore.StringReader[Boolean] = new StringReader[Boolean]({
      case "on" | "yes" | "true" | "1"  => true.some
      case "off" | "no" | "false" | "0" => false.some
      case _                            => none
    })
    implicit val intReader: lila.memo.SettingStore.StringReader[Int]                          = new StringReader[Int](_.toIntOption)
    implicit val floatReader: lila.memo.SettingStore.StringReader[Float]                        = new StringReader[Float](_.toFloatOption)
    implicit val stringReader: lila.memo.SettingStore.StringReader[String]                       = new StringReader[String](some)
    def fromIso[A](iso: lila.common.Iso[String, A]) = new StringReader[A](v => iso.from(v).some)
  }

  object Strings {
    val stringsIso                  = lila.common.Iso.strings(",")
    implicit val stringsBsonHandler: reactivemongo.api.bson.BSONHandler[lila.common.Strings] = lila.db.dsl.isoHandler(stringsIso)
    implicit val stringsReader: lila.memo.SettingStore.StringReader[lila.common.Strings]      = StringReader.fromIso(stringsIso)
  }
  object UserIds {
    val userIdsIso                  = lila.common.Iso.userIds(",")
    implicit val userIdsBsonHandler: reactivemongo.api.bson.BSONHandler[lila.common.UserIds] = lila.db.dsl.isoHandler(userIdsIso)
    implicit val userIdsReader: lila.memo.SettingStore.StringReader[lila.common.UserIds]      = StringReader.fromIso(userIdsIso)
  }
  object Ints {
    val intsIso                  = lila.common.Iso.ints(",")
    implicit val intsBsonHandler: reactivemongo.api.bson.BSONHandler[lila.common.Ints] = lila.db.dsl.isoHandler(intsIso)
    implicit val intsReader: lila.memo.SettingStore.StringReader[lila.common.Ints]      = StringReader.fromIso(intsIso)
  }
  object Regex {
    val regexIso                  = lila.common.Iso.string[Regex](_.r, _.toString)
    implicit val regexBsonHandler: reactivemongo.api.bson.BSONHandler[scala.util.matching.Regex] = lila.db.dsl.isoHandler(regexIso)
    implicit val regexReader: lila.memo.SettingStore.StringReader[scala.util.matching.Regex]      = StringReader.fromIso(regexIso)
  }

  final class Formable[A](val form: A => Form[_])
  object Formable {
    implicit val regexFormable: lila.memo.SettingStore.Formable[scala.util.matching.Regex] = new Formable[Regex](v =>
      Form(
        single(
          "v" -> text.verifying(t => Try(t.r).isSuccess)
        )
      ) fill v.toString
    )
    implicit val booleanFormable: lila.memo.SettingStore.Formable[Boolean] = new Formable[Boolean](v => Form(single("v" -> boolean)) fill v)
    implicit val intFormable: lila.memo.SettingStore.Formable[Int]     = new Formable[Int](v => Form(single("v" -> number)) fill v)
    implicit val floatFormable: lila.memo.SettingStore.Formable[Float]   = new Formable[Float](v => Form(single("v" -> bigDecimal)) fill v)
    implicit val stringFormable: lila.memo.SettingStore.Formable[String]  = new Formable[String](v => Form(single("v" -> text)) fill v)
    implicit val stringsFormable: lila.memo.SettingStore.Formable[lila.common.Strings] = new Formable[lila.common.Strings](v =>
      Form(single("v" -> text)) fill Strings.stringsIso.to(v)
    )
    implicit val userIdsFormable: lila.memo.SettingStore.Formable[lila.common.UserIds] = new Formable[lila.common.UserIds](v =>
      Form(single("v" -> text)) fill UserIds.userIdsIso.to(v)
    )
  }

  private val dbField = "setting"
}
