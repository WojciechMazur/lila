package lila.team

import reactivemongo.api.bson.Macros

import lila.hub.LeaderTeam

private object BSONHandlers {

  import lila.db.dsl.{ jodaDateTimeHandler, markdownHandler }
  implicit val TeamBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.team.Team]       = Macros.handler[Team]
  implicit val RequestBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.team.Request]    = Macros.handler[Request]
  implicit val MemberBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.team.TeamMember]     = Macros.handler[TeamMember]
  implicit val LeaderTeamBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.hub.LeaderTeam] = Macros.handler[LeaderTeam]
}
