package lila.event

import reactivemongo.api.bson._
import play.api.i18n.Lang

import lila.db.dsl._

private[event] object BsonHandlers {

  implicit private val UserIdBsonHandler: reactivemongo.api.bson.BSONHandler[lila.event.Event.UserId] = stringAnyValHandler[Event.UserId](_.value, Event.UserId.apply)

  implicit private val LangBsonHandler: reactivemongo.api.bson.BSONHandler[play.api.i18n.Lang] = stringAnyValHandler[Lang](_.code, Lang.apply)

  implicit val EventBsonHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.event.Event] = Macros.handler[Event]
}
