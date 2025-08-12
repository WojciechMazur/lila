package lila.forum

import lila.db.dsl._
import reactivemongo.api.bson._

private object BSONHandlers {

  implicit val CategBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.forum.Categ] = Macros.handler[Categ]

  implicit val PostEditBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.forum.OldVersion] = Macros.handler[OldVersion]
  implicit val PostBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.forum.Post]     = Macros.handler[Post]

  implicit val TopicBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.forum.Topic] = Macros.handler[Topic]
}
