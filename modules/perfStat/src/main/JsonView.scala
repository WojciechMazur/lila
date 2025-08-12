package lila.perfStat

import org.joda.time.DateTime
import org.joda.time.format.ISODateTimeFormat
import play.api.i18n.Lang
import play.api.libs.json._

import lila.common.Json.{ jodaWrites => _, _ }
import lila.common.LightUser
import lila.rating.{ Glicko, Perf, PerfType }
import lila.user.User

final class JsonView(getLightUser: LightUser.GetterSync) {

  import JsonView._

  implicit private val userIdWriter: OWrites[UserId] = OWrites { u =>
    val light = getLightUser(u.value)
    Json.obj(
      "id"    -> u.value,
      "name"  -> light.fold(u.value)(_.name),
      "title" -> light.flatMap(_.title)
    )
  }

  implicit val ratingAtWrites: play.api.libs.json.OWrites[lila.perfStat.RatingAt]                      = Json.writes[RatingAt]
  implicit val gameAtWrites: play.api.libs.json.OWrites[lila.perfStat.GameAt]                        = Json.writes[GameAt]
  implicit val resultWrites: play.api.libs.json.OWrites[lila.perfStat.Result]                        = Json.writes[Result]
  implicit val resultsWrites: play.api.libs.json.OWrites[lila.perfStat.Results]                       = Json.writes[Results]
  implicit val streakWrites: play.api.libs.json.OWrites[lila.perfStat.Streak]                        = Json.writes[Streak]
  implicit val streaksWrites: play.api.libs.json.OWrites[lila.perfStat.Streaks]                       = Json.writes[Streaks]
  implicit val playStreakWrites: play.api.libs.json.OWrites[lila.perfStat.PlayStreak]                    = Json.writes[PlayStreak]
  implicit val resultStreakWrites: play.api.libs.json.OWrites[lila.perfStat.ResultStreak]                  = Json.writes[ResultStreak]
  implicit val countWrites: play.api.libs.json.OWrites[lila.perfStat.Count]                         = Json.writes[Count]
  implicit def perfStatWrites(implicit lang: Lang): play.api.libs.json.OWrites[lila.perfStat.PerfStat] = Json.writes[PerfStat]

  def apply(data: PerfStatData)(implicit lang: Lang) =
    Json.obj(
      "user"       -> data.user,
      "perf"       -> data.user.perfs(data.stat.perfType),
      "rank"       -> data.rank,
      "percentile" -> data.percentile,
      "stat"       -> data.stat
    )
}

object JsonView {

  private def round(v: Double, depth: Int = 2) = lila.common.Maths.roundDownAt(v, depth)

  private val isoFormatter = ISODateTimeFormat.dateTime
  implicit private val dateWriter: Writes[DateTime] = Writes { d =>
    JsString(isoFormatter print d)
  }
  implicit private val userWriter: OWrites[User] = OWrites { u =>
    Json.obj("name" -> u.username)
  }
  implicit val glickoWriter: OWrites[Glicko] = OWrites { p =>
    Json.obj(
      "rating"      -> round(p.rating),
      "deviation"   -> round(p.deviation),
      "provisional" -> p.provisional
    )
  }
  implicit val perfWriter: OWrites[Perf] = OWrites { p =>
    Json.obj("glicko" -> p.glicko, "nb" -> p.nb, "progress" -> p.progress)
  }
  implicit private val avgWriter: Writes[Avg] = Writes { a =>
    JsNumber(round(a.avg))
  }
  implicit def perfTypeWriter(implicit lang: Lang): OWrites[PerfType] =
    OWrites { pt =>
      Json.obj(
        "key"  -> pt.key,
        "name" -> pt.trans
      )
    }
}
