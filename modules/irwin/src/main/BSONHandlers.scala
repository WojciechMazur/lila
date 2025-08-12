package lila.irwin

import reactivemongo.api.bson._

import lila.db.dsl._
import lila.db.BSON

object BSONHandlers {

  import IrwinReport._

  implicit private val MoveReportBSONHandler: lila.db.BSON[lila.irwin.IrwinReport.MoveReport] = new BSON[MoveReport] {

    private val activation = "a"
    private val rank       = "r"
    private val ambiguity  = "m"
    private val odds       = "o"
    private val loss       = "l"

    def reads(r: BSON.Reader) =
      MoveReport(
        activation = r intD activation,
        rank = r intO rank,
        ambiguity = r intD ambiguity,
        odds = r intD odds,
        loss = r intD loss
      )

    def writes(w: BSON.Writer, o: MoveReport) =
      BSONDocument(
        activation -> w.intO(o.activation),
        rank       -> o.rank.flatMap(w.intO),
        ambiguity  -> w.intO(o.ambiguity),
        odds       -> w.intO(o.odds),
        loss       -> w.intO(o.loss)
      )
  }

  implicit private val GameReportBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.irwin.IrwinReport.GameReport] = Macros.handler[GameReport]
  // private implicit val PvBSONHandler = nullableHandler[Int, BSONInteger]
  // private implicit val ReporterIdBSONHandler = stringIsoHandler[ReporterId](ReporterId.reporterIdIso)
  implicit val ReportBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.irwin.IrwinReport] = Macros.handler[IrwinReport]

  import KaladinUser.{ Pred, Requester, Response }
  implicit private val KaladinRequesterBSONHandler: reactivemongo.api.bson.BSONHandler[lila.irwin.KaladinUser.Requester] = quickHandler[Requester](
    {
      case BSONString("TournamentLeader") => Requester.TournamentLeader
      case BSONString("TopOnline")        => Requester.TopOnline
      case BSONString("Report")           => Requester.Report
      case BSONString(modId)              => Requester.Mod(modId)
    },
    {
      case Requester.Mod(modId) => BSONString(modId)
      case other                => BSONString(other.name)
    }
  )
  implicit val KaladinPredBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.irwin.KaladinUser.Pred]     = Macros.handler[Pred]
  implicit val KaladinResponseBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.irwin.KaladinUser.Response] = Macros.handler[Response]
  implicit val KaladinUserBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.irwin.KaladinUser]     = Macros.handler[KaladinUser]
}
