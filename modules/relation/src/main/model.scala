package lila.relation

case class Follower(u1: String) extends AnyVal {
  def userId = u1
}

case class Followed(u2: String) extends AnyVal {
  def userId = u2
}

case class Blocked(u2: String) extends AnyVal {
  def userId = u2
}

case class Related(
    user: lila.user.User,
    nbGames: Option[Int],
    followable: Boolean,
    relation: Option[Relation]
)

case class Relations(
    in: Option[Relation],
    out: Option[Relation]
)

object BSONHandlers {

  import reactivemongo.api.bson._

  implicit private[relation] val followerBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relation.Follower] = Macros.handler[Follower]
  implicit private[relation] val followedBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relation.Followed] = Macros.handler[Followed]
  implicit private[relation] val blockedBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.relation.Blocked]  = Macros.handler[Blocked]
}
