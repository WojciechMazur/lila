package lila.appeal

import lila.db.dsl._
import reactivemongo.api.bson._

private[appeal] object BsonHandlers {

  import Appeal.Status

  implicit val statusHandler: reactivemongo.api.bson.BSONHandler[lila.appeal.Appeal.Status] = lila.db.dsl.quickHandler[Status](
    {
      case BSONString(v) => Status(v) | Status.Read
      case _             => Status.Read
    },
    s => BSONString(s.key)
  )

  implicit val appealMsgHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.appeal.AppealMsg] = Macros.handler[AppealMsg]
  implicit val appealHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.appeal.Appeal]    = Macros.handler[Appeal]
}
