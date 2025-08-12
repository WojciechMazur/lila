package lila.notify

import chess.Color
import lila.db.BSON.{ Reader, Writer }
import lila.db.dsl._
import lila.db.{ dsl, BSON }
import lila.notify.InvitedToStudy.{ InvitedBy, StudyId, StudyName }
import lila.notify.MentionedInThread._
import lila.notify.Notification._
import reactivemongo.api.bson._

private object BSONHandlers {

  implicit val NotifiesHandler: reactivemongo.api.bson.BSONHandler[lila.notify.Notification.Notifies] = stringAnyValHandler[Notifies](_.value, Notifies.apply)

  implicit val MentionByHandler: reactivemongo.api.bson.BSONHandler[lila.notify.MentionedInThread.MentionedBy] = stringAnyValHandler[MentionedBy](_.value, MentionedBy.apply)
  implicit val TopicHandler: reactivemongo.api.bson.BSONHandler[lila.notify.MentionedInThread.Topic]     = stringAnyValHandler[Topic](_.value, Topic.apply)
  implicit val TopicIdHandler: reactivemongo.api.bson.BSONHandler[lila.notify.MentionedInThread.TopicId]   = stringAnyValHandler[TopicId](_.value, TopicId.apply)
  implicit val CategoryHandler: reactivemongo.api.bson.BSONHandler[lila.notify.MentionedInThread.Category]  = stringAnyValHandler[Category](_.value, Category.apply)
  implicit val PostIdHandler: reactivemongo.api.bson.BSONHandler[lila.notify.MentionedInThread.PostId]    = stringAnyValHandler[PostId](_.value, PostId.apply)

  implicit val InvitedToStudyByHandler: reactivemongo.api.bson.BSONHandler[lila.notify.InvitedToStudy.InvitedBy] = stringAnyValHandler[InvitedBy](_.value, InvitedBy.apply)
  implicit val StudyNameHandler: reactivemongo.api.bson.BSONHandler[lila.notify.InvitedToStudy.StudyName]        = stringAnyValHandler[StudyName](_.value, StudyName.apply)
  implicit val StudyIdHandler: reactivemongo.api.bson.BSONHandler[lila.notify.InvitedToStudy.StudyId]          = stringAnyValHandler[StudyId](_.value, StudyId.apply)
  implicit val ReadHandler: reactivemongo.api.bson.BSONHandler[lila.notify.Notification.NotificationRead] = booleanAnyValHandler[NotificationRead](_.value, NotificationRead.apply)

