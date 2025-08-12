package lila.clas

import lila.db.dsl._
import reactivemongo.api.bson._

private[clas] object BsonHandlers {

  import Clas.Recorded
  implicit val recordedBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.clas.Clas.Recorded] = Macros.handler[Recorded]

  implicit val clasIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.clas.Clas.Id] = stringAnyValHandler[Clas.Id](_.value, Clas.Id.apply)
  implicit val clasBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.clas.Clas]   = Macros.handler[Clas]

  implicit val studentIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.clas.Student.Id] = stringAnyValHandler[Student.Id](_.value, Student.Id.apply)
  implicit val studentBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.clas.Student]   = Macros.handler[Student]

  implicit val inviteIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.clas.ClasInvite.Id] = stringAnyValHandler[ClasInvite.Id](_.value, ClasInvite.Id.apply)
  implicit val inviteBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.clas.ClasInvite]   = Macros.handler[ClasInvite]
}
