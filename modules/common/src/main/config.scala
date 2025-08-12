package lila.common

import scala.concurrent.duration.FiniteDuration
import io.methvin.play.autoconfig._
import scala.jdk.CollectionConverters._
import play.api.ConfigLoader

object config {

  case class Every(value: FiniteDuration)  extends AnyVal
  case class AtMost(value: FiniteDuration) extends AnyVal
  case class Delay(value: FiniteDuration)  extends AnyVal

  case class CollName(value: String) extends AnyVal with StringValue

  case class Secret(value: String) extends AnyVal {
    override def toString = "Secret(****)"
  }

  case class BaseUrl(value: String) extends AnyVal with StringValue

  case class AppPath(value: java.io.File) extends AnyVal {
    override def toString = value.toString
  }

  case class Max(value: Int) extends AnyVal with IntValue with Ordered[Int] {
    def compare(other: Int) = Integer.compare(value, other)
    def atMost(max: Int)    = Max(value atMost max)
  }
  case class MaxPerPage(value: Int) extends AnyVal with IntValue

  case class MaxPerSecond(value: Int) extends AnyVal with IntValue

  case class NetDomain(value: String)    extends AnyVal with StringValue
  case class AssetDomain(value: String)  extends AnyVal with StringValue
  case class AssetBaseUrl(value: String) extends AnyVal with StringValue
  case class RateLimit(value: Boolean)   extends AnyVal

  case class NetConfig(
      domain: NetDomain,
      prodDomain: NetDomain,
      @ConfigName("base_url") baseUrl: BaseUrl,
      @ConfigName("asset.domain") assetDomain: AssetDomain,
      @ConfigName("asset.base_url") assetBaseUrl: AssetBaseUrl,
      @ConfigName("asset.minified") minifiedAssets: Boolean,
      @ConfigName("stage.banner") stageBanner: Boolean,
      @ConfigName("site.name") siteName: String,
      @ConfigName("socket.domains") socketDomains: List[String],
      crawlable: Boolean,
      @ConfigName("ratelimit") rateLimit: RateLimit,
      email: EmailAddress
  ) {
    def isProd = domain == prodDomain
  }

  implicit val maxLoader: play.api.ConfigLoader[lila.common.config.Max]          = intLoader(Max)
  implicit val maxPerPageLoader: play.api.ConfigLoader[lila.common.config.MaxPerPage]   = intLoader(MaxPerPage)
  implicit val maxPerSecondLoader: play.api.ConfigLoader[lila.common.config.MaxPerSecond] = intLoader(MaxPerSecond)
  implicit val collNameLoader: play.api.ConfigLoader[lila.common.config.CollName]     = strLoader(CollName)
  implicit val secretLoader: play.api.ConfigLoader[lila.common.config.Secret]       = strLoader(Secret)
  implicit val baseUrlLoader: play.api.ConfigLoader[lila.common.config.BaseUrl]      = strLoader(BaseUrl)
  implicit val emailAddressLoader: play.api.ConfigLoader[lila.common.EmailAddress] = strLoader(EmailAddress.apply)
  implicit val netDomainLoader: play.api.ConfigLoader[lila.common.config.NetDomain]    = strLoader(NetDomain)
  implicit val assetDomainLoader: play.api.ConfigLoader[lila.common.config.AssetDomain]  = strLoader(AssetDomain)
  implicit val assetBaseUrlLoader: play.api.ConfigLoader[lila.common.config.AssetBaseUrl] = strLoader(AssetBaseUrl)
  implicit val rateLimitLoader: play.api.ConfigLoader[lila.common.config.RateLimit]    = boolLoader(RateLimit)
  implicit val netLoader: play.api.ConfigLoader[lila.common.config.NetConfig]          = AutoConfig.loader[NetConfig]

  implicit val strListLoader: ConfigLoader[List[String]] = ConfigLoader.seqStringLoader.map(_.toList)

  implicit def listLoader[A](implicit l: ConfigLoader[A]): ConfigLoader[List[A]] =
    ConfigLoader { c => k =>
      c.getConfigList(k).asScala.toList map { l.load(_) }
    }

  implicit def optionLoader[A](implicit loader: ConfigLoader[A]): ConfigLoader[Option[A]] =
    ConfigLoader[Option[A]](c => k => if (c.hasPath(k)) Some(loader.load(c, k)) else None)

  def strLoader[A](f: String => A): ConfigLoader[A]              = ConfigLoader.stringLoader map f
  def intLoader[A](f: Int => A): ConfigLoader[A]                 = ConfigLoader.intLoader map f
  def boolLoader[A](f: Boolean => A): ConfigLoader[A]            = ConfigLoader.booleanLoader map f
  def durationLoader[A](f: FiniteDuration => A): ConfigLoader[A] = ConfigLoader.finiteDurationLoader map f
}