  import PrivateMessage._
  implicit val PMSenderIdHandler: reactivemongo.api.bson.BSONHandler[lila.notify.PrivateMessage.Sender]     = stringAnyValHandler[Sender](_.value, Sender.apply)
  implicit val PMTextHandler: reactivemongo.api.bson.BSONHandler[lila.notify.PrivateMessage.Text]         = stringAnyValHandler[Text](_.value, Text.apply)
  implicit val PrivateMessageHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.PrivateMessage] = Macros.handler[PrivateMessage]

  implicit val TeamIdHandler: reactivemongo.api.bson.BSONHandler[lila.notify.TeamJoined.Id]     = stringAnyValHandler[TeamJoined.Id](_.value, TeamJoined.Id.apply)
  implicit val TeamNameHandler: reactivemongo.api.bson.BSONHandler[lila.notify.TeamJoined.Name]   = stringAnyValHandler[TeamJoined.Name](_.value, TeamJoined.Name.apply)
  implicit val TeamJoinedHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.TeamJoined] = Macros.handler[TeamJoined]

  implicit val GameEndGameIdHandler: reactivemongo.api.bson.BSONHandler[lila.notify.GameEnd.GameId] = stringAnyValHandler[GameEnd.GameId](_.value, GameEnd.GameId.apply)
  implicit val GameEndOpponentHandler: reactivemongo.api.bson.BSONHandler[lila.notify.GameEnd.OpponentId] =
    stringAnyValHandler[GameEnd.OpponentId](_.value, GameEnd.OpponentId.apply)
  implicit val GameEndWinHandler: reactivemongo.api.bson.BSONHandler[lila.notify.GameEnd.Win] = booleanAnyValHandler[GameEnd.Win](_.value, GameEnd.Win.apply)
  implicit val GameEndHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.GameEnd]    = Macros.handler[GameEnd]

  implicit val TitledTournamentInvitationHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.TitledTournamentInvitation] = Macros.handler[TitledTournamentInvitation]

  implicit val PlanStartHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.PlanStart]  = Macros.handler[PlanStart]
  implicit val PlanExpireHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.PlanExpire] = Macros.handler[PlanExpire]

  implicit val RatingRefundHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.RatingRefund] = Macros.handler[RatingRefund]
  implicit val CorresAlarmHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.CorresAlarm]  = Macros.handler[CorresAlarm]
  implicit val IrwinDoneHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.IrwinDone]    = Macros.handler[IrwinDone]
  implicit val KaladinDoneHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.KaladinDone]  = Macros.handler[KaladinDone]
  implicit val GenericLinkHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.GenericLink]  = Macros.handler[GenericLink]

  implicit val ColorBSONHandler: reactivemongo.api.bson.BSONHandler[chess.Color] = BSONBooleanHandler.as[Color](Color.fromWhite, _.white)

  implicit val NotificationContentHandler: lila.db.BSON[lila.notify.NotificationContent] = new BSON[NotificationContent] {

    private def writeNotificationContent(notificationContent: NotificationContent) = {
      notificationContent match {
        case MentionedInThread(mentionedBy, topic, topicId, category, postId) =>
          $doc(
            "mentionedBy" -> mentionedBy,
            "topic"       -> topic,
            "topicId"     -> topicId,
            "category"    -> category,
            "postId"      -> postId
          )
        case InvitedToStudy(invitedBy, studyName, studyId) =>
          $doc("invitedBy" -> invitedBy, "studyName" -> studyName, "studyId" -> studyId)
        case p: PrivateMessage             => PrivateMessageHandler.writeTry(p).get
        case t: TeamJoined                 => TeamJoinedHandler.writeTry(t).get
        case x: TitledTournamentInvitation => TitledTournamentInvitationHandler.writeTry(x).get
        case x: GameEnd                    => GameEndHandler.writeTry(x).get
        case x: PlanStart                  => PlanStartHandler.writeTry(x).get
        case x: PlanExpire                 => PlanExpireHandler.writeTry(x).get
        case x: RatingRefund               => RatingRefundHandler.writeTry(x).get
        case ReportedBanned                => $empty
        case CoachReview                   => $empty
        case x: CorresAlarm                => CorresAlarmHandler.writeTry(x).get
        case x: IrwinDone                  => IrwinDoneHandler.writeTry(x).get
        case x: KaladinDone                => KaladinDoneHandler.writeTry(x).get
        case x: GenericLink                => GenericLinkHandler.writeTry(x).get
      }
    } ++ $doc("type" -> notificationContent.key)

    private def readMentionedNotification(reader: Reader): MentionedInThread = {
      val mentionedBy = reader.get[MentionedBy]("mentionedBy")
      val topic       = reader.get[Topic]("topic")
      val topicId     = reader.get[TopicId]("topicId")
      val category    = reader.get[Category]("category")
      val postNumber  = reader.get[PostId]("postId")

      MentionedInThread(mentionedBy, topic, topicId, category, postNumber)
    }

    private def readInvitedStudyNotification(reader: Reader): NotificationContent = {
      val invitedBy = reader.get[InvitedBy]("invitedBy")
      val studyName = reader.get[StudyName]("studyName")
      val studyId   = reader.get[StudyId]("studyId")

      InvitedToStudy(invitedBy, studyName, studyId)
    }

    def reads(reader: Reader): NotificationContent =
      reader.str("type") match {
        case "mention"        => readMentionedNotification(reader)
        case "invitedStudy"   => readInvitedStudyNotification(reader)
        case "privateMessage" => PrivateMessageHandler.readTry(reader.doc).get
        case "teamJoined"     => TeamJoinedHandler.readTry(reader.doc).get
        case "titledTourney"  => TitledTournamentInvitationHandler.readTry(reader.doc).get
        case "gameEnd"        => GameEndHandler.readTry(reader.doc).get
        case "planStart"      => PlanStartHandler.readTry(reader.doc).get
        case "planExpire"     => PlanExpireHandler.readTry(reader.doc).get
        case "ratingRefund"   => RatingRefundHandler.readTry(reader.doc).get
        case "reportedBanned" => ReportedBanned
        case "coachReview"    => CoachReview
        case "corresAlarm"    => CorresAlarmHandler.readTry(reader.doc).get
        case "irwinDone"      => IrwinDoneHandler.readTry(reader.doc).get
        case "kaladinDone"    => KaladinDoneHandler.readTry(reader.doc).get
        case "genericLink"    => GenericLinkHandler.readTry(reader.doc).get
      }

    def writes(writer: Writer, n: NotificationContent): dsl.Bdoc = writeNotificationContent(n)
  }

  implicit val NotificationBSONHandler: reactivemongo.api.bson.BSONDocumentHandler[lila.notify.Notification] = Macros.handler[Notification]
}
