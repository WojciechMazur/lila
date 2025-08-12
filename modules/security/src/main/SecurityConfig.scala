package lila.security

import com.softwaremill.macwire._
import io.methvin.play.autoconfig._
import scala.concurrent.duration.FiniteDuration

import lila.common.config._

import SecurityConfig._

@Module
final private class SecurityConfig(
    val collection: Collection,
    @ConfigName("flood.duration") val floodDuration: FiniteDuration,
    @ConfigName("geoip") val geoIP: GeoIP.Config,
    @ConfigName("password_reset.secret") val passwordResetSecret: Secret,
    @ConfigName("email_confirm") val emailConfirm: EmailConfirm,
    @ConfigName("email_change.secret") val emailChangeSecret: Secret,
    @ConfigName("login_token.secret") val loginTokenSecret: Secret,
    val tor: Tor,
    @ConfigName("disposable_email") val disposableEmail: DisposableEmail,
    @ConfigName("dns_api") val dnsApi: DnsApi,
    @ConfigName("check_mail_api") val checkMail: CheckMail,
    val hcaptcha: Hcaptcha.Config,
    @ConfigName("ip2proxy") val ip2Proxy: Ip2Proxy,
    @ConfigName("lame_name_check") val lameNameCheck: LameNameCheck
)

private object SecurityConfig {

  case class Collection(
      security: CollName,
      @ConfigName("print_ban") printBan: CollName,
      firewall: CollName
  )
  implicit val collectionLoader: play.api.ConfigLoader[lila.security.SecurityConfig.Collection] = AutoConfig.loader[Collection]

  case class EmailConfirm(
      enabled: Boolean,
      secret: Secret,
      cookie: String
  )
  implicit val emailConfirmLoader: play.api.ConfigLoader[lila.security.SecurityConfig.EmailConfirm] = AutoConfig.loader[EmailConfirm]

  case class Tor(
      @ConfigName("enabled") enabled: Boolean,
      @ConfigName("provider_url") providerUrl: String,
      @ConfigName("refresh_delay") refreshDelay: FiniteDuration
  )
  implicit val torLoader: play.api.ConfigLoader[lila.security.SecurityConfig.Tor] = AutoConfig.loader[Tor]

  case class DisposableEmail(
      @ConfigName("enabled") enabled: Boolean,
      @ConfigName("provider_url") providerUrl: String,
      @ConfigName("refresh_delay") refreshDelay: FiniteDuration
  )
  implicit val disposableLoader: play.api.ConfigLoader[lila.security.SecurityConfig.DisposableEmail] = AutoConfig.loader[DisposableEmail]

  case class DnsApi(
      url: String,
      timeout: FiniteDuration
  )
  implicit val dnsLoader: play.api.ConfigLoader[lila.security.SecurityConfig.DnsApi] = AutoConfig.loader[DnsApi]

  case class CheckMail(
      url: String,
      key: Secret
  )
  implicit val checkMailLoader: play.api.ConfigLoader[lila.security.SecurityConfig.CheckMail] = AutoConfig.loader[CheckMail]

  case class Ip2Proxy(
      enabled: Boolean,
      url: String
  )
  implicit val ip2ProxyLoader: play.api.ConfigLoader[lila.security.SecurityConfig.Ip2Proxy] = AutoConfig.loader[Ip2Proxy]

  implicit val lameNameCheckLoader: play.api.ConfigLoader[lila.security.LameNameCheck] = boolLoader(LameNameCheck.apply)

  implicit val loader: play.api.ConfigLoader[lila.security.SecurityConfig] = AutoConfig.loader[SecurityConfig]
}
