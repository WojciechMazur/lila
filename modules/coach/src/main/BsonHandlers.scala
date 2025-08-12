package lila.coach

import reactivemongo.api.bson._

import lila.db.dsl._

private[coach] object BsonHandlers {

  implicit val CoachIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.coach.Coach.Id]     = stringAnyValHandler[Coach.Id](_.value, Coach.Id.apply)
  implicit val CoachListedBSONHandler: reactivemongo.api.bson.BSONHandler[lila.coach.Coach.Listed] = booleanAnyValHandler[Coach.Listed](_.value, Coach.Listed.apply)
  implicit val CoachAvailableBSONHandler: reactivemongo.api.bson.BSONHandler[lila.coach.Coach.Available] =
    booleanAnyValHandler[Coach.Available](_.value, Coach.Available.apply)

  implicit val CoachProfileRichTextBSONHandler: reactivemongo.api.bson.BSONHandler[lila.coach.CoachProfile.RichText] =
    stringAnyValHandler[CoachProfile.RichText](_.value, CoachProfile.RichText.apply)
  implicit val CoachProfileBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.coach.CoachProfile] = Macros.handler[CoachProfile]

  import Coach.User
  implicit val CoachUserBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.coach.Coach.User] = Macros.handler[User]

  implicit val CoachBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.coach.Coach] = Macros.handler[Coach]

  implicit val CoachReviewBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.coach.CoachReview] = Macros.handler[CoachReview]
}
