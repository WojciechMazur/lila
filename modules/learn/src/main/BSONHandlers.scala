package lila.learn

import reactivemongo.api.bson._

import lila.db.dsl._

object BSONHandlers {

  import StageProgress.Score

  implicit private val ScoreHandler: reactivemongo.api.bson.BSONHandler[lila.learn.StageProgress.Score] = intAnyValHandler[Score](_.value, Score.apply)
  implicit private val StageProgressHandler: reactivemongo.api.bson.BSONHandler[lila.learn.StageProgress] =
    isoHandler[StageProgress, Vector[Score]](
      (s: StageProgress) => s.scores,
      StageProgress.apply _
    )

  implicit val LearnProgressIdHandler: reactivemongo.api.bson.BSONHandler[lila.learn.LearnProgress.Id] = stringAnyValHandler[LearnProgress.Id](_.value, LearnProgress.Id.apply)
  implicit val LearnProgressHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.learn.LearnProgress]   = Macros.handler[LearnProgress]
}
