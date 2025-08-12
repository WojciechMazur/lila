package lila.rating

import play.api.data.Form
import play.api.data.Forms.{ single, text }

import lila.memo.SettingStore.{ Formable, StringReader }

case class RatingFactor(value: Double) extends AnyVal with DoubleValue

object RatingFactor {

  private val separator = ","

  private def write(rfs: RatingFactors): String =
    rfs.map { case (pt, f) =>
      s"${pt.key}=$f"
    } mkString separator

  private def read(s: String): RatingFactors =
    s.split(separator).toList.map(_.trim.split('=')) flatMap {
      case Array(ptk, fs) =>
        for {
          pt <- PerfType(ptk)
          f  <- fs.toDoubleOption
        } yield pt -> RatingFactor(f)
      case _ => None
    } toMap

  private val ratingFactorsIso = lila.common.Iso[String, RatingFactors](
    str => read(str),
    rf => write(rf)
  )

  object implicits {
    implicit val ratingFactorsBsonHandler: reactivemongo.api.bson.BSONHandler[lila.rating.RatingFactors]  = lila.db.dsl.isoHandler(ratingFactorsIso)
    implicit val ratingFactorsStringReader: lila.memo.SettingStore.StringReader[lila.rating.RatingFactors] = StringReader.fromIso(ratingFactorsIso)
    implicit val ratingFactorsFormable: lila.memo.SettingStore.Formable[lila.rating.RatingFactors] =
      new Formable[RatingFactors](rfs => Form(single("v" -> text)) fill write(rfs))
  }
}
