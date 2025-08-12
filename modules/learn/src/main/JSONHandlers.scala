package lila.learn

import play.api.libs.json._

import lila.common.Json._

object JSONHandlers {

  implicit private val StageProgressScoreWriter: play.api.libs.json.Writes[lila.learn.StageProgress.Score] = intAnyValWriter[StageProgress.Score](_.value)
  implicit val StageProgressWriter: play.api.libs.json.OWrites[lila.learn.StageProgress]              = Json.writes[StageProgress]

  implicit private val LearnProgressIdWriter: play.api.libs.json.Writes[lila.learn.LearnProgress.Id] = stringAnyValWriter[LearnProgress.Id](_.value)
  implicit val LearnProgressWriter: play.api.libs.json.OWrites[lila.learn.LearnProgress]           = Json.writes[LearnProgress]
}
