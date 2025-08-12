package lila.streamer

import lila.db.dsl._
import reactivemongo.api.bson._

private object BsonHandlers {

  implicit val StreamerIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.streamer.Streamer.Id] = stringAnyValHandler[Streamer.Id](_.value, Streamer.Id.apply)
  implicit val StreamerListedBSONHandler: reactivemongo.api.bson.BSONHandler[lila.streamer.Streamer.Listed] =
    booleanAnyValHandler[Streamer.Listed](_.value, Streamer.Listed.apply)
  implicit val StreamerNameBSONHandler: reactivemongo.api.bson.BSONHandler[lila.streamer.Streamer.Name] = stringAnyValHandler[Streamer.Name](_.value, Streamer.Name.apply)
  implicit val StreamerHeadlineBSONHandler: reactivemongo.api.bson.BSONHandler[lila.streamer.Streamer.Headline] =
    stringAnyValHandler[Streamer.Headline](_.value, Streamer.Headline.apply)
  implicit val StreamerDescriptionBSONHandler: reactivemongo.api.bson.BSONHandler[lila.streamer.Streamer.Description] =
    stringAnyValHandler[Streamer.Description](_.value, Streamer.Description.apply)

  import Streamer.{ Approval, Twitch, YouTube }
  implicit val StreamerTwitchBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.streamer.Streamer.Twitch]   = Macros.handler[Twitch]
  implicit val StreamerYouTubeBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.streamer.Streamer.YouTube]  = Macros.handler[YouTube]
  implicit val StreamerApprovalBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.streamer.Streamer.Approval] = Macros.handler[Approval]
  implicit val StreamerBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.streamer.Streamer]         = Macros.handler[Streamer]
}
