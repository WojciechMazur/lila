package lila.ublog

import org.joda.time.DateTime
import play.api.i18n.Lang
import reactivemongo.api.bson._
import scala.util.{ Success, Try }

import lila.common.Iso
import lila.db.dsl._

private object UblogBsonHandlers {

  import lila.memo.PicfitImage.imageIdBSONHandler
  import UblogPost.{ LightPost, Likes, PreviewPost, Rank, Recorded, Views }

  implicit val blogIdHandler: reactivemongo.api.bson.BSONHandler[lila.ublog.UblogBlog.Id] = tryHandler[UblogBlog.Id](
    { case BSONString(v) => UblogBlog.Id(v).toTry(s"Invalid blog id $v") },
    id => BSONString(id.full)
  )
  implicit val blogBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.ublog.UblogBlog] = Macros.handler[UblogBlog]

  implicit val postIdBSONHandler: reactivemongo.api.bson.BSONHandler[lila.ublog.UblogPost.Id] = stringAnyValHandler[UblogPost.Id](_.value, UblogPost.Id)
  implicit val topicBsonHandler: reactivemongo.api.bson.BSONHandler[lila.ublog.UblogTopic]  = stringAnyValHandler[UblogTopic](_.value, UblogTopic.apply)
  implicit val topicsBsonHandler: reactivemongo.api.bson.BSONReader[List[lila.ublog.UblogTopic]] = implicitly[BSONReader[List[UblogTopic]]]
    .afterRead(_.filter(t => UblogTopic.exists(t.value)))
  implicit val langBsonHandler: reactivemongo.api.bson.BSONHandler[play.api.i18n.Lang]        = stringAnyValHandler[Lang](_.code, Lang.apply)
  implicit val recordedBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.ublog.UblogPost.Recorded]    = Macros.handler[Recorded]
  implicit val imageBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.ublog.UblogImage]       = Macros.handler[UblogImage]
  implicit val likesBSONHandler: reactivemongo.api.bson.BSONHandler[lila.ublog.UblogPost.Likes]       = intAnyValHandler[Likes](_.value, Likes)
  implicit val viewsBSONHandler: reactivemongo.api.bson.BSONHandler[lila.ublog.UblogPost.Views]       = intAnyValHandler[Views](_.value, Views)
  implicit val rankBSONHandler: reactivemongo.api.bson.BSONHandler[lila.ublog.UblogPost.Rank]        = dateIsoHandler[Rank](Iso[DateTime, Rank](Rank, _.value))
  implicit val postBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.ublog.UblogPost]        = Macros.handler[UblogPost]
  implicit val lightPostBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.ublog.UblogPost.LightPost]   = Macros.handler[LightPost]
  implicit val previewPostBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.ublog.UblogPost.PreviewPost] = Macros.handler[PreviewPost]

  val lightPostProjection = $doc("title" -> true)
  val previewPostProjection =
    $doc(
      "blog"    -> true,
      "title"   -> true,
      "intro"   -> true,
      "image"   -> true,
      "created" -> true,
      "lived"   -> true,
      "topics"  -> true
    )
}
