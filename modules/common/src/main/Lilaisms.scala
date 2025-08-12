package lila

import cats.data.Validated
import com.typesafe.config.Config
import org.joda.time.DateTime
import ornicar.scalalib
import play.api.libs.json.{ JsObject, JsValue }
import scala.concurrent.duration._
import scala.util.Try

import lila.base._

trait Lilaisms
    extends LilaTypes
    with scalalib.Common
    with scalalib.OrnicarOption
    with scalalib.Regex
    with scalalib.Zeros
    with cats.syntax.OptionSyntax
    with cats.syntax.ListSyntax {

  type StringValue = lila.base.LilaTypes.StringValue
  type IntValue    = lila.base.LilaTypes.IntValue
  type Percent     = lila.base.LilaTypes.Percent

  @inline implicit def toLilaFuture[A](f: Fu[A]): lila.base.LilaFuture[A]               = new LilaFuture(f)
  @inline implicit def toLilaFutureBoolean(f: Fu[Boolean]): lila.base.LilaFutureBoolean     = new LilaFutureBoolean(f)
  @inline implicit def toLilaFutureOption[A](f: Fu[Option[A]]): lila.base.LilaFutureOption[A] = new LilaFutureOption(f)
  @inline implicit def toLilaIterableFuture[A, M[X] <: IterableOnce[X]](t: M[Fu[A]]): lila.base.LilaIterableFuture[A,M] =
    new LilaIterableFuture(t)

  @inline implicit def toLilaJsObject(jo: JsObject): lila.base.LilaJsObject = new LilaJsObject(jo)
  @inline implicit def toLilaJsValue(jv: JsValue): lila.base.LilaJsValue   = new LilaJsValue(jv)

  @inline implicit def toAugmentedAny[A](b: A): lila.base.AugmentedAny[A]   = new AugmentedAny(b)
  @inline implicit def toLilaBoolean(b: Boolean): lila.base.LilaBoolean = new LilaBoolean(b)
  @inline implicit def toLilaInt(i: Int): lila.base.LilaInt         = new LilaInt(i)
  @inline implicit def toLilaLong(l: Long): lila.base.LilaLong       = new LilaLong(l)
  @inline implicit def toLilaFloat(f: Float): lila.base.LilaFloat     = new LilaFloat(f)
  @inline implicit def toLilaDouble(d: Double): lila.base.LilaDouble   = new LilaDouble(d)

  @inline implicit def toLilaTryList[A](l: List[Try[A]]): lila.base.LilaTryList[A] = new LilaTryList(l)
  @inline implicit def toLilaList[A](l: List[A]): lila.base.LilaList[A]         = new LilaList(l)
  @inline implicit def toLilaSeq[A](l: Seq[A]): lila.base.LilaSeq[A]           = new LilaSeq(l)
  @inline implicit def toLilaByteArray(ba: Array[Byte]): lila.base.LilaByteArray  = new LilaByteArray(ba)

  @inline implicit def toLilaOption[A](a: Option[A]): lila.base.LilaOption[A]           = new LilaOption(a)
  @inline implicit def toLilaString(s: String): lila.base.LilaString                 = new LilaString(s)
  @inline implicit def toLilaConfig(c: Config): lila.base.LilaConfig                 = new LilaConfig(c)
  @inline implicit def toLilaDateTime(d: DateTime): lila.base.LilaDateTime             = new LilaDateTime(d)
  @inline implicit def toLilaTry[A](t: Try[A]): lila.base.LilaTry[A]                 = new LilaTry(t)
  @inline implicit def toLilaEither[A, B](e: Either[A, B]): lila.base.LilaEither[A,B]     = new LilaEither(e)
  @inline implicit def toLilaFiniteDuration(d: FiniteDuration): lila.base.LilaFiniteDuration = new LilaFiniteDuration(d)

  @inline implicit def toRichValidated[E, A](v: Validated[E, A]): lila.base.RichValidated[E,A] = new RichValidated(v)
}
