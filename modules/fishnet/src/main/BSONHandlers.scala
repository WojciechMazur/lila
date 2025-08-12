package lila.fishnet

import lila.db.dsl._
import reactivemongo.api.bson._

import chess.variant.Variant

private object BSONHandlers {

  implicit val ClientKeyBSONHandler: reactivemongo.api.bson.BSONHandler[lila.fishnet.Client.Key]     = stringAnyValHandler[Client.Key](_.value, Client.Key.apply)
  implicit val ClientVersionBSONHandler: reactivemongo.api.bson.BSONHandler[lila.fishnet.Client.Version] = stringAnyValHandler[Client.Version](_.value, Client.Version.apply)
  implicit val ClientPythonBSONHandler: reactivemongo.api.bson.BSONHandler[lila.fishnet.Client.Python]  = stringAnyValHandler[Client.Python](_.value, Client.Python.apply)
  implicit val ClientUserIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.fishnet.Client.UserId]  = stringAnyValHandler[Client.UserId](_.value, Client.UserId.apply)

  implicit val ClientSkillBSONHandler: reactivemongo.api.bson.BSONHandler[lila.fishnet.Client.Skill] = tryHandler[Client.Skill](
    { case BSONString(v) => Client.Skill byKey v toTry s"Invalid client skill $v" },
    x => BSONString(x.key)
  )

  import Client.Instance
  implicit val InstanceBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.fishnet.Client.Instance] = Macros.handler[Instance]

  implicit val ClientBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.fishnet.Client] = Macros.handler[Client]

  implicit val VariantBSONHandler: reactivemongo.api.bson.BSONHandler[chess.variant.Variant] = tryHandler[Variant](
    { case BSONInteger(v) => Variant(v) toTry s"Invalid variant $v" },
    x => BSONInteger(x.id)
  )

  implicit val WorkIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.fishnet.Work.Id] = stringAnyValHandler[Work.Id](_.value, Work.Id.apply)
  import Work.Acquired
  implicit val MoveAcquiredHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.fishnet.Work.Acquired] = Macros.handler[Acquired]
  import Work.Clock
  implicit val ClockHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.fishnet.Work.Clock] = Macros.handler[Clock]
  import Work.Game
  implicit val GameHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.fishnet.Work.Game] = Macros.handler[Game]
  import Work.Sender
  implicit val SenderHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.fishnet.Work.Sender] = Macros.handler[Sender]
  import Work.Analysis
  implicit val AnalysisHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.fishnet.Work.Analysis] = Macros.handler[Analysis]
}
