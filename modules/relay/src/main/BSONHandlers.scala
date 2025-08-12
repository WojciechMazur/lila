package lila.relay

import reactivemongo.api.bson._

import lila.db.dsl._

object BSONHandlers {

  implicit val relayIdHandler: reactivemongo.api.bson.BSONHandler[lila.relay.RelayRound.Id]      = stringAnyValHandler[RelayRound.Id](_.value, RelayRound.Id.apply)
  implicit val relayTourIdHandler: reactivemongo.api.bson.BSONHandler[lila.relay.RelayTour.Id]  = stringAnyValHandler[RelayTour.Id](_.value, RelayTour.Id.apply)
  implicit val relayPlayersHandler: reactivemongo.api.bson.BSONHandler[lila.relay.RelayPlayers] = stringAnyValHandler[RelayPlayers](_.text, RelayPlayers.apply)

  import RelayRound.Sync
  import Sync.{ Upstream, UpstreamIds, UpstreamUrl }
  implicit val upstreamUrlHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relay.RelayRound.Sync.UpstreamUrl] = Macros.handler[UpstreamUrl]
  implicit val upstreamIdsHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relay.RelayRound.Sync.UpstreamIds] = Macros.handler[UpstreamIds]

  implicit val upstreamHandler: reactivemongo.api.bson.BSONHandler[lila.relay.RelayRound.Sync.Upstream] = tryHandler[Upstream](
    {
      case d: BSONDocument if d.contains("url") => upstreamUrlHandler readTry d
      case d: BSONDocument if d.contains("ids") => upstreamIdsHandler readTry d
    },
    {
      case url: UpstreamUrl => upstreamUrlHandler.writeTry(url).get
      case ids: UpstreamIds => upstreamIdsHandler.writeTry(ids).get
    }
  )

  import SyncLog.Event
  implicit val syncLogEventHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relay.SyncLog.Event] = Macros.handler[Event]

  implicit val syncLogHandler: reactivemongo.api.bson.BSONHandler[lila.relay.SyncLog] = isoHandler[SyncLog, Vector[Event]]((s: SyncLog) => s.events, SyncLog.apply _)

  implicit val syncHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relay.RelayRound.Sync] = Macros.handler[Sync]

  implicit val relayHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relay.RelayRound] = Macros.handler[RelayRound]

  implicit val relayTourHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relay.RelayTour] = Macros.handler[RelayTour]

  def readRoundWithTour(doc: Bdoc): Option[RelayRound.WithTour] = for {
    round <- doc.asOpt[RelayRound]
    tour  <- doc.getAsOpt[RelayTour]("tour")
  } yield RelayRound.WithTour(round, tour)
}
