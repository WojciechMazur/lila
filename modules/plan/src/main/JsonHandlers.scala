package lila.plan

import play.api.libs.json._
import play.api.libs.functional.syntax._
import java.util.Currency
import scala.util.Try

private[plan] object JsonHandlers {

  implicit val CurrencyReads: play.api.libs.json.Reads[java.util.Currency] = lila.common.Json.tryRead(code => Try(Currency getInstance code.toUpperCase))
  implicit val CountryReads: play.api.libs.json.Reads[lila.plan.Country]  = Reads.of[String].map(Country)

  object stripe {
    implicit val SubscriptionIdReads: play.api.libs.json.Reads[lila.plan.StripeSubscriptionId] = Reads.of[String].map(StripeSubscriptionId)
    implicit val SessionIdReads: play.api.libs.json.Reads[lila.plan.StripeSessionId]      = Reads.of[String].map(StripeSessionId)
    implicit val CustomerIdReads: play.api.libs.json.Reads[lila.plan.StripeCustomerId]     = Reads.of[String].map(StripeCustomerId)
    implicit val ChargeIdReads: play.api.libs.json.Reads[lila.plan.StripeChargeId]       = Reads.of[String].map(StripeChargeId)
    implicit val AmountReads: play.api.libs.json.Reads[lila.plan.StripeAmount]         = Reads.of[Int].map(StripeAmount.apply)
    implicit val PriceReads: play.api.libs.json.Reads[lila.plan.StripePrice]          = Json.reads[StripePrice]
    implicit val ItemReads: play.api.libs.json.Reads[lila.plan.StripeItem]           = Json.reads[StripeItem]
    // require that the items array is not empty.
    implicit val SubscriptionReads: Reads[StripeSubscription] = (
      (__ \ "id").read[String] and
        (__ \ "items" \ "data" \ 0).read[StripeItem] and
        (__ \ "customer").read[StripeCustomerId] and
        (__ \ "cancel_at_period_end").read[Boolean] and
        (__ \ "status").read[String] and
        (__ \ "default_payment_method").readNullable[String]
    )(StripeSubscription.apply _)
    implicit val SubscriptionsReads: play.api.libs.json.Reads[lila.plan.StripeSubscriptions]     = Json.reads[StripeSubscriptions]
    implicit val CustomerReads: play.api.libs.json.Reads[lila.plan.StripeCustomer]          = Json.reads[StripeCustomer]
    implicit val AddressReads: play.api.libs.json.Reads[lila.plan.StripeCharge.Address]           = Json.reads[StripeCharge.Address]
    implicit val BillingReads: play.api.libs.json.Reads[lila.plan.StripeCharge.BillingDetails]           = Json.reads[StripeCharge.BillingDetails]
    implicit val ChargeReads: play.api.libs.json.Reads[lila.plan.StripeCharge]            = Json.reads[StripeCharge]
    implicit val InvoiceReads: play.api.libs.json.Reads[lila.plan.StripeInvoice]           = Json.reads[StripeInvoice]
    implicit val SessionReads: play.api.libs.json.Reads[lila.plan.StripeSession]           = Json.reads[StripeSession]
    implicit val SessionCompletedReads: play.api.libs.json.Reads[lila.plan.StripeCompletedSession]  = Json.reads[StripeCompletedSession]
    implicit val CardReads: play.api.libs.json.Reads[lila.plan.StripeCard]              = Json.reads[StripeCard]
    implicit val PaymentMethodReads: play.api.libs.json.Reads[lila.plan.StripePaymentMethod]     = Json.reads[StripePaymentMethod]
    implicit val SetupIntentReads: play.api.libs.json.Reads[lila.plan.StripeSetupIntent]       = Json.reads[StripeSetupIntent]
    implicit val SessionWithIntentReads: play.api.libs.json.Reads[lila.plan.StripeSessionWithIntent] = Json.reads[StripeSessionWithIntent]
  }

  object payPal {
    import play.api.libs.json.JodaReads._
    implicit val PayerIdReads: play.api.libs.json.Reads[lila.plan.PayPalPayerId]             = Reads.of[String].map(PayPalPayerId)
    implicit val OrderIdReads: play.api.libs.json.Reads[lila.plan.PayPalOrderId]             = Reads.of[String].map(PayPalOrderId)
    implicit val SubscriptionIdReads: play.api.libs.json.Reads[lila.plan.PayPalSubscriptionId]      = Reads.of[String].map(PayPalSubscriptionId)
    implicit val EventIdReads: play.api.libs.json.Reads[lila.plan.PayPalEventId]             = Reads.of[String].map(PayPalEventId)
    implicit val PlanIdReads: play.api.libs.json.Reads[lila.plan.PayPalPlanId]              = Reads.of[String].map(PayPalPlanId)
    implicit val TransactionIdReads: play.api.libs.json.Reads[lila.plan.PayPalTransactionId]       = Reads.of[String].map(PayPalTransactionId)
    implicit val OrderCreatedReads: play.api.libs.json.Reads[lila.plan.PayPalOrderCreated]        = Json.reads[PayPalOrderCreated]
    implicit val SubscriptionCreatedReads: play.api.libs.json.Reads[lila.plan.PayPalSubscriptionCreated] = Json.reads[PayPalSubscriptionCreated]
    implicit val AmountReads: play.api.libs.json.Reads[lila.plan.PayPalAmount]              = Json.reads[PayPalAmount]
    implicit val PurchaseUnitReads: play.api.libs.json.Reads[lila.plan.PayPalPurchaseUnit]        = Json.reads[PayPalPurchaseUnit]
    implicit val AddressReads: play.api.libs.json.Reads[lila.plan.PayPalAddress]             = Json.reads[PayPalAddress]
    implicit val PayerReads: play.api.libs.json.Reads[lila.plan.PayPalPayer]               = Json.reads[PayPalPayer]
    implicit val OrderReads: play.api.libs.json.Reads[lila.plan.PayPalOrder]               = Json.reads[PayPalOrder]
    implicit val PaymentReads: play.api.libs.json.Reads[lila.plan.PayPalPayment]             = Json.reads[PayPalPayment]
    implicit val BillingInfoReads: play.api.libs.json.Reads[lila.plan.PayPalBillingInfo]         = Json.reads[PayPalBillingInfo]
    implicit val SubscriptionReads: play.api.libs.json.Reads[lila.plan.PayPalSubscription]        = Json.reads[PayPalSubscription]
    implicit val EventReads: play.api.libs.json.Reads[lila.plan.PayPalEvent]               = Json.reads[PayPalEvent]
    implicit val PlanReads: play.api.libs.json.Reads[lila.plan.PayPalPlan]                = Json.reads[PayPalPlan]
    implicit val CaptureReads: play.api.libs.json.Reads[lila.plan.PayPalCapture]             = Json.reads[PayPalCapture]
    implicit val SaleAmountReads: play.api.libs.json.Reads[lila.plan.PayPalSaleAmount]          = Json.reads[PayPalSaleAmount]
    implicit val SaleReads: play.api.libs.json.Reads[lila.plan.PayPalSale]                = Json.reads[PayPalSale]
  }
}
