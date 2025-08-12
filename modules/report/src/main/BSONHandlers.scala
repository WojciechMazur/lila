package lila.report

import lila.db.dsl._
import reactivemongo.api.bson._

object BSONHandlers {

  implicit val ReasonBSONHandler: reactivemongo.api.bson.BSONHandler[lila.report.Reason] = isoHandler[Reason, String](Reason.reasonIso)
  implicit val RoomBSONHandler: reactivemongo.api.bson.BSONHandler[lila.report.Room]   = isoHandler[Room, String](Room.roomIso)
  import Report.{ Atom, Done, Inquiry, Score }
  implicit val InquiryBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.report.Report.Inquiry]    = Macros.handler[Inquiry]
  implicit val DoneBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.report.Report.Done]       = Macros.handler[Done]
  implicit val ReporterIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.report.ReporterId] = stringIsoHandler[ReporterId](ReporterId.reporterIdIso)
  implicit val ScoreIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.report.Report.Score]    = doubleIsoHandler[Score](Report.scoreIso)
  implicit val AtomBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.report.Report.Atom]       = Macros.handler[Atom]
  implicit val ReportBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.report.Report]     = Macros.handler[Report]
}
