package lila.plan

import java.util.Currency
import reactivemongo.api.bson._

import lila.db.dsl._

private[plan] object BsonHandlers {

  implicit val CurrencyBSONHandler: reactivemongo.api.bson.BSONHandler[java.util.Currency] = stringAnyValHandler[Currency](_.getCurrencyCode, Currency.getInstance)
  implicit val MoneyBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Money]    = Macros.handler[Money]
  implicit val UsdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.Usd]      = lila.db.dsl.bigDecimalAnyValHandler[Usd](_.value, Usd)

  implicit val StripeChargeIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.StripeChargeId] = stringAnyValHandler[StripeChargeId](_.value, StripeChargeId)
  implicit val StripeCustomerIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.StripeCustomerId] =
    stringAnyValHandler[StripeCustomerId](_.value, StripeCustomerId)

  implicit val PayPalOrderIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.PayPalOrderId] = stringAnyValHandler[PayPalOrderId](_.value, PayPalOrderId)
  implicit val PayPalPayerIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.PayPalPayerId] = stringAnyValHandler[PayPalPayerId](_.value, PayPalPayerId)
  implicit val PayPalSubIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.PayPalSubscriptionId] =
    stringAnyValHandler[PayPalSubscriptionId](_.value, PayPalSubscriptionId)

  object PatronHandlers {
    import Patron._
    implicit val PayPalEmailBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.Patron.PayPalLegacy.Email] =
      stringAnyValHandler[PayPalLegacy.Email](_.value, PayPalLegacy.Email)
    implicit val PayPalLegacySubIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.Patron.PayPalLegacy.SubId] =
      stringAnyValHandler[PayPalLegacy.SubId](_.value, PayPalLegacy.SubId)
    implicit val PayPalLegacyBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Patron.PayPalLegacy]   = Macros.handler[PayPalLegacy]
    implicit val PayPalCheckoutBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Patron.PayPalCheckout] = Macros.handler[PayPalCheckout]
    implicit val StripeBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Patron.Stripe]         = Macros.handler[Stripe]
    implicit val FreeBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Patron.Free]           = Macros.handler[Free]
    implicit val UserIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.plan.Patron.UserId]         = stringAnyValHandler[UserId](_.value, UserId)
    implicit val PatronBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Patron]         = Macros.handler[Patron]
  }

  object ChargeHandlers {
    import Charge._
    implicit val StripeBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Charge.Stripe]         = Macros.handler[Stripe]
    implicit val PayPalLegacyBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Charge.PayPalLegacy]   = Macros.handler[PayPalLegacy]
    implicit val PayPalCheckoutBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Charge.PayPalCheckout] = Macros.handler[PayPalCheckout]
    implicit val ChargeBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.plan.Charge]         = Macros.handler[Charge]
  }
}
