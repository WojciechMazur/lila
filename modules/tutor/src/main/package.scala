package lila

package object tutor extends PackageObject {

  private[tutor] val logger = lila.log("tutor")

  implicit val clockPercentOrdering: scala.math.Ordering[lila.insight.ClockPercent] = Ordering.by[insight.ClockPercent, Double](_.value)
}
