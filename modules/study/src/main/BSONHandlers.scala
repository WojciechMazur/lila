package lila.study

import chess.format.pgn.{ Glyph, Glyphs, Tag, Tags }
import chess.format.{ FEN, Uci, UciCharPair }
import chess.variant.{ Crazyhouse, Variant }
import chess.{ Centis, Color, Pos, PromotableRole, Role }
import org.joda.time.DateTime
import reactivemongo.api.bson._
import scala.util.Success

import lila.common.Iso
import lila.db.BSON
import lila.db.BSON.{ Reader, Writer }
import lila.db.dsl._
import lila.tree.Eval
import lila.tree.Eval.Score
import lila.tree.Node.{ Comment, Comments, Gamebook, Shape, Shapes }
import chess.Outcome

object BSONHandlers {

  import Chapter._

  implicit val StudyIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Study.Id]     = stringIsoHandler(Study.idIso)
  implicit val StudyNameBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Study.Name]   = stringIsoHandler(Study.nameIso)
  implicit val ChapterIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Chapter.Id]   = stringIsoHandler(Chapter.idIso)
  implicit val ChapterNameBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Chapter.Name] = stringIsoHandler(Chapter.nameIso)
  implicit val StudyTopicBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.StudyTopic]  = stringIsoHandler(StudyTopic.topicIso)
  implicit val StudyTopicsBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.StudyTopics] =
    implicitly[BSONHandler[List[StudyTopic]]].as[StudyTopics](StudyTopics.apply, _.value)

  implicit private val PosBSONHandler: reactivemongo.api.bson.BSONHandler[chess.Pos] = tryHandler[Pos](
    { case BSONString(v) => Pos.fromKey(v) toTry s"No such pos: $v" },
    x => BSONString(x.key)
  )

  implicit val ShapeBSONHandler: lila.db.BSON[lila.tree.Node.Shape]{def reads(r: lila.db.BSON.Reader): Product with lila.tree.Node.Shape with java.io.Serializable} = new BSON[Shape] {
    def reads(r: Reader) = {
      val brush = r str "b"
      r.getO[Pos]("p") map { pos =>
        Shape.Circle(brush, pos)
      } getOrElse Shape.Arrow(brush, r.get[Pos]("o"), r.get[Pos]("d"))
    }
    def writes(w: Writer, t: Shape) =
      t match {
        case Shape.Circle(brush, pos)       => $doc("b" -> brush, "p" -> pos.key)
        case Shape.Arrow(brush, orig, dest) => $doc("b" -> brush, "o" -> orig.key, "d" -> dest.key)
      }
  }

  implicit val PromotableRoleHandler: reactivemongo.api.bson.BSONHandler[chess.PromotableRole] = tryHandler[PromotableRole](
    { case BSONString(v) => v.headOption flatMap Role.allPromotableByForsyth.get toTry s"No such role: $v" },
    x => BSONString(x.forsyth.toString)
  )

  implicit val RoleHandler: reactivemongo.api.bson.BSONHandler[chess.Role] = tryHandler[Role](
    { case BSONString(v) => v.headOption flatMap Role.allByForsyth.get toTry s"No such role: $v" },
    x => BSONString(x.forsyth.toString)
  )

  implicit val UciHandler: reactivemongo.api.bson.BSONHandler[chess.format.Uci] = tryHandler[Uci](
    { case BSONString(v) => Uci(v) toTry s"Bad UCI: $v" },
    x => BSONString(x.uci)
  )

  implicit val UciCharPairHandler: reactivemongo.api.bson.BSONHandler[chess.format.UciCharPair] = tryHandler[UciCharPair](
    { case BSONString(v) =>
      v.toArray match {
        case Array(a, b) => Success(UciCharPair(a, b))
        case _           => handlerBadValue(s"Invalid UciCharPair $v")
      }
    },
    x => BSONString(x.toString)
  )

  import Study.IdName
  implicit val StudyIdNameBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.study.Study.IdName] = Macros.handler[IdName]

  import Uci.WithSan

  implicit val ShapesBSONHandler: BSONHandler[Shapes] =
    isoHandler[Shapes, List[Shape]]((s: Shapes) => s.value, Shapes(_))

  implicit private val CommentIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.tree.Node.Comment.Id]   = stringAnyValHandler[Comment.Id](_.value, Comment.Id.apply)
  implicit private val CommentTextBSONHandler: reactivemongo.api.bson.BSONHandler[lila.tree.Node.Comment.Text] = stringAnyValHandler[Comment.Text](_.value, Comment.Text.apply)
  implicit val CommentAuthorBSONHandler: reactivemongo.api.bson.BSONHandler[lila.tree.Node.Comment.Author] = quickHandler[Comment.Author](
    {
      case BSONString(lila.user.User.lichessId | "l") => Comment.Author.Lichess
      case BSONString(name)                           => Comment.Author.External(name)
      case doc: Bdoc =>
        {
          for {
            id   <- doc.getAsOpt[String]("id")
            name <- doc.getAsOpt[String]("name")
          } yield Comment.Author.User(id, name)
        } err s"Invalid comment author $doc"
      case _ => Comment.Author.Unknown
    },
    {
      case Comment.Author.User(id, name) => $doc("id" -> id, "name" -> name)
      case Comment.Author.External(name) => BSONString(s"${name.trim}")
      case Comment.Author.Lichess        => BSONString("l")
      case Comment.Author.Unknown        => BSONString("")
    }
  )
  implicit private val CommentBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.tree.Node.Comment] = Macros.handler[Comment]

  implicit val CommentsBSONHandler: BSONHandler[Comments] =
    isoHandler[Comments, List[Comment]]((s: Comments) => s.value, Comments(_))

  implicit val GamebookBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.tree.Node.Gamebook] = Macros.handler[Gamebook]

  implicit private def CrazyDataBSONHandler: BSON[Crazyhouse.Data] =
    new BSON[Crazyhouse.Data] {
      private def writePocket(p: Crazyhouse.Pocket) = p.roles.map(_.forsyth).mkString
      private def readPocket(p: String) = Crazyhouse.Pocket(p.view.flatMap(chess.Role.forsyth).toList)
      def reads(r: Reader) =
        Crazyhouse.Data(
          promoted = r.getsD[Pos]("o").toSet,
          pockets = Crazyhouse.Pockets(
            white = readPocket(r.strD("w")),
            black = readPocket(r.strD("b"))
          )
        )
      def writes(w: Writer, s: Crazyhouse.Data) =
        $doc(
          "o" -> w.listO(s.promoted.toList),
          "w" -> w.strO(writePocket(s.pockets.white)),
          "b" -> w.strO(writePocket(s.pockets.black))
        )
    }

  implicit val GlyphsBSONHandler: reactivemongo.api.bson.BSONHandler[chess.format.pgn.Glyphs] = {
    val intReader = collectionReader[List, Int]
    tryHandler[Glyphs](
      { case arr: Barr =>
        intReader.readTry(arr) map { ints =>
          Glyphs.fromList(ints flatMap Glyph.find)
        }
      },
      x => BSONArray(x.toList.map(_.id).map(BSONInteger.apply))
    )
  }

  implicit val EvalScoreBSONHandler: reactivemongo.api.bson.BSONHandler[lila.tree.Eval.Score] = {
    val mateFactor = 1000000
    BSONIntegerHandler.as[Score](
      v =>
        Score {
          if (v >= mateFactor || v <= -mateFactor) Right(Eval.Mate(v / mateFactor))
          else Left(Eval.Cp(v))
        },
      _.value.fold(
        cp => cp.value atLeast (-mateFactor + 1) atMost (mateFactor - 1),
        mate => mate.value * mateFactor
      )
    )
  }

  def readNode(doc: Bdoc, id: UciCharPair): Option[Node] = {
    import Node.{ BsonFields => F }
    for {
      ply <- doc.getAsOpt[Int](F.ply)
      uci <- doc.getAsOpt[Uci](F.uci)
      san <- doc.getAsOpt[String](F.san)
      fen <- doc.getAsOpt[FEN](F.fen)
      check          = ~doc.getAsOpt[Boolean](F.check)
      shapes         = doc.getAsOpt[Shapes](F.shapes) getOrElse Shapes.empty
      comments       = doc.getAsOpt[Comments](F.comments) getOrElse Comments.empty
      gamebook       = doc.getAsOpt[Gamebook](F.gamebook)
      glyphs         = doc.getAsOpt[Glyphs](F.glyphs) getOrElse Glyphs.empty
      score          = doc.getAsOpt[Score](F.score)
      clock          = doc.getAsOpt[Centis](F.clock)
      crazy          = doc.getAsOpt[Crazyhouse.Data](F.crazy)
      forceVariation = ~doc.getAsOpt[Boolean](F.forceVariation)
    } yield Node(
      id,
      ply,
      WithSan(uci, san),
      fen,
      check,
      shapes,
      comments,
      gamebook,
      glyphs,
      score,
      clock,
      crazy,
      Node.emptyChildren,
      forceVariation
    )
  }

  def writeNode(n: Node) = {
    import Node.BsonFields._
    val w = new Writer
    $doc(
      ply            -> n.ply,
      uci            -> n.move.uci,
      san            -> n.move.san,
      fen            -> n.fen,
      check          -> w.boolO(n.check),
      shapes         -> n.shapes.value.nonEmpty.option(n.shapes),
      comments       -> n.comments.value.nonEmpty.option(n.comments),
      gamebook       -> n.gamebook,
      glyphs         -> n.glyphs.nonEmpty,
      score          -> n.score,
      clock          -> n.clock,
      crazy          -> n.crazyData,
      forceVariation -> w.boolO(n.forceVariation),
      order -> {
        (n.children.nodes.sizeIs > 1) option n.children.nodes.map(_.id)
      }
    )
  }

  import Node.Root
  implicit private[study] lazy val NodeRootBSONHandler: BSON[Root] = new BSON[Root] {
    import Node.BsonFields._
    def reads(fullReader: Reader) = {
      val rootNode = fullReader.doc.getAsOpt[Bdoc](Path.rootDbKey) err "Missing root"
      val r        = new Reader(rootNode)
      Root(
        ply = r int ply,
        fen = r.get[FEN](fen),
        check = r boolD check,
        shapes = r.getO[Shapes](shapes) | Shapes.empty,
        comments = r.getO[Comments](comments) | Comments.empty,
        gamebook = r.getO[Gamebook](gamebook),
        glyphs = r.getO[Glyphs](glyphs) | Glyphs.empty,
        score = r.getO[Score](score),
        clock = r.getO[Centis](clock),
        crazyData = r.getO[Crazyhouse.Data](crazy),
        children = StudyFlatTree.reader.rootChildren(fullReader.doc)
      )
    }
    def writes(w: Writer, r: Root) = $doc(
      StudyFlatTree.writer.rootChildren(r) appended {
        Path.rootDbKey -> $doc(
          ply      -> r.ply,
          fen      -> r.fen,
          check    -> r.check.some.filter(identity),
          shapes   -> r.shapes.value.nonEmpty.option(r.shapes),
          comments -> r.comments.value.nonEmpty.option(r.comments),
          gamebook -> r.gamebook,
          glyphs   -> r.glyphs.nonEmpty,
          score    -> r.score,
          clock    -> r.clock,
          crazy    -> r.crazyData
        )
      }
    )
  }

  implicit val PathBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Path] = BSONStringHandler.as[Path](Path.apply, _.toString)
  implicit val VariantBSONHandler: reactivemongo.api.bson.BSONHandler[chess.variant.Variant] = tryHandler[Variant](
    { case BSONInteger(v) => Variant(v) toTry s"No such variant: $v" },
    x => BSONInteger(x.id)
  )

  implicit val PgnTagBSONHandler: reactivemongo.api.bson.BSONHandler[chess.format.pgn.Tag] = tryHandler[Tag](
    { case BSONString(v) =>
      v.split(":", 2) match {
        case Array(name, value) => Success(Tag(name, value))
        case _                  => handlerBadValue(s"Invalid pgn tag $v")
      }
    },
    t => BSONString(s"${t.name}:${t.value}")
  )
  implicit val tagsHandler: reactivemongo.api.bson.BSONHandler[chess.format.pgn.Tags] = implicitly[BSONHandler[List[Tag]]].as[Tags](Tags.apply, _.value)
  implicit private val ChapterSetupBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.study.Chapter.Setup] = Macros.handler[Chapter.Setup]
  implicit val ChapterRelayBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.study.Chapter.Relay]         = Macros.handler[Chapter.Relay]
  implicit val ChapterServerEvalBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.study.Chapter.ServerEval]    = Macros.handler[Chapter.ServerEval]
  import Chapter.Ply
  implicit val PlyBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Chapter.Ply]     = intAnyValHandler[Ply](_.value, Ply.apply)
  implicit val ChapterBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.study.Chapter] = Macros.handler[Chapter]

  implicit val PositionRefBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Position.Ref] = tryHandler[Position.Ref](
    { case BSONString(v) => Position.Ref.decode(v) toTry s"Invalid position $v" },
    x => BSONString(x.encode)
  )
  implicit val StudyMemberRoleBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.StudyMember.Role] = tryHandler[StudyMember.Role](
    { case BSONString(v) => StudyMember.Role.byId get v toTry s"Invalid role $v" },
    x => BSONString(x.id)
  )
  private case class DbMember(role: StudyMember.Role) extends AnyVal
  implicit private val DbMemberBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.study.BSONHandlers.DbMember] = Macros.handler[DbMember]
  implicit private[study] val StudyMemberBSONWriter: reactivemongo.api.bson.BSONWriter[lila.study.StudyMember]{def writeTry(x: lila.study.StudyMember): scala.util.Try[reactivemongo.api.bson.BSONDocument]} = new BSONWriter[StudyMember] {
    def writeTry(x: StudyMember) = DbMemberBSONHandler writeTry DbMember(x.role)
  }
  implicit private[study] val MembersBSONHandler: BSONHandler[StudyMembers] =
    implicitly[BSONHandler[Map[String, DbMember]]].as[StudyMembers](
      members =>
        StudyMembers(members map { case (id, dbMember) =>
          id -> StudyMember(id, dbMember.role)
        }),
      _.members.view.mapValues(m => DbMember(m.role)).toMap
    )
  import Study.Visibility
  implicit private[study] val VisibilityHandler: reactivemongo.api.bson.BSONHandler[lila.study.Study.Visibility] = tryHandler[Visibility](
    { case BSONString(v) => Visibility.byKey get v toTry s"Invalid visibility $v" },
    v => BSONString(v.key)
  )
  import Study.From
  implicit private[study] val FromHandler: reactivemongo.api.bson.BSONHandler[lila.study.Study.From] = tryHandler[From](
    { case BSONString(v) =>
      v.split(' ') match {
        case Array("scratch")   => Success(From.Scratch)
        case Array("game", id)  => Success(From.Game(id))
        case Array("study", id) => Success(From.Study(Study.Id(id)))
        case Array("relay")     => Success(From.Relay(none))
        case Array("relay", id) => Success(From.Relay(Study.Id(id).some))
        case _                  => handlerBadValue(s"Invalid from $v")
      }
    },
    x =>
      BSONString(x match {
        case From.Scratch   => "scratch"
        case From.Game(id)  => s"game $id"
        case From.Study(id) => s"study $id"
        case From.Relay(id) => s"relay${id.fold("")(" " + _)}"
      })
  )
  import Settings.UserSelection
  implicit private[study] val UserSelectionHandler: reactivemongo.api.bson.BSONHandler[lila.study.Settings.UserSelection] = tryHandler[UserSelection](
    { case BSONString(v) => UserSelection.byKey get v toTry s"Invalid user selection $v" },
    x => BSONString(x.key)
  )
  implicit val SettingsBSONHandler: lila.db.BSON[lila.study.Settings] = new BSON[Settings] {
    def reads(r: Reader) =
      Settings(
        computer = r.get[UserSelection]("computer"),
        explorer = r.get[UserSelection]("explorer"),
        cloneable = r.getO[UserSelection]("cloneable") | Settings.init.cloneable,
        shareable = r.getO[UserSelection]("shareable") | Settings.init.shareable,
        chat = r.getO[UserSelection]("chat") | Settings.init.chat,
        sticky = r.getO[Boolean]("sticky") | Settings.init.sticky,
        description = r.getO[Boolean]("description") | Settings.init.description
      )
    private val writer                 = Macros.writer[Settings]
    def writes(w: Writer, s: Settings) = writer.writeTry(s).get
  }

  import Study.Likes
  implicit val LikesBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Study.Likes] = intAnyValHandler[Likes](_.value, Likes.apply)
  import Study.Rank
  implicit private[study] val RankBSONHandler: reactivemongo.api.bson.BSONHandler[lila.study.Study.Rank] = dateIsoHandler[Rank](Iso[DateTime, Rank](Rank.apply, _.value))

  // implicit val StudyBSONHandler = BSON.LoggingHandler(logger)(Macros.handler[Study])
  implicit val StudyBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.study.Study] = Macros.handler[Study]

  implicit val lightStudyBSONReader: reactivemongo.api.bson.BSONDocumentReader[lila.study.Study.LightStudy]{def readDocument(doc: reactivemongo.api.bson.BSONDocument): scala.util.Success[lila.study.Study.LightStudy]} = new BSONDocumentReader[Study.LightStudy] {
    def readDocument(doc: BSONDocument) =
      Success(
        Study.LightStudy(
          isPublic = doc.string("visibility") has "public",
          contributors = doc.getAsOpt[StudyMembers]("members").??(_.contributorIds)
        )
      )
  }

  implicit val ChapterMetadataBSONReader: reactivemongo.api.bson.BSONDocumentReader[lila.study.Chapter.Metadata] = new BSONDocumentReader[Chapter.Metadata] {
    def readDocument(doc: Bdoc) = for {
      id    <- doc.getAsTry[Chapter.Id]("_id")
      name  <- doc.getAsTry[Chapter.Name]("name")
      setup <- doc.getAsTry[Chapter.Setup]("setup")
      outcome = doc
        .getAsOpt[List[String]]("tags")
        .flatMap {
          _.headOption // because only the Result: tag is fetched by metadataProjection
            .map(_ drop 7)
            .map(Outcome.fromResult)
        }
      hasRelayPath = doc.getAsOpt[Bdoc]("relay").flatMap(_ string "path").exists(_.nonEmpty)
    } yield Chapter.Metadata(id, name, setup, outcome, hasRelayPath)
  }
}
