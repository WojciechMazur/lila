// @GENERATOR:play-routes-compiler
// @SOURCE:conf/routes

import play.api.mvc.Call




// @LINE:4
package controllers {

  // @LINE:580
  final class ReverseForumPost {

  
    // @LINE:580
    def search(text:String = "", page:Int = 1): Call = {
      
      Call("GET", "/" + "forum/search" + play.core.routing.queryString(List(if(text == "") None else Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("text", text)), if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:591
    def edit(id:String): Call = {
      
      Call("POST", "/" + "forum/post/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:589
    def delete(categSlug:String, id:String): Call = {
      
      Call("POST", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categSlug", categSlug)) + "/delete/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:592
    def redirect(id:String): Call = {
      
      Call("GET", "/" + "forum/redirect/post/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:590
    def react(categSlug:String, id:String, reaction:String, v:Boolean): Call = {
      
      Call("POST", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categSlug", categSlug)) + "/react/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("reaction", reaction)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)))
    }
  
    // @LINE:588
    def create(categSlug:String, slug:String, page:Int = 1): Call = {
      
      Call("POST", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categSlug", categSlug)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("slug", slug)) + "/new" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
  }

  // @LINE:777
  final class ReverseOAuthToken {

  
    // @LINE:777
    def index: Call = {
      
      Call("GET", "/" + "account/oauth/token")
    }
  
    // @LINE:778
    def create: Call = {
      
      Call("GET", "/" + "account/oauth/token/create")
    }
  
    // @LINE:779
    def createApply: Call = {
      
      Call("POST", "/" + "account/oauth/token/create")
    }
  
    // @LINE:780
    def delete(id:String): Call = {
      
      Call("POST", "/" + "account/oauth/token/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/delete")
    }
  
  }

  // @LINE:274
  final class ReversePractice {

  
    // @LINE:282
    def showChapter(sectionId:String, studySlug:String, studyId:String, chapterId:String): Call = {
      
      Call("GET", "/" + "practice/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("sectionId", sectionId)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("studySlug", studySlug)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("studyId", studyId)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId)))
    }
  
    // @LINE:281
    def show(sectionId:String, studySlug:String, studyId:String): Call = {
      
      Call("GET", "/" + "practice/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("sectionId", sectionId)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("studySlug", studySlug)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("studyId", studyId)))
    }
  
    // @LINE:276
    def config: Call = {
      
      Call("GET", "/" + "practice/config")
    }
  
    // @LINE:277
    def configSave: Call = {
      
      Call("POST", "/" + "practice/config")
    }
  
    // @LINE:283
    def complete(chapterId:String, moves:Int): Call = {
      
      Call("POST", "/" + "practice/complete/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("moves", moves)))
    }
  
    // @LINE:275
    def chapter(studyId:String, chapterId:String): Call = {
      
      Call("GET", "/" + "practice/load/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("studyId", studyId)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId)))
    }
  
    // @LINE:279
    def showSection(sectionId:String): Call = {
      
      Call("GET", "/" + "practice/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("sectionId", sectionId)))
    }
  
    // @LINE:278
    def reset: Call = {
      
      Call("POST", "/" + "practice/reset")
    }
  
    // @LINE:280
    def showStudySlug(sectionId:String, studySlug:String): Call = {
      
      Call("GET", "/" + "practice/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("sectionId", sectionId)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("studySlug", studySlug)))
    }
  
    // @LINE:274
    def index: Call = {
      
      Call("GET", "/" + "practice")
    }
  
  }

  // @LINE:123
  final class ReverseOpening {

  
    // @LINE:125
    def wikiWrite(key:String, moves:String): Call = {
      
      Call("POST", "/" + "opening/wiki/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("key", key)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("moves", moves)))
    }
  
    // @LINE:123
    def index(q:Option[String] = None): Call = {
      
      Call("GET", "/" + "opening" + play.core.routing.queryString(List(if(q == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("q", q)))))
    }
  
    // @LINE:124
    def config(key:String): Call = {
      
      Call("POST", "/" + "opening/config/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("key", key)))
    }
  
    // @LINE:126
    def tree: Call = {
      
      Call("GET", "/" + "opening/tree")
    }
  
    // @LINE:127
    def byKeyAndMoves(key:String, moves:String): Call = {
    
      (key: @unchecked, moves: @unchecked) match {
      
        // @LINE:127
        case (key, moves) if moves == "" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("moves", ""))); _rrc
          Call("GET", "/" + "opening/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("key", key)))
      
        // @LINE:128
        case (key, moves)  =>
          
          Call("GET", "/" + "opening/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("key", key)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("moves", moves)))
      
      }
    
    }
  
  }

  // @LINE:259
  final class ReversePlan {

  
    // @LINE:263
    def cancel: Call = {
      
      Call("POST", "/" + "patron/cancel")
    }
  
    // @LINE:264
    def webhook: Call = {
      
      Call("POST", "/" + "patron/webhook")
    }
  
    // @LINE:265
    def stripeCheckout: Call = {
      
      Call("POST", "/" + "patron/stripe/checkout")
    }
  
    // @LINE:269
    def payPalCheckout: Call = {
      
      Call("POST", "/" + "patron/paypal/checkout")
    }
  
    // @LINE:270
    def payPalCapture(id:String): Call = {
      
      Call("POST", "/" + "patron/paypal/capture/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:266
    def updatePayment: Call = {
      
      Call("POST", "/" + "patron/stripe/update-payment")
    }
  
    // @LINE:261
    def list: Call = {
      
      Call("GET", "/" + "patron/list")
    }
  
    // @LINE:260
    def thanks: Call = {
      
      Call("GET", "/" + "patron/thanks")
    }
  
    // @LINE:267
    def updatePaymentCallback: Call = {
      
      Call("GET", "/" + "patron/stripe/update-payment")
    }
  
    // @LINE:262
    def switch: Call = {
      
      Call("POST", "/" + "patron/switch")
    }
  
    // @LINE:259
    def index: Call = {
      
      Call("GET", "/" + "patron")
    }
  
    // @LINE:271
    def features: Call = {
      
      Call("GET", "/" + "features")
    }
  
    // @LINE:268
    def payPalIpn: Call = {
      
      Call("POST", "/" + "patron/ipn")
    }
  
  }

  // @LINE:538
  final class ReverseGameMod {

  
    // @LINE:538
    def index(username:String): Call = {
      
      Call("GET", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/games")
    }
  
    // @LINE:539
    def post(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/games")
    }
  
  }

  // @LINE:620
  final class ReverseImporter {

  
    // @LINE:620
    def importGame: Call = {
      
      Call("GET", "/" + "paste")
    }
  
    // @LINE:621
    def sendGame: Call = {
      
      Call("POST", "/" + "import")
    }
  
    // @LINE:622
    def masterGame(id:String, color:String): Call = {
      
      Call("GET", "/" + "import/master/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("color", color)))
    }
  
    // @LINE:698
    def apiSendGame: Call = {
      
      Call("POST", "/" + "api/import")
    }
  
  }

  // @LINE:492
  final class ReverseI18n {

  
    // @LINE:492
    def select: Call = {
      
      Call("POST", "/" + "translation/select")
    }
  
  }

  // @LINE:785
  final class ReverseEvent {

  
    // @LINE:785
    def show(id:String): Call = {
      
      Call("GET", "/" + "event/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:789
    def cloneE(id:String): Call = {
      
      Call("GET", "/" + "event/manager/clone/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:787
    def edit(id:String): Call = {
      
      Call("GET", "/" + "event/manager/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:791
    def create: Call = {
      
      Call("POST", "/" + "event/manager")
    }
  
    // @LINE:786
    def manager: Call = {
      
      Call("GET", "/" + "event/manager")
    }
  
    // @LINE:790
    def form: Call = {
      
      Call("GET", "/" + "event/manager/new")
    }
  
    // @LINE:788
    def update(id:String): Call = {
      
      Call("POST", "/" + "event/manager/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
  }

  // @LINE:63
  final class ReverseUserTournament {

  
    // @LINE:63
    def path(username:String, path:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/tournaments/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("path", path)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
  }

  // @LINE:286
  final class ReverseStreamer {

  
    // @LINE:286
    def index(page:Int = 1): Call = {
      
      Call("GET", "/" + "streamer" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:296
    def show(username:String): Call = {
      
      Call("GET", "/" + "streamer/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:290
    def edit: Call = {
      
      Call("GET", "/" + "streamer/edit")
    }
  
    // @LINE:294
    def picture: Call = {
      
      Call("GET", "/" + "streamer/picture/edit")
    }
  
    // @LINE:291
    def create: Call = {
      
      Call("POST", "/" + "streamer/new")
    }
  
    // @LINE:287
    def featured: Call = {
      
      Call("GET", "/" + "api/streamer/featured")
    }
  
    // @LINE:293
    def approvalRequest: Call = {
      
      Call("POST", "/" + "streamer/approval/request")
    }
  
    // @LINE:288
    def live: Call = {
      
      Call("GET", "/" + "api/streamer/live")
    }
  
    // @LINE:297
    def redirect(username:String): Call = {
      
      Call("GET", "/" + "streamer/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/redirect")
    }
  
    // @LINE:295
    def pictureApply: Call = {
      
      Call("POST", "/" + "upload/image/streamer")
    }
  
    // @LINE:292
    def editApply: Call = {
      
      Call("POST", "/" + "streamer/edit")
    }
  
  }

  // @LINE:15
  final class ReverseTimeline {

  
    // @LINE:15
    def home: Call = {
      
      Call("GET", "/" + "timeline")
    }
  
    // @LINE:16
    def unsub(channel:String): Call = {
      
      Call("POST", "/" + "timeline/unsub/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("channel", channel)))
    }
  
  }

  // @LINE:56
  final class ReverseInsight {

  
    // @LINE:56
    def refresh(username:String): Call = {
      
      Call("POST", "/" + "insights/refresh/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:57
    def json(username:String): Call = {
      
      Call("POST", "/" + "insights/data/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:58
    def index(username:String): Call = {
      
      Call("GET", "/" + "insights/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:59
    def path(username:String, metric:String, dimension:String, filters:String): Call = {
    
      (username: @unchecked, metric: @unchecked, dimension: @unchecked, filters: @unchecked) match {
      
        // @LINE:59
        case (username, metric, dimension, filters) if filters == "" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("filters", ""))); _rrc
          Call("GET", "/" + "insights/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("metric", metric)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("dimension", dimension)))
      
        // @LINE:60
        case (username, metric, dimension, filters)  =>
          
          Call("GET", "/" + "insights/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("metric", metric)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("dimension", dimension)) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("filters", filters))
      
      }
    
    }
  
  }

  // @LINE:194
  final class ReverseStudy {

  
    // @LINE:206
    def show(id:String): Call = {
      
      Call("GET", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:220
    def multiBoard(id:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/multi-board" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:225
    def topicAutocomplete: Call = {
      
      Call("GET", "/" + "study/topic/autocomplete")
    }
  
    // @LINE:196
    def all(order:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/all/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:216
    def chapterMeta(id:String, chapterId:String): Call = {
      
      Call("GET", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId) + "/meta")
    }
  
    // @LINE:205
    def search(q:String = "", page:Int = 1): Call = {
      
      Call("GET", "/" + "study/search" + play.core.routing.queryString(List(if(q == "") None else Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("q", q)), if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:203
    def exportPgn(username:String): Call = {
      
      Call("GET", "/" + "study/by/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/export.pgn")
    }
  
    // @LINE:210
    def chapterPgn(id:String, chapterId:String): Call = {
      
      Call("GET", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId) + ".pgn")
    }
  
    // @LINE:207
    def create: Call = {
      
      Call("POST", "/" + "study")
    }
  
    // @LINE:224
    def byTopic(topic:String, order:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/topic/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("topic", topic)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:195
    def staffPicks: Call = {
      
      Call("GET", "/" + "study/staff-picks")
    }
  
    // @LINE:221
    def admin(id:String): Call = {
      
      Call("POST", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/admin")
    }
  
    // @LINE:211
    def chapterGif(id:String, chapterId:String, theme:Option[String], piece:Option[String]): Call = {
      
      Call("GET", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId) + ".gif" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("theme", theme)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("piece", piece)))))
    }
  
    // @LINE:208
    def createAs: Call = {
      
      Call("POST", "/" + "study/as")
    }
  
    // @LINE:197
    def mine(order:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/mine/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:219
    def importPgn(id:String): Call = {
      
      Call("POST", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/import-pgn")
    }
  
    // @LINE:218
    def clearChat(id:String): Call = {
      
      Call("POST", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/clear-chat")
    }
  
    // @LINE:200
    def minePrivate(order:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/private/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:227
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/study")
    }
  
    // @LINE:204
    def byOwner(username:String, order:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/by/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:228
    def apiPgn(id:String): Call = {
      
      Call("GET", "/" + "api/study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + ".pgn")
    }
  
    // @LINE:209
    def pgn(id:String): Call = {
      
      Call("GET", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + ".pgn")
    }
  
    // @LINE:226
    def glyphs(lang:String): Call = {
      
      Call("GET", "/" + "study/glyphs/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang)) + ".json")
    }
  
    // @LINE:198
    def mineMember(order:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/member/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:215
    def chapter(id:String, chapterId:String): Call = {
      
      Call("GET", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId))
    }
  
    // @LINE:212
    def delete(id:String): Call = {
      
      Call("POST", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/delete")
    }
  
    // @LINE:199
    def minePublic(order:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/public/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:213
    def cloneStudy(id:String): Call = {
      
      Call("GET", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/clone")
    }
  
    // @LINE:194
    def allDefault(page:Int = 1): Call = {
      
      Call("GET", "/" + "study" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:214
    def cloneApply(id:String): Call = {
      
      Call("POST", "/" + "study/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/cloneApply")
    }
  
    // @LINE:217
    def embed(id:String, chapterId:String): Call = {
      
      Call("GET", "/" + "study/embed/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId))
    }
  
    // @LINE:222
    def topics: Call = {
      
      Call("GET", "/" + "study/topic")
    }
  
    // @LINE:201
    def mineLikes(order:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/likes/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:202
    def byOwnerDefault(username:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "study/by/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:223
    def setTopics: Call = {
      
      Call("POST", "/" + "study/topic")
    }
  
  }

  // @LINE:465
  final class ReverseSetup {

  
    // @LINE:468
    def hook(sri:String): Call = {
      
      Call("POST", "/" + "setup/hook/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("sri", sri)))
    }
  
    // @LINE:470
    def validateFen: Call = {
      
      Call("GET", "/" + "setup/validate-fen")
    }
  
    // @LINE:728
    def boardApiHook: Call = {
      
      Call("POST", "/" + "api/board/seek")
    }
  
    // @LINE:688
    def apiAi: Call = {
      
      Call("POST", "/" + "api/challenge/ai")
    }
  
    // @LINE:466
    def friend(user:Option[String] = None): Call = {
      
      Call("POST", "/" + "setup/friend" + play.core.routing.queryString(List(if(user == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("user", user)))))
    }
  
    // @LINE:467
    def like(sri:String, gameId:String): Call = {
      
      Call("POST", "/" + "setup/hook/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("sri", sri)) + "/like/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId)))
    }
  
    // @LINE:469
    def filterForm: Call = {
      
      Call("GET", "/" + "setup/filter")
    }
  
    // @LINE:465
    def ai: Call = {
      
      Call("POST", "/" + "setup/ai")
    }
  
  }

  // @LINE:140
  final class ReverseExport {

  
    // @LINE:448
    def gif(gameId:String, color:String, theme:Option[String], piece:Option[String]): Call = {
    
      (gameId: @unchecked, color: @unchecked, theme: @unchecked, piece: @unchecked) match {
      
        // @LINE:448
        case (gameId, color, theme, piece) if color == "white" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("color", "white"))); _rrc
          Call("GET", "/" + "game/export/gif/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + ".gif" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("theme", theme)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("piece", piece)))))
      
        // @LINE:449
        case (gameId, color, theme, piece)  =>
          
          Call("GET", "/" + "game/export/gif/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + ".gif" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("theme", theme)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("piece", piece)))))
      
      }
    
    }
  
    // @LINE:447
    def gameThumbnail(gameId:String, theme:Option[String], piece:Option[String]): Call = {
      
      Call("GET", "/" + "game/export/gif/thumbnail/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + ".gif" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("theme", theme)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("piece", piece)))))
    }
  
    // @LINE:140
    def puzzleThumbnail(id:String, theme:Option[String], piece:Option[String]): Call = {
      
      Call("GET", "/" + "training/export/gif/thumbnail/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + ".gif" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("theme", theme)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("piece", piece)))))
    }
  
    // @LINE:446
    def legacyGameThumbnail(gameId:String, theme:Option[String], piece:Option[String]): Call = {
      
      Call("GET", "/" + "game/export/png/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + ".png" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("theme", theme)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("piece", piece)))))
    }
  
    // @LINE:450
    def fenThumbnail(fen:String, color:String = "white", lastMove:Option[String], variant:Option[String], theme:Option[String], piece:Option[String]): Call = {
      
      Call("GET", "/" + "export/fen.gif" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("fen", fen)), if(color == "white") None else Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("color", color)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("lastMove", lastMove)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("variant", variant)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("theme", theme)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("piece", piece)))))
    }
  
  }

  // @LINE:131
  final class ReverseCoordinate {

  
    // @LINE:131
    def home: Call = {
      
      Call("GET", "/" + "training/coordinate")
    }
  
    // @LINE:132
    def score: Call = {
      
      Call("POST", "/" + "training/coordinate/score")
    }
  
    // @LINE:133
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/training/coordinate")
    }
  
  }

  // @LINE:105
  final class ReverseBlog {

  
    // @LINE:105
    def index(page:Int = 1): Call = {
      
      Call("GET", "/" + "blog" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:120
    def show(id:String, slug:String, ref:Option[String] = None): Call = {
      
      Call("GET", "/" + "blog/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("slug", slug)) + play.core.routing.queryString(List(if(ref == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("ref", ref)))))
    }
  
    // @LINE:112
    def sitemapTxt: Call = {
      
      Call("GET", "/" + "blog.txt")
    }
  
    // @LINE:121
    def preview(token:String): Call = {
      
      Call("GET", "/" + "blog/prismic-preview" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("token", token)))))
    }
  
    // @LINE:106
    def all: Call = {
      
      Call("GET", "/" + "blog/all")
    }
  
    // @LINE:111
    def atom: Call = {
      
      Call("GET", "/" + "blog.atom")
    }
  
    // @LINE:108
    def discuss(id:String): Call = {
      
      Call("GET", "/" + "blog/discuss/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:107
    def year(year:Int): Call = {
      
      Call("GET", "/" + "blog/" + implicitly[play.api.mvc.PathBindable[Int]].unbind("year", year))
    }
  
  }

  // @LINE:607
  final class ReverseCoach {

  
    // @LINE:614
    def show(username:String): Call = {
      
      Call("GET", "/" + "coach/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:608
    def edit: Call = {
      
      Call("GET", "/" + "coach/edit")
    }
  
    // @LINE:612
    def approveReview(id:String): Call = {
      
      Call("POST", "/" + "coach/approve-review/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:610
    def picture: Call = {
      
      Call("GET", "/" + "coach/picture/edit")
    }
  
    // @LINE:616
    def search(lang:String, order:String, country:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "coach/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("country", country)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("order", order)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:617
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/coach")
    }
  
    // @LINE:615
    def review(username:String): Call = {
      
      Call("POST", "/" + "coach/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/review")
    }
  
    // @LINE:607
    def all(page:Int = 1): Call = {
      
      Call("GET", "/" + "coach" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:613
    def modReview(id:String): Call = {
      
      Call("POST", "/" + "coach/mod-review/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:611
    def pictureApply: Call = {
      
      Call("POST", "/" + "upload/image/coach")
    }
  
    // @LINE:609
    def editApply: Call = {
      
      Call("POST", "/" + "coach/edit")
    }
  
  }

  // @LINE:495
  final class ReverseAuth {

  
    // @LINE:504
    def fixEmail: Call = {
      
      Call("POST", "/" + "signup/fix-email")
    }
  
    // @LINE:508
    def passwordResetSent(email:String): Call = {
      
      Call("GET", "/" + "password/reset/sent/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("email", email)))
    }
  
    // @LINE:516
    def magicLinkApply: Call = {
      
      Call("POST", "/" + "auth/magic-link/send")
    }
  
    // @LINE:497
    def loginLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/login")
    }
  
    // @LINE:502
    def signupLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/signup")
    }
  
    // @LINE:506
    def passwordReset: Call = {
      
      Call("GET", "/" + "password/reset")
    }
  
    // @LINE:517
    def magicLinkSent(email:String): Call = {
      
      Call("GET", "/" + "auth/magic-link/sent/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("email", email)))
    }
  
    // @LINE:509
    def passwordResetConfirm(token:String): Call = {
      
      Call("GET", "/" + "password/reset/confirm/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("token", token)))
    }
  
    // @LINE:518
    def magicLinkLogin(token:String): Call = {
      
      Call("GET", "/" + "auth/magic-link/login/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("token", token)))
    }
  
    // @LINE:513
    def loginWithToken(token:String): Call = {
      
      Call("GET", "/" + "auth/token/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("token", token)))
    }
  
    // @LINE:500
    def signup: Call = {
      
      Call("GET", "/" + "signup")
    }
  
    // @LINE:503
    def checkYourEmail: Call = {
      
      Call("GET", "/" + "signup/check-your-email")
    }
  
    // @LINE:507
    def passwordResetApply: Call = {
      
      Call("POST", "/" + "password/reset/send")
    }
  
    // @LINE:499
    def logout: Call = {
      
      Call("POST", "/" + "logout")
    }
  
    // @LINE:514
    def loginWithTokenPost(token:String, referrer:Option[String]): Call = {
      
      Call("POST", "/" + "auth/token/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("token", token)) + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("referrer", referrer)))))
    }
  
    // @LINE:515
    def magicLink: Call = {
      
      Call("GET", "/" + "auth/magic-link")
    }
  
    // @LINE:510
    def passwordResetConfirmApply(token:String): Call = {
      
      Call("POST", "/" + "password/reset/confirm/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("token", token)))
    }
  
    // @LINE:501
    def signupPost: Call = {
      
      Call("POST", "/" + "signup")
    }
  
    // @LINE:505
    def signupConfirmEmail(token:String): Call = {
      
      Call("GET", "/" + "signup/confirm/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("token", token)))
    }
  
    // @LINE:496
    def authenticate: Call = {
      
      Call("POST", "/" + "login")
    }
  
    // @LINE:511
    def setFingerPrint(fp:String, ms:Int): Call = {
      
      Call("POST", "/" + "auth/set-fp/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("fp", fp)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("ms", ms)))
    }
  
    // @LINE:498
    def logoutGet: Call = {
      
      Call("GET", "/" + "logout")
    }
  
    // @LINE:495
    def login: Call = {
      
      Call("GET", "/" + "login")
    }
  
    // @LINE:512
    def makeLoginToken: Call = {
      
      Call("POST", "/" + "auth/token")
    }
  
  }

  // @LINE:188
  final class ReverseUserAnalysis {

  
    // @LINE:188
    def help: Call = {
      
      Call("GET", "/" + "analysis/help")
    }
  
    // @LINE:312
    def forecasts(fullId:String): Call = {
      
      Call("POST", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("fullId", fullId) + "/forecasts")
    }
  
    // @LINE:311
    def game(gameId:String, color:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color) + "/analysis")
    }
  
    // @LINE:313
    def forecastsOnMyTurn(fullId:String, uci:String): Call = {
      
      Call("POST", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("fullId", fullId) + "/forecasts/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("uci", uci)))
    }
  
    // @LINE:189
    def pgn(pgn:String): Call = {
      
      Call("GET", "/" + "analysis/pgn/" + implicitly[play.api.mvc.PathBindable[String]].unbind("pgn", pgn))
    }
  
    // @LINE:190
    def parseArg(something:String): Call = {
      
      Call("GET", "/" + "analysis/" + implicitly[play.api.mvc.PathBindable[String]].unbind("something", something))
    }
  
    // @LINE:191
    def index: Call = {
      
      Call("GET", "/" + "analysis")
    }
  
  }

  // @LINE:310
  final class ReverseEditor {

  
    // @LINE:310
    def game(gameId:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/edit")
    }
  
    // @LINE:625
    def data: Call = {
      
      Call("GET", "/" + "editor.json")
    }
  
    // @LINE:626
    def load(urlFen:String): Call = {
      
      Call("GET", "/" + "editor/" + implicitly[play.api.mvc.PathBindable[String]].unbind("urlFen", urlFen))
    }
  
    // @LINE:627
    def index: Call = {
      
      Call("GET", "/" + "editor")
    }
  
  }

  // @LINE:760
  final class ReverseTutor {

  
    // @LINE:761
    def user(username:String): Call = {
      
      Call("GET", "/" + "tutor/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:763
    def perf(username:String, perf:String): Call = {
      
      Call("GET", "/" + "tutor/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perf", perf)))
    }
  
    // @LINE:767
    def time(username:String, perf:String): Call = {
      
      Call("GET", "/" + "tutor/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perf", perf)) + "/time")
    }
  
    // @LINE:762
    def refresh(username:String): Call = {
      
      Call("POST", "/" + "tutor/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/refresh")
    }
  
    // @LINE:766
    def phases(username:String, perf:String): Call = {
      
      Call("GET", "/" + "tutor/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perf", perf)) + "/phase")
    }
  
    // @LINE:765
    def opening(username:String, perf:String, color:String, opening:String): Call = {
      
      Call("GET", "/" + "tutor/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perf", perf)) + "/opening/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("color", color)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("opening", opening)))
    }
  
    // @LINE:760
    def home(): Call = {
      
      Call("GET", "/" + "tutor")
    }
  
    // @LINE:764
    def openings(username:String, perf:String): Call = {
      
      Call("GET", "/" + "tutor/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perf", perf)) + "/opening")
    }
  
  }

  // @LINE:473
  final class ReverseChallenge {

  
    // @LINE:475
    def accept(id:String, color:Option[String] = None): Call = {
      
      Call("POST", "/" + "challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/accept" + play.core.routing.queryString(List(if(color == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("color", color)))))
    }
  
    // @LINE:689
    def openCreate: Call = {
      
      Call("POST", "/" + "api/challenge/open")
    }
  
    // @LINE:474
    def show(id:String, color:Option[String] = None): Call = {
      
      Call("GET", "/" + "challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + play.core.routing.queryString(List(if(color == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("color", color)))))
    }
  
    // @LINE:694
    def apiStartClocks(id:String): Call = {
      
      Call("POST", "/" + "api/challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/start-clocks")
    }
  
    // @LINE:691
    def apiAccept(id:String): Call = {
      
      Call("POST", "/" + "api/challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/accept")
    }
  
    // @LINE:477
    def cancel(id:String): Call = {
      
      Call("POST", "/" + "challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/cancel")
    }
  
    // @LINE:478
    def toFriend(id:String): Call = {
      
      Call("POST", "/" + "challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/to-friend")
    }
  
    // @LINE:690
    def apiCreate(user:String): Call = {
      
      Call("POST", "/" + "api/challenge/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("user", user)))
    }
  
    // @LINE:476
    def decline(id:String): Call = {
      
      Call("POST", "/" + "challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/decline")
    }
  
    // @LINE:473
    def all: Call = {
      
      Call("GET", "/" + "challenge")
    }
  
    // @LINE:687
    def apiList: Call = {
      
      Call("GET", "/" + "api/challenge")
    }
  
    // @LINE:692
    def apiDecline(id:String): Call = {
      
      Call("POST", "/" + "api/challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/decline")
    }
  
    // @LINE:479
    def offerRematchForGame(id:String): Call = {
      
      Call("POST", "/" + "challenge/rematch-of/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:693
    def apiCancel(id:String): Call = {
      
      Call("POST", "/" + "api/challenge/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/cancel")
    }
  
  }

  // @LINE:365
  final class ReverseSwiss {

  
    // @LINE:370
    def exportTrf(id:String): Call = {
      
      Call("GET", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + ".trf")
    }
  
    // @LINE:368
    def show(id:String): Call = {
      
      Call("GET", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:666
    def apiUpdate(id:String): Call = {
      
      Call("POST", "/" + "api/swiss/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/edit")
    }
  
    // @LINE:667
    def apiJoin(id:String): Call = {
      
      Call("POST", "/" + "api/swiss/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/join")
    }
  
    // @LINE:369
    def round(id:String, round:Int): Call = {
      
      Call("GET", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/round/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("round", round)))
    }
  
    // @LINE:373
    def edit(id:String): Call = {
      
      Call("GET", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:376
    def standing(id:String, page:Int): Call = {
      
      Call("GET", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/standing/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("page", page)))
    }
  
    // @LINE:375
    def terminate(id:String): Call = {
      
      Call("POST", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/terminate")
    }
  
    // @LINE:379
    def scheduleNextRound(id:String): Call = {
      
      Call("POST", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/schedule-next-round")
    }
  
    // @LINE:669
    def apiShow(id:String): Call = {
      
      Call("GET", "/" + "api/swiss/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:380
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/swiss")
    }
  
    // @LINE:668
    def apiTerminate(id:String): Call = {
      
      Call("POST", "/" + "api/swiss/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/terminate")
    }
  
    // @LINE:665
    def apiCreate(teamId:String): Call = {
      
      Call("POST", "/" + "api/swiss/new/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("teamId", teamId)))
    }
  
    // @LINE:367
    def create(teamId:String): Call = {
      
      Call("POST", "/" + "swiss/new/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("teamId", teamId)))
    }
  
    // @LINE:437
    def byTeam(id:String): Call = {
      
      Call("GET", "/" + "api/team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/swiss")
    }
  
    // @LINE:371
    def join(id:String): Call = {
      
      Call("POST", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/join")
    }
  
    // @LINE:365
    def home: Call = {
      
      Call("GET", "/" + "swiss")
    }
  
    // @LINE:374
    def update(id:String): Call = {
      
      Call("POST", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:377
    def pageOf(id:String, user:String): Call = {
      
      Call("GET", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/page-of/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("user", user)))
    }
  
    // @LINE:378
    def player(id:String, user:String): Call = {
      
      Call("GET", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/player/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("user", user)))
    }
  
    // @LINE:372
    def withdraw(id:String): Call = {
      
      Call("POST", "/" + "swiss/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/withdraw")
    }
  
    // @LINE:366
    def form(teamId:String): Call = {
      
      Call("GET", "/" + "swiss/new/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("teamId", teamId)))
    }
  
  }

  // @LINE:44
  final class ReverseRelation {

  
    // @LINE:51
    def following(username:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/following" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:53
    def blocks(page:Int = 1): Call = {
      
      Call("GET", "/" + "rel/blocks" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:50
    def unblock(userId:String): Call = {
      
      Call("POST", "/" + "rel/unblock/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("userId", userId)))
    }
  
    // @LINE:49
    def block(userId:String): Call = {
      
      Call("POST", "/" + "rel/block/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("userId", userId)))
    }
  
    // @LINE:48
    def apiUnfollow(userId:String): Call = {
      
      Call("POST", "/" + "api/rel/unfollow/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("userId", userId)))
    }
  
    // @LINE:45
    def unfollow(userId:String): Call = {
      
      Call("POST", "/" + "rel/unfollow/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("userId", userId)))
    }
  
    // @LINE:52
    def followers(username:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/followers" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:47
    def apiFollow(userId:String): Call = {
      
      Call("POST", "/" + "api/rel/follow/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("userId", userId)))
    }
  
    // @LINE:44
    def follow(userId:String): Call = {
      
      Call("POST", "/" + "rel/follow/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("userId", userId)))
    }
  
    // @LINE:46
    def apiFollowing: Call = {
      
      Call("GET", "/" + "api/rel/following")
    }
  
  }

  // @LINE:102
  final class ReverseDasher {

  
    // @LINE:102
    def get: Call = {
      
      Call("GET", "/" + "dasher")
    }
  
  }

  // @LINE:240
  final class ReverseRelayRound {

  
    // @LINE:246
    def reset(roundId:String): Call = {
      
      Call("POST", "/" + "broadcast/round/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId) + "/reset")
    }
  
    // @LINE:244
    def edit(roundId:String): Call = {
      
      Call("GET", "/" + "broadcast/round/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId) + "/edit")
    }
  
    // @LINE:243
    def chapter(ts:String, rs:String, roundId:String, chapterId:String): Call = {
      
      Call("GET", "/" + "broadcast/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("ts", ts)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("rs", rs)) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("chapterId", chapterId))
    }
  
    // @LINE:248
    def pgn(ts:String, rs:String, roundId:String): Call = {
      
      Call("GET", "/" + "broadcast/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("ts", ts)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("rs", rs)) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId) + ".pgn")
    }
  
    // @LINE:242
    def show(ts:String, rs:String, roundId:String): Call = {
      
      Call("GET", "/" + "broadcast/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("ts", ts)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("rs", rs)) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId))
    }
  
    // @LINE:249
    def apiPgn(roundId:String): Call = {
      
      Call("GET", "/" + "api/broadcast/round/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId) + ".pgn")
    }
  
    // @LINE:241
    def create(tourId:String): Call = {
      
      Call("POST", "/" + "broadcast/" + implicitly[play.api.mvc.PathBindable[String]].unbind("tourId", tourId) + "/new")
    }
  
    // @LINE:245
    def update(roundId:String): Call = {
      
      Call("POST", "/" + "broadcast/round/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId) + "/edit")
    }
  
    // @LINE:247
    def push(roundId:String): Call = {
      
      Call("POST", "/" + "broadcast/round/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId) + "/push")
    }
  
    // @LINE:240
    def form(tourId:String): Call = {
      
      Call("GET", "/" + "broadcast/" + implicitly[play.api.mvc.PathBindable[String]].unbind("tourId", tourId) + "/new")
    }
  
    // @LINE:250
    def stream(roundId:String): Call = {
      
      Call("GET", "/" + "api/stream/broadcast/round/" + implicitly[play.api.mvc.PathBindable[String]].unbind("roundId", roundId) + ".pgn")
    }
  
  }

  // @LINE:300
  final class ReverseRound {

  
    // @LINE:326
    def help: Call = {
      
      Call("GET", "/" + "round/help")
    }
  
    // @LINE:314
    def resign(fullId:String): Call = {
      
      Call("POST", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("fullId", fullId) + "/resign")
    }
  
    // @LINE:303
    def sides(gameId:String, color:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color) + "/sides")
    }
  
    // @LINE:309
    def miniFullId(fullId:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("fullId", fullId) + "/mini")
    }
  
    // @LINE:306
    def writeNote(gameId:String): Call = {
      
      Call("POST", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/note")
    }
  
    // @LINE:324
    def next(gameId:String): Call = {
      
      Call("GET", "/" + "round-next/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId))
    }
  
    // @LINE:304
    def continue(gameId:String, mode:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/continue/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("mode", mode)))
    }
  
    // @LINE:305
    def readNote(gameId:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/note")
    }
  
    // @LINE:325
    def whatsNext(fullId:String): Call = {
      
      Call("GET", "/" + "whats-next/" + implicitly[play.api.mvc.PathBindable[String]].unbind("fullId", fullId))
    }
  
    // @LINE:695
    def apiAddTime(id:String, seconds:Int): Call = {
      
      Call("POST", "/" + "api/round/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/add-time/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("seconds", seconds)))
    }
  
    // @LINE:300
    def watcher(gameId:String, color:String): Call = {
    
      (gameId: @unchecked, color: @unchecked) match {
      
        // @LINE:300
        case (gameId, color) if color == "white" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("color", "white"))); _rrc
          Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId))
      
        // @LINE:301
        case (gameId, color)  =>
          
          Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color))
      
      }
    
    }
  
    // @LINE:302
    def player(fullId:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("fullId", fullId))
    }
  
    // @LINE:307
    def mini(gameId:String, color:String): Call = {
    
      (gameId: @unchecked, color: @unchecked) match {
      
        // @LINE:307
        case (gameId, color) if color == "white" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("color", "white"))); _rrc
          Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/mini")
      
        // @LINE:308
        case (gameId, color)  =>
          
          Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color) + "/mini")
      
      }
    
    }
  
  }

  // @LINE:813
  final class ReversePush {

  
    // @LINE:813
    def mobileRegister(platform:String, deviceId:String): Call = {
      
      Call("POST", "/" + "mobile/register/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("platform", platform)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("deviceId", deviceId)))
    }
  
    // @LINE:814
    def mobileUnregister: Call = {
      
      Call("POST", "/" + "mobile/unregister")
    }
  
    // @LINE:815
    def webSubscribe: Call = {
      
      Call("POST", "/" + "push/subscribe")
    }
  
  }

  // @LINE:453
  final class ReverseFishnet {

  
    // @LINE:455
    def abort(workId:String): Call = {
      
      Call("POST", "/" + "fishnet/abort/" + implicitly[play.api.mvc.PathBindable[String]].unbind("workId", workId))
    }
  
    // @LINE:453
    def acquire(slow:Boolean = false): Call = {
      
      Call("POST", "/" + "fishnet/acquire" + play.core.routing.queryString(List(if(slow == false) None else Some(implicitly[play.api.mvc.QueryStringBindable[Boolean]].unbind("slow", slow)))))
    }
  
    // @LINE:456
    def keyExists(key:String): Call = {
      
      Call("GET", "/" + "fishnet/key/" + implicitly[play.api.mvc.PathBindable[String]].unbind("key", key))
    }
  
    // @LINE:454
    def analysis(workId:String, slow:Boolean = false, stop:Boolean = false): Call = {
      
      Call("POST", "/" + "fishnet/analysis/" + implicitly[play.api.mvc.PathBindable[String]].unbind("workId", workId) + play.core.routing.queryString(List(if(slow == false) None else Some(implicitly[play.api.mvc.QueryStringBindable[Boolean]].unbind("slow", slow)), if(stop == false) None else Some(implicitly[play.api.mvc.QueryStringBindable[Boolean]].unbind("stop", stop)))))
    }
  
    // @LINE:457
    def status: Call = {
      
      Call("GET", "/" + "fishnet/status")
    }
  
  }

  // @LINE:595
  final class ReverseMsg {

  
    // @LINE:601
    def convoDelete(username:String): Call = {
    
      (username: @unchecked) match {
      
        // @LINE:601
        case (username)  =>
          
          Call("DELETE", "/" + "inbox/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
      
      }
    
    }
  
    // @LINE:603
    def apiPost(username:String): Call = {
      
      Call("POST", "/" + "inbox/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:598
    def search(q:String): Call = {
      
      Call("GET", "/" + "inbox/search" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("q", q)))))
    }
  
    // @LINE:599
    def unreadCount: Call = {
      
      Call("GET", "/" + "inbox/unread-count")
    }
  
    // @LINE:595
    def compatCreate: Call = {
      
      Call("POST", "/" + "inbox/new")
    }
  
    // @LINE:597
    def home: Call = {
      
      Call("GET", "/" + "inbox")
    }
  
    // @LINE:600
    def convo(username:String, before:Option[Long] = None): Call = {
      
      Call("GET", "/" + "inbox/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + play.core.routing.queryString(List(if(before == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[Long]]].unbind("before", before)))))
    }
  
  }

  // @LINE:4
  final class ReverseLobby {

  
    // @LINE:4
    def home: Call = {
      
      Call("GET", "/")
    }
  
    // @LINE:5
    def seeks: Call = {
      
      Call("GET", "/" + "lobby/seeks")
    }
  
    // @LINE:9
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang))
    }
  
  }

  // @LINE:400
  final class ReverseTeam {

  
    // @LINE:419
    def kick(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/kick")
    }
  
    // @LINE:425
    def disable(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/disable")
    }
  
    // @LINE:421
    def leadersForm(id:String): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/leaders")
    }
  
    // @LINE:407
    def search(text:String = "", page:Int = 1): Call = {
      
      Call("GET", "/" + "team/search" + play.core.routing.queryString(List(if(text == "") None else Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("text", text)), if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:431
    def apiAll(page:Int = 1): Call = {
      
      Call("GET", "/" + "api/team/all" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:411
    def quit(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/quit")
    }
  
    // @LINE:426
    def tournaments(id:String): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/tournaments")
    }
  
    // @LINE:420
    def kickUser(id:String, user:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/kick/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("user", user)))
    }
  
    // @LINE:416
    def edit(id:String): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/edit")
    }
  
    // @LINE:422
    def leaders(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/leaders")
    }
  
    // @LINE:402
    def create: Call = {
      
      Call("POST", "/" + "team/new")
    }
  
    // @LINE:414
    def requestProcess(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/request/process")
    }
  
    // @LINE:403
    def mine: Call = {
      
      Call("GET", "/" + "team/me")
    }
  
    // @LINE:404
    def leader: Call = {
      
      Call("GET", "/" + "team/leader")
    }
  
    // @LINE:435
    def users(id:String): Call = {
      
      Call("GET", "/" + "api/team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/users")
    }
  
    // @LINE:413
    def requestCreate(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/request/new")
    }
  
    // @LINE:400
    def home(page:Int = 1): Call = {
      
      Call("GET", "/" + "team" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:424
    def close(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/close")
    }
  
    // @LINE:433
    def apiTeamsOf(username:String): Call = {
      
      Call("GET", "/" + "api/team/of/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:409
    def show(id:String, page:Int = 1, mod:Boolean = false): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)), if(mod == false) None else Some(implicitly[play.api.mvc.QueryStringBindable[Boolean]].unbind("mod", mod)))))
    }
  
    // @LINE:418
    def kickForm(id:String): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/kick")
    }
  
    // @LINE:434
    def apiShow(id:String): Call = {
      
      Call("GET", "/" + "api/team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:438
    def apiRequests(id:String): Call = {
      
      Call("GET", "/" + "api/team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/requests")
    }
  
    // @LINE:401
    def form: Call = {
      
      Call("GET", "/" + "team/new")
    }
  
    // @LINE:412
    def requestForm(id:String): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/request/new")
    }
  
    // @LINE:423
    def members(id:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/members" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:428
    def pmAllSubmit(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/pm-all")
    }
  
    // @LINE:410
    def join(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/join")
    }
  
    // @LINE:439
    def apiRequestProcess(id:String, userId:String, decision:String): Call = {
      
      Call("POST", "/" + "api/team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/request/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("userId", userId)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("decision", decision)))
    }
  
    // @LINE:432
    def apiSearch(text:String = "", page:Int = 1): Call = {
      
      Call("GET", "/" + "api/team/search" + play.core.routing.queryString(List(if(text == "") None else Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("text", text)), if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:406
    def requests: Call = {
      
      Call("GET", "/" + "team/requests")
    }
  
    // @LINE:405
    def all(page:Int = 1): Call = {
      
      Call("GET", "/" + "team/all" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:417
    def update(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/edit")
    }
  
    // @LINE:408
    def autocomplete: Call = {
      
      Call("GET", "/" + "team/autocomplete")
    }
  
    // @LINE:415
    def declinedRequests(id:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/declined-requests" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:429
    def subscribe(id:String): Call = {
      
      Call("POST", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/subscribe")
    }
  
    // @LINE:427
    def pmAll(id:String): Call = {
      
      Call("GET", "/" + "team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/pm-all")
    }
  
  }

  // @LINE:231
  final class ReverseRelayTour {

  
    // @LINE:235
    def help: Call = {
      
      Call("GET", "/" + "broadcast/help")
    }
  
    // @LINE:231
    def index(page:Int = 1): Call = {
      
      Call("GET", "/" + "broadcast" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:238
    def edit(tourId:String): Call = {
      
      Call("GET", "/" + "broadcast/" + implicitly[play.api.mvc.PathBindable[String]].unbind("tourId", tourId) + "/edit")
    }
  
    // @LINE:233
    def create: Call = {
      
      Call("POST", "/" + "broadcast/new")
    }
  
    // @LINE:236
    def redirectOrApiTour(rs:String, anyId:String): Call = {
      
      Call("GET", "/" + "broadcast/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("rs", rs)) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("anyId", anyId))
    }
  
    // @LINE:232
    def form: Call = {
      
      Call("GET", "/" + "broadcast/new")
    }
  
    // @LINE:237
    def pgn(tourId:String): Call = {
      
      Call("GET", "/" + "api/broadcast/" + implicitly[play.api.mvc.PathBindable[String]].unbind("tourId", tourId) + ".pgn")
    }
  
    // @LINE:697
    def apiIndex: Call = {
      
      Call("GET", "/" + "api/broadcast")
    }
  
    // @LINE:239
    def update(tourId:String): Call = {
      
      Call("POST", "/" + "broadcast/" + implicitly[play.api.mvc.PathBindable[String]].unbind("tourId", tourId) + "/edit")
    }
  
    // @LINE:234
    def calendar: Call = {
      
      Call("GET", "/" + "broadcast/calendar")
    }
  
  }

  // @LINE:718
  final class ReversePlayApi {

  
    // @LINE:719
    def botMove(id:String, uci:String, offeringDraw:Option[Boolean] = None): Call = {
      
      Call("POST", "/" + "api/bot/game/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/move/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("uci", uci)) + play.core.routing.queryString(List(if(offeringDraw == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[Boolean]]].unbind("offeringDraw", offeringDraw)))))
    }
  
    // @LINE:723
    def botOnline: Call = {
      
      Call("GET", "/" + "player/bots")
    }
  
    // @LINE:718
    def botGameStream(id:String): Call = {
      
      Call("GET", "/" + "api/bot/game/stream/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:720
    def botOnlineApi: Call = {
      
      Call("GET", "/" + "api/bot/online")
    }
  
    // @LINE:721
    def botCommand(cmd:String): Call = {
      
      Call("POST", "/" + "api/bot/" + implicitly[play.api.mvc.PathBindable[String]].unbind("cmd", cmd))
    }
  
    // @LINE:727
    def boardMove(id:String, uci:String, offeringDraw:Option[Boolean] = None): Call = {
      
      Call("POST", "/" + "api/board/game/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/move/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("uci", uci)) + play.core.routing.queryString(List(if(offeringDraw == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[Boolean]]].unbind("offeringDraw", offeringDraw)))))
    }
  
    // @LINE:726
    def boardGameStream(id:String): Call = {
      
      Call("GET", "/" + "api/board/game/stream/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:729
    def boardCommandPost(cmd:String): Call = {
      
      Call("POST", "/" + "api/board/" + implicitly[play.api.mvc.PathBindable[String]].unbind("cmd", cmd))
    }
  
    // @LINE:730
    def boardCommandGet(cmd:String): Call = {
      
      Call("GET", "/" + "api/board/" + implicitly[play.api.mvc.PathBindable[String]].unbind("cmd", cmd))
    }
  
    // @LINE:722
    def botCommandGet(cmd:String): Call = {
      
      Call("GET", "/" + "api/bot/" + implicitly[play.api.mvc.PathBindable[String]].unbind("cmd", cmd))
    }
  
  }

  // @LINE:848
  final class ReverseExternalAssets {

  
    // @LINE:848
    def at(file:String): Call = {
      implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("path", "public"))); _rrc
      Call("GET", "/" + "assets/" + implicitly[play.api.mvc.PathBindable[String]].unbind("file", file))
    }
  
  }

  // @LINE:818
  final class ReversePage {

  
    // @LINE:829
    def variant(key:String): Call = {
      
      Call("GET", "/" + "variant/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("key", key)))
    }
  
    // @LINE:832
    def help: Call = {
      
      Call("GET", "/" + "help/contribute")
    }
  
    // @LINE:833
    def master: Call = {
      
      Call("GET", "/" + "help/master")
    }
  
    // @LINE:819
    def menuBookmark(bookmark:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("bookmark", bookmark))
    }
  
    // @LINE:824
    def loneBookmark(bookmark:String): Call = {
    
      (bookmark: @unchecked) match {
      
        // @LINE:824
        case (bookmark) if bookmark == "how-to-cheat" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("bookmark", "how-to-cheat"))); _rrc
          Call("GET", "/" + "how-to-cheat")
      
        // @LINE:825
        case (bookmark)  =>
          
          Call("GET", "/" + "page/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("bookmark", bookmark)))
      
      }
    
    }
  
    // @LINE:828
    def variantHome: Call = {
      
      Call("GET", "/" + "variant")
    }
  
    // @LINE:818
    def tos: Call = {
      
      Call("GET", "/" + "terms-of-service")
    }
  
    // @LINE:822
    def source: Call = {
      
      Call("GET", "/" + "source")
    }
  
  }

  // @LINE:179
  final class ReverseRacer {

  
    // @LINE:182
    def show(id:String): Call = {
      
      Call("GET", "/" + "racer/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:180
    def create: Call = {
      
      Call("POST", "/" + "racer")
    }
  
    // @LINE:183
    def rematch(id:String): Call = {
      
      Call("GET", "/" + "racer/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/rematch")
    }
  
    // @LINE:184
    def lobby: Call = {
      
      Call("POST", "/" + "racer/lobby")
    }
  
    // @LINE:185
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/racer")
    }
  
    // @LINE:179
    def home: Call = {
      
      Call("GET", "/" + "racer")
    }
  
    // @LINE:181
    def apiCreate: Call = {
      
      Call("POST", "/" + "api/racer")
    }
  
  }

  // @LINE:66
  final class ReverseUblog {

  
    // @LINE:67
    def post(username:String, slug:String, id:String): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/blog/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("slug", slug)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:113
    def friends(page:Int = 1): Call = {
      
      Call("GET", "/" + "blog/friends" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:77
    def like(id:String, v:Boolean): Call = {
      
      Call("POST", "/" + "ublog/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/like" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Boolean]].unbind("v", v)))))
    }
  
    // @LINE:115
    def communityAll(page:Int = 1): Call = {
      
      Call("GET", "/" + "blog/community" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:74
    def edit(id:String): Call = {
      
      Call("GET", "/" + "ublog/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:71
    def create: Call = {
      
      Call("POST", "/" + "ublog/new")
    }
  
    // @LINE:114
    def liked(page:Int = 1): Call = {
      
      Call("GET", "/" + "blog/liked" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:70
    def userAtom(username:String): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/blog.atom")
    }
  
    // @LINE:119
    def communityLangBC(lang:String): Call = {
      
      Call("GET", "/" + "blog/community/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang))
    }
  
    // @LINE:117
    def communityAtom(lang:String): Call = {
    
      (lang: @unchecked) match {
      
        // @LINE:117
        case (lang) if lang == "all" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("lang", "all"))); _rrc
          Call("GET", "/" + "blog/community.atom")
      
        // @LINE:118
        case (lang)  =>
          
          Call("GET", "/" + "blog/community/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + ".atom")
      
      }
    
    }
  
    // @LINE:116
    def communityLang(lang:String, page:Int = 1): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/blog/community" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:68
    def drafts(username:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/blog/drafts" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:73
    def redirect(id:String): Call = {
      
      Call("GET", "/" + "ublog/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/redirect")
    }
  
    // @LINE:76
    def delete(id:String): Call = {
      
      Call("POST", "/" + "ublog/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/del")
    }
  
    // @LINE:75
    def update(id:String): Call = {
      
      Call("POST", "/" + "ublog/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:72
    def discuss(id:String): Call = {
      
      Call("GET", "/" + "ublog/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/discuss")
    }
  
    // @LINE:110
    def topic(topic:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "blog/topic/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("topic", topic)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:109
    def topics: Call = {
      
      Call("GET", "/" + "blog/topic")
    }
  
    // @LINE:69
    def form(username:String): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/blog/new")
    }
  
    // @LINE:66
    def index(username:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/blog" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:79
    def image(id:String): Call = {
      
      Call("POST", "/" + "upload/image/ublog/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:78
    def setTier(blogId:String): Call = {
      
      Call("POST", "/" + "ublog/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("blogId", blogId)) + "/tier")
    }
  
  }

  // @LINE:22
  final class ReverseGame {

  
    // @LINE:27
    def bookmark(gameId:String): Call = {
      
      Call("POST", "/" + "bookmark/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId))
    }
  
    // @LINE:704
    def apiExportByUser(username:String): Call = {
      
      Call("GET", "/" + "api/games/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:24
    def exportByUser(username:String): Call = {
      
      Call("GET", "/" + "games/export/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:444
    def exportOne(gameId:String): Call = {
    
      (gameId: @unchecked) match {
      
        // @LINE:444
        case (gameId)  =>
          
          Call("GET", "/" + "game/export/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId))
      
      }
    
    }
  
    // @LINE:322
    def delete(gameId:String): Call = {
      
      Call("POST", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/delete")
    }
  
    // @LINE:22
    def exportByIds: Call = {
    
      () match {
      
        // @LINE:22
        case ()  =>
          
          Call("POST", "/" + "games/export/_ids")
      
      }
    
    }
  
    // @LINE:705
    def apiExportByUserImportedGames(username:String): Call = {
      
      Call("GET", "/" + "api/games/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/imports")
    }
  
  }

  // @LINE:329
  final class ReverseTournament {

  
    // @LINE:352
    def shields: Call = {
      
      Call("GET", "/" + "tournament/shields")
    }
  
    // @LINE:335
    def teamBattleUpdate(id:String): Call = {
      
      Call("POST", "/" + "tournament/team-battle/edit/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:337
    def history(freq:String, page:Int = 1): Call = {
    
      (freq: @unchecked, page: @unchecked) match {
      
        // @LINE:337
        case (freq, page) if freq == "unique" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("freq", "unique"))); _rrc
          Call("GET", "/" + "tournament/history" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
      
        // @LINE:338
        case (freq, page)  =>
          
          Call("GET", "/" + "tournament/history/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("freq", freq)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
      
      }
    
    }
  
    // @LINE:339
    def show(id:String): Call = {
      
      Call("GET", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:660
    def apiUpdate(id:String): Call = {
      
      Call("POST", "/" + "api/tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:351
    def leaderboard: Call = {
      
      Call("GET", "/" + "tournament/leaderboard")
    }
  
    // @LINE:661
    def apiJoin(id:String): Call = {
      
      Call("POST", "/" + "api/tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/join")
    }
  
    // @LINE:347
    def edit(id:String): Call = {
      
      Call("GET", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:340
    def standing(id:String, page:Int): Call = {
      
      Call("GET", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/standing/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("page", page)))
    }
  
    // @LINE:332
    def create: Call = {
      
      Call("POST", "/" + "tournament/new")
    }
  
    // @LINE:346
    def terminate(id:String): Call = {
      
      Call("POST", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/terminate")
    }
  
    // @LINE:330
    def featured: Call = {
      
      Call("GET", "/" + "tournament/featured")
    }
  
    // @LINE:353
    def categShields(categ:String): Call = {
      
      Call("GET", "/" + "tournament/shields/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categ", categ)))
    }
  
    // @LINE:334
    def teamBattleEdit(id:String): Call = {
      
      Call("GET", "/" + "tournament/team-battle/edit/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:343
    def pause(id:String): Call = {
      
      Call("POST", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/withdraw")
    }
  
    // @LINE:331
    def form: Call = {
      
      Call("GET", "/" + "tournament/new")
    }
  
    // @LINE:354
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/tournament")
    }
  
    // @LINE:663
    def apiTerminate(id:String): Call = {
      
      Call("POST", "/" + "api/tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/terminate")
    }
  
    // @LINE:664
    def apiTeamBattleUpdate(id:String): Call = {
      
      Call("POST", "/" + "api/tournament/team-battle/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:436
    def byTeam(id:String): Call = {
      
      Call("GET", "/" + "api/team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/arena")
    }
  
    // @LINE:350
    def help(system:Option[String] = None): Call = {
      
      Call("GET", "/" + "tournament/help" + play.core.routing.queryString(List(if(system == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("system", system)))))
    }
  
    // @LINE:342
    def join(id:String): Call = {
      
      Call("POST", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/join")
    }
  
    // @LINE:662
    def apiWithdraw(id:String): Call = {
      
      Call("POST", "/" + "api/tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/withdraw")
    }
  
    // @LINE:345
    def teamInfo(id:String, team:String): Call = {
      
      Call("GET", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/team/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("team", team)))
    }
  
    // @LINE:329
    def home: Call = {
      
      Call("GET", "/" + "tournament")
    }
  
    // @LINE:348
    def update(id:String): Call = {
      
      Call("POST", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:341
    def pageOf(id:String, userId:String): Call = {
      
      Call("GET", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/page-of/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("userId", userId)))
    }
  
    // @LINE:659
    def apiCreate: Call = {
      
      Call("POST", "/" + "api/tournament")
    }
  
    // @LINE:344
    def player(id:String, user:String): Call = {
      
      Call("GET", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/player/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("user", user)))
    }
  
    // @LINE:333
    def teamBattleForm(teamId:String): Call = {
      
      Call("GET", "/" + "tournament/team-battle/new/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("teamId", teamId)))
    }
  
    // @LINE:349
    def battleTeams(id:String): Call = {
      
      Call("GET", "/" + "tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/teams")
    }
  
    // @LINE:336
    def calendar: Call = {
      
      Call("GET", "/" + "tournament/calendar")
    }
  
  }

  // @LINE:460
  final class ReversePref {

  
    // @LINE:460
    def set(name:String): Call = {
      
      Call("POST", "/" + "pref/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)))
    }
  
    // @LINE:461
    def form(categ:String): Call = {
      
      Call("GET", "/" + "account/preferences/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categ", categ)))
    }
  
    // @LINE:462
    def formApply: Call = {
      
      Call("POST", "/" + "account/preferences")
    }
  
    // @LINE:686
    def apiGet: Call = {
      
      Call("GET", "/" + "api/account/preferences")
    }
  
  }

  // @LINE:582
  final class ReverseForumTopic {

  
    // @LINE:586
    def close(categSlug:String, slug:String): Call = {
      
      Call("POST", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categSlug", categSlug)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("slug", slug)) + "/close")
    }
  
    // @LINE:584
    def participants(topicId:String): Call = {
      
      Call("GET", "/" + "forum/participants/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("topicId", topicId)))
    }
  
    // @LINE:587
    def sticky(categSlug:String, slug:String): Call = {
      
      Call("POST", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categSlug", categSlug)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("slug", slug)) + "/sticky")
    }
  
    // @LINE:583
    def create(categSlug:String): Call = {
      
      Call("POST", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categSlug", categSlug)) + "/new")
    }
  
    // @LINE:585
    def show(categSlug:String, slug:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categSlug", categSlug)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("slug", slug)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:582
    def form(categSlug:String): Call = {
      
      Call("GET", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("categSlug", categSlug)) + "/form")
    }
  
  }

  // @LINE:521
  final class ReverseMod {

  
    // @LINE:526
    def warn(username:String, subject:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/warn" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("subject", subject)))))
    }
  
    // @LINE:524
    def troll(username:String, v:Boolean): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/troll/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)))
    }
  
    // @LINE:565
    def singleIpBan(v:Boolean, ip:String): Call = {
      
      Call("POST", "/" + "mod/ip/ban/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("ip", ip)))
    }
  
    // @LINE:557
    def publicChat: Call = {
      
      Call("GET", "/" + "mod/public-chat")
    }
  
    // @LINE:537
    def impersonate(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/impersonate")
    }
  
    // @LINE:542
    def refreshUserAssess(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/refreshUserAssess")
    }
  
    // @LINE:548
    def gamifyPeriod(period:String): Call = {
      
      Call("GET", "/" + "mod/leaderboard/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("period", period)))
    }
  
    // @LINE:533
    def communicationPublic(username:String): Call = {
      
      Call("GET", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/communication")
    }
  
    // @LINE:567
    def presetsUpdate(group:String): Call = {
      
      Call("POST", "/" + "mod/presets/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("group", group)))
    }
  
    // @LINE:568
    def eventStream: Call = {
      
      Call("GET", "/" + "api/stream/mod")
    }
  
    // @LINE:544
    def inquiryToZulip: Call = {
      
      Call("POST", "/" + "mod/inquiry-to-zulip")
    }
  
    // @LINE:652
    def apiUserLog(name:String): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/mod-log")
    }
  
    // @LINE:562
    def print(fh:String): Call = {
      
      Call("GET", "/" + "mod/print/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("fh", fh)))
    }
  
    // @LINE:555
    def savePermissions(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/permissions")
    }
  
    // @LINE:522
    def engine(username:String, v:Boolean): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/engine/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)))
    }
  
    // @LINE:531
    def setTitle(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/title")
    }
  
    // @LINE:532
    def spontaneousInquiry(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/inquiry")
    }
  
    // @LINE:556
    def gdprErase(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/gdpr-erase")
    }
  
    // @LINE:554
    def permissions(username:String): Call = {
      
      Call("GET", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/permissions")
    }
  
    // @LINE:523
    def booster(username:String, v:Boolean): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/booster/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)))
    }
  
    // @LINE:547
    def gamify: Call = {
      
      Call("GET", "/" + "mod/leaderboard")
    }
  
    // @LINE:530
    def reopenAccount(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/reopen")
    }
  
    // @LINE:549
    def activity: Call = {
      
      Call("GET", "/" + "mod/activity")
    }
  
    // @LINE:521
    def alt(username:String, v:Boolean): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/alt/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)))
    }
  
    // @LINE:536
    def reportban(username:String, v:Boolean): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/reportban/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)))
    }
  
    // @LINE:551
    def queues(period:String): Call = {
      
      Call("GET", "/" + "mod/queues/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("period", period)))
    }
  
    // @LINE:553
    def chatUser(username:String): Call = {
      
      Call("GET", "/" + "mod/chat-user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:550
    def activityOf(who:String, period:String): Call = {
      
      Call("GET", "/" + "mod/activity/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("who", who)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("period", period)))
    }
  
    // @LINE:525
    def deletePmsAndChats(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/delete-pms-and-chats")
    }
  
    // @LINE:558
    def publicChatTimeout: Call = {
      
      Call("POST", "/" + "mod/public-chat/timeout")
    }
  
    // @LINE:535
    def rankban(username:String, v:Boolean): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/rankban/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)))
    }
  
    // @LINE:528
    def disableTwoFactor(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/disable-2fa")
    }
  
    // @LINE:560
    def chatPanic: Call = {
      
      Call("GET", "/" + "mod/chat-panic")
    }
  
    // @LINE:545
    def createNameCloseVote(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/create-name-close-vote")
    }
  
    // @LINE:529
    def closeAccount(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/close")
    }
  
    // @LINE:561
    def chatPanicPost: Call = {
      
      Call("POST", "/" + "mod/chat-panic")
    }
  
    // @LINE:543
    def setEmail(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/email")
    }
  
    // @LINE:541
    def log: Call = {
      
      Call("GET", "/" + "mod/log")
    }
  
    // @LINE:546
    def askUsertableCheck(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/ask-usertable-check")
    }
  
    // @LINE:552
    def search: Call = {
      
      Call("GET", "/" + "mod/search")
    }
  
    // @LINE:559
    def emailConfirm: Call = {
      
      Call("GET", "/" + "mod/email-confirm")
    }
  
    // @LINE:534
    def communicationPrivate(username:String): Call = {
      
      Call("GET", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/communication/private")
    }
  
    // @LINE:566
    def presets(group:String): Call = {
      
      Call("GET", "/" + "mod/presets/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("group", group)))
    }
  
    // @LINE:527
    def kid(username:String): Call = {
      
      Call("POST", "/" + "mod/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/kid")
    }
  
    // @LINE:540
    def table: Call = {
      
      Call("GET", "/" + "mod/table")
    }
  
    // @LINE:563
    def printBan(v:Boolean, fh:String): Call = {
      
      Call("POST", "/" + "mod/print/ban/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Boolean]].unbind("v", v)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("fh", fh)))
    }
  
    // @LINE:564
    def singleIp(ip:String): Call = {
      
      Call("GET", "/" + "mod/ip/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("ip", ip)))
    }
  
  }

  // @LINE:136
  final class ReversePuzzle {

  
    // @LINE:143
    def ofPlayer(name:Option[String] = None, page:Int = 1): Call = {
      
      Call("GET", "/" + "training/of-player" + play.core.routing.queryString(List(if(name == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("name", name)), if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:139
    def help: Call = {
      
      Call("GET", "/" + "training/help")
    }
  
    // @LINE:152
    def mobileBcLoad(numericalId:Long): Call = {
      
      Call("GET", "/" + "training/" + implicitly[play.api.mvc.PathBindable[Long]].unbind("numericalId", numericalId) + "/load")
    }
  
    // @LINE:157
    def mobileBcRound(numericalId:Long): Call = {
      
      Call("POST", "/" + "training/" + implicitly[play.api.mvc.PathBindable[Long]].unbind("numericalId", numericalId) + "/round2")
    }
  
    // @LINE:154
    def show(angleOrId:String): Call = {
      
      Call("GET", "/" + "training/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("angleOrId", angleOrId)))
    }
  
    // @LINE:642
    def apiDashboard(days:Int): Call = {
      
      Call("GET", "/" + "api/puzzle/dashboard/" + implicitly[play.api.mvc.PathBindable[Int]].unbind("days", days))
    }
  
    // @LINE:147
    def history(page:Int = 1, u:Option[String]): Call = {
      
      Call("GET", "/" + "training/history" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)), Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("u", u)))))
    }
  
    // @LINE:151
    def mobileBcNew: Call = {
      
      Call("GET", "/" + "training/new")
    }
  
    // @LINE:155
    def angleAndColor(angle:String, color:String): Call = {
      
      Call("GET", "/" + "training/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("angle", angle)) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color))
    }
  
    // @LINE:640
    def apiDaily: Call = {
      
      Call("GET", "/" + "api/puzzle/daily")
    }
  
    // @LINE:146
    def replay(days:Int, theme:String): Call = {
      
      Call("GET", "/" + "training/replay/" + implicitly[play.api.mvc.PathBindable[Int]].unbind("days", days) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("theme", theme)))
    }
  
    // @LINE:639
    def activity: Call = {
    
      () match {
      
        // @LINE:639
        case ()  =>
          
          Call("GET", "/" + "api/user/puzzle-activity")
      
      }
    
    }
  
    // @LINE:138
    def frame: Call = {
      
      Call("GET", "/" + "training/frame")
    }
  
    // @LINE:150
    def mobileBcBatchSolve: Call = {
      
      Call("POST", "/" + "training/batch")
    }
  
    // @LINE:643
    def apiShow(id:String): Call = {
      
      Call("GET", "/" + "api/puzzle/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:149
    def mobileBcBatchSelect: Call = {
      
      Call("GET", "/" + "training/batch")
    }
  
    // @LINE:162
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/training")
    }
  
    // @LINE:148
    def mobileHistory(page:Int = 1): Call = {
      
      Call("GET", "/" + "training/mobile/history" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:161
    def setDifficulty(theme:String): Call = {
      
      Call("POST", "/" + "training/difficulty/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("theme", theme)))
    }
  
    // @LINE:159
    def voteTheme(id:String, theme:String): Call = {
      
      Call("POST", "/" + "training/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/vote/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("theme", theme)))
    }
  
    // @LINE:160
    def complete(theme:String, id:String): Call = {
      
      Call("POST", "/" + "training/complete/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("theme", theme)) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:136
    def home: Call = {
      
      Call("GET", "/" + "training")
    }
  
    // @LINE:156
    def showWithAngle(angle:String, id:String): Call = {
      
      Call("GET", "/" + "training/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("angle", angle)) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:137
    def daily: Call = {
      
      Call("GET", "/" + "training/daily")
    }
  
    // @LINE:141
    def themes: Call = {
      
      Call("GET", "/" + "training/themes")
    }
  
    // @LINE:142
    def openings(order:String = "popular"): Call = {
      
      Call("GET", "/" + "training/openings" + play.core.routing.queryString(List(if(order == "popular") None else Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("order", order)))))
    }
  
    // @LINE:164
    def showLang(lang:String, angleOrId:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/training/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("angleOrId", angleOrId)))
    }
  
    // @LINE:167
    def streak: Call = {
      
      Call("GET", "/" + "streak")
    }
  
    // @LINE:158
    def vote(id:String): Call = {
      
      Call("POST", "/" + "training/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/vote")
    }
  
    // @LINE:163
    def themesLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/training/themes")
    }
  
    // @LINE:168
    def streakLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/streak")
    }
  
    // @LINE:144
    def dashboard(days:Int, path:String, u:Option[String]): Call = {
    
      (days: @unchecked, path: @unchecked, u: @unchecked) match {
      
        // @LINE:144
        case (days, path, u) if path == "home" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("path", "home"))); _rrc
          Call("GET", "/" + "training/dashboard/" + implicitly[play.api.mvc.PathBindable[Int]].unbind("days", days) + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("u", u)))))
      
        // @LINE:145
        case (days, path, u)  =>
          
          Call("GET", "/" + "training/dashboard/" + implicitly[play.api.mvc.PathBindable[Int]].unbind("days", days) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("path", path)) + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("u", u)))))
      
      }
    
    }
  
    // @LINE:153
    def mobileBcVote(numericalId:Long): Call = {
      
      Call("POST", "/" + "training/" + implicitly[play.api.mvc.PathBindable[Long]].unbind("numericalId", numericalId) + "/vote")
    }
  
  }

  // @LINE:837
  final class ReverseDgtCtrl {

  
    // @LINE:837
    def index: Call = {
      
      Call("GET", "/" + "dgt")
    }
  
    // @LINE:838
    def play: Call = {
      
      Call("GET", "/" + "dgt/play")
    }
  
    // @LINE:839
    def config: Call = {
      
      Call("GET", "/" + "dgt/config")
    }
  
    // @LINE:840
    def generateToken: Call = {
      
      Call("POST", "/" + "dgt/config/token")
    }
  
  }

  // @LINE:316
  final class ReverseAnalyse {

  
    // @LINE:319
    def embedReplayGame(gameId:String, color:String): Call = {
    
      (gameId: @unchecked, color: @unchecked) match {
      
        // @LINE:319
        case (gameId, color) if color == "white" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("color", "white"))); _rrc
          Call("GET", "/" + "embed/game/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId))
      
        // @LINE:320
        case (gameId, color)  =>
          
          Call("GET", "/" + "embed/game/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color))
      
      }
    
    }
  
    // @LINE:708
    def externalEngineList: Call = {
      
      Call("GET", "/" + "api/external-engine")
    }
  
    // @LINE:710
    def externalEngineShow(id:String): Call = {
      
      Call("GET", "/" + "api/external-engine/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:442
    def requestAnalysis(gameId:String): Call = {
      
      Call("POST", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/request-analysis")
    }
  
    // @LINE:711
    def externalEngineUpdate(id:String): Call = {
      
      Call("PUT", "/" + "api/external-engine/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:709
    def externalEngineCreate: Call = {
      
      Call("POST", "/" + "api/external-engine")
    }
  
    // @LINE:712
    def externalEngineDelete(id:String): Call = {
      
      Call("DELETE", "/" + "api/external-engine/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:316
    def embed(gameId:String, color:String): Call = {
    
      (gameId: @unchecked, color: @unchecked) match {
      
        // @LINE:316
        case (gameId, color) if color == "white" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("color", "white"))); _rrc
          Call("GET", "/" + "embed/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId))
      
        // @LINE:317
        case (gameId, color)  =>
          
          Call("GET", "/" + "embed/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color))
      
      }
    
    }
  
  }

  // @LINE:82
  final class ReverseUser {

  
    // @LINE:89
    def download(username:String): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/download")
    }
  
    // @LINE:91
    def show(username:String): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:96
    def topNbApi(nb:Int, perfKey:String): Call = {
      
      Call("GET", "/" + "api/player/top/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("nb", nb)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perfKey", perfKey)))
    }
  
    // @LINE:648
    def apiWriteNote(name:String): Call = {
      
      Call("POST", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/note")
    }
  
    // @LINE:647
    def apiReadNote(name:String): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/note")
    }
  
    // @LINE:90
    def games(username:String, filterName:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("filterName", filterName)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:649
    def ratingHistory(name:String): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/rating-history")
    }
  
    // @LINE:86
    def tv(username:String): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/tv")
    }
  
    // @LINE:87
    def perfStat(username:String, perfKey:String): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/perf/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perfKey", perfKey)))
    }
  
    // @LINE:98
    def online: Call = {
      
      Call("GET", "/" + "player/online")
    }
  
    // @LINE:95
    def topNb(nb:Int, perfKey:String): Call = {
      
      Call("GET", "/" + "player/top/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("nb", nb)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perfKey", perfKey)))
    }
  
    // @LINE:92
    def myself: Call = {
      
      Call("GET", "/" + "player/myself")
    }
  
    // @LINE:82
    def mod(username:String): Call = {
      
      Call("GET", "/" + "api/stream/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/mod")
    }
  
    // @LINE:650
    def tvExport(name:String): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/current-game")
    }
  
    // @LINE:85
    def showMini(username:String): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/mini")
    }
  
    // @LINE:83
    def writeNote(username:String): Call = {
      
      Call("POST", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/note")
    }
  
    // @LINE:853
    def redirect(username:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("username", username))
    }
  
    // @LINE:88
    def gamesAll(username:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "@/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/all" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:93
    def opponents: Call = {
      
      Call("GET", "/" + "player/opponents")
    }
  
    // @LINE:94
    def list: Call = {
      
      Call("GET", "/" + "player")
    }
  
    // @LINE:634
    def ratingDistribution(perf:String, username:Option[String] = None): Call = {
      
      Call("GET", "/" + "stat/rating/distribution/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perf", perf)) + play.core.routing.queryString(List(if(username == None) None else Some(implicitly[play.api.mvc.QueryStringBindable[Option[String]]].unbind("username", username)))))
    }
  
    // @LINE:100
    def apiList: Call = {
      
      Call("GET", "/" + "api/player")
    }
  
    // @LINE:99
    def autocomplete: Call = {
      
      Call("GET", "/" + "player/autocomplete")
    }
  
    // @LINE:97
    def topWeek: Call = {
      
      Call("GET", "/" + "player/top/week")
    }
  
    // @LINE:84
    def deleteNote(id:String): Call = {
      
      Call("POST", "/" + "note/delete/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
  }

  // @LINE:571
  final class ReverseIrwin {

  
    // @LINE:571
    def dashboard: Call = {
      
      Call("GET", "/" + "irwin")
    }
  
    // @LINE:572
    def saveReport: Call = {
      
      Call("POST", "/" + "irwin/report")
    }
  
    // @LINE:573
    def eventStream: Call = {
      
      Call("GET", "/" + "api/stream/irwin")
    }
  
    // @LINE:576
    def kaladin: Call = {
      
      Call("GET", "/" + "kaladin")
    }
  
  }

  // @LINE:383
  final class ReverseSimul {

  
    // @LINE:387
    def show(id:String): Call = {
      
      Call("GET", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:394
    def abort(id:String): Call = {
      
      Call("POST", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/abort")
    }
  
    // @LINE:395
    def join(id:String, variant:String): Call = {
      
      Call("POST", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/join/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("variant", variant)))
    }
  
    // @LINE:388
    def edit(id:String): Call = {
      
      Call("GET", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:385
    def create: Call = {
      
      Call("POST", "/" + "simul/new")
    }
  
    // @LINE:393
    def start(id:String): Call = {
      
      Call("POST", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/start")
    }
  
    // @LINE:384
    def form: Call = {
      
      Call("GET", "/" + "simul/new")
    }
  
    // @LINE:397
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/simul")
    }
  
    // @LINE:392
    def reject(id:String, user:String): Call = {
      
      Call("POST", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/reject/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("user", user)))
    }
  
    // @LINE:386
    def homeReload: Call = {
      
      Call("GET", "/" + "simul/reload")
    }
  
    // @LINE:672
    def apiList: Call = {
      
      Call("GET", "/" + "api/simul")
    }
  
    // @LINE:383
    def home: Call = {
      
      Call("GET", "/" + "simul")
    }
  
    // @LINE:391
    def accept(id:String, user:String): Call = {
      
      Call("POST", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/accept/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("user", user)))
    }
  
    // @LINE:389
    def update(id:String): Call = {
      
      Call("POST", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:396
    def withdraw(id:String): Call = {
      
      Call("POST", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/withdraw")
    }
  
    // @LINE:390
    def hostPing(id:String): Call = {
      
      Call("POST", "/" + "simul/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/host-ping")
    }
  
  }

  // @LINE:579
  final class ReverseForumCateg {

  
    // @LINE:579
    def index: Call = {
      
      Call("GET", "/" + "forum")
    }
  
    // @LINE:581
    def show(slug:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "forum/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("slug", slug)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
  }

  // @LINE:33
  final class ReverseMain {

  
    // @LINE:798
    def lag: Call = {
      
      Call("GET", "/" + "lag")
    }
  
    // @LINE:795
    def webmasters: Call = {
      
      Call("GET", "/" + "developers")
    }
  
    // @LINE:845
    def jslog(id:String): Call = {
      
      Call("POST", "/" + "jslog/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:799
    def getFishnet: Call = {
      
      Call("GET", "/" + "get-fishnet")
    }
  
    // @LINE:794
    def captchaCheck(id:String): Call = {
      
      Call("GET", "/" + "captcha/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:823
    def legacyQaQuestion(id:Int, slug:String): Call = {
      
      Call("GET", "/" + "qa/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("id", id)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("slug", slug)))
    }
  
    // @LINE:796
    def mobile: Call = {
      
      Call("GET", "/" + "mobile")
    }
  
    // @LINE:801
    def verifyTitle: Call = {
      
      Call("GET", "/" + "verify-title")
    }
  
    // @LINE:797
    def mobileLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/mobile")
    }
  
    // @LINE:834
    def keyboardMoveHelp: Call = {
      
      Call("GET", "/" + "help/keyboard-move")
    }
  
    // @LINE:851
    def robots: Call = {
      
      Call("GET", "/" + "robots.txt")
    }
  
    // @LINE:821
    def faq: Call = {
      
      Call("GET", "/" + "faq")
    }
  
    // @LINE:800
    def costs: Call = {
      
      Call("GET", "/" + "costs")
    }
  
    // @LINE:33
    def movedPermanently(to:String): Call = {
    
      (to: @unchecked) match {
      
        // @LINE:33
        case (to) if to == "/api/tv/channels" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("to", "/api/tv/channels"))); _rrc
          Call("GET", "/" + "tv/channels")
      
        // @LINE:289
        case (to) if to == "/api/streamer/live" =>
          implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("to", "/api/streamer/live"))); _rrc
          Call("GET", "/" + "streamer/live")
      
      }
    
    }
  
    // @LINE:850
    def manifest: Call = {
      
      Call("GET", "/" + "manifest.json")
    }
  
    // @LINE:802
    def instantChess: Call = {
      
      Call("GET", "/" + "InstantChess.com")
    }
  
    // @LINE:820
    def contact: Call = {
      
      Call("GET", "/" + "contact")
    }
  
    // @LINE:803
    def dailyPuzzleSlackApp: Call = {
      
      Call("GET", "/" + "daily-puzzle-slack")
    }
  
    // @LINE:843
    def toggleBlindMode: Call = {
      
      Call("POST", "/" + "toggle-blind-mode")
    }
  
    // @LINE:847
    def devAsset(v:String, file:String): Call = {
      implicit lazy val _rrc = new play.core.routing.ReverseRouteContext(Map(("path", "public"))); _rrc
      Call("GET", "/" + "assets/_" + implicitly[play.api.mvc.PathBindable[String]].unbind("v", v) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("file", file))
    }
  
  }

  // @LINE:171
  final class ReverseStorm {

  
    // @LINE:172
    def record: Call = {
      
      Call("POST", "/" + "storm")
    }
  
    // @LINE:173
    def dashboard(page:Int = 1): Call = {
      
      Call("GET", "/" + "storm/dashboard" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:176
    def homeLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/storm")
    }
  
    // @LINE:175
    def apiDashboardOf(username:String, days:Int = 30): Call = {
      
      Call("GET", "/" + "api/storm/dashboard/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + play.core.routing.queryString(List(if(days == 30) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("days", days)))))
    }
  
    // @LINE:171
    def home: Call = {
      
      Call("GET", "/" + "storm")
    }
  
    // @LINE:174
    def dashboardOf(username:String, page:Int = 1): Call = {
      
      Call("GET", "/" + "storm/dashboard/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
  }

  // @LINE:8
  final class ReverseTv {

  
    // @LINE:36
    def games: Call = {
      
      Call("GET", "/" + "games")
    }
  
    // @LINE:34
    def onChannel(chanKey:String): Call = {
      
      Call("GET", "/" + "tv/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("chanKey", chanKey)))
    }
  
    // @LINE:41
    def apiGamesChannel(chanKey:String): Call = {
      
      Call("GET", "/" + "api/tv/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("chanKey", chanKey)))
    }
  
    // @LINE:32
    def feed: Call = {
    
      () match {
      
        // @LINE:32
        case ()  =>
          
          Call("GET", "/" + "tv/feed")
      
      }
    
    }
  
    // @LINE:31
    def frame: Call = {
      
      Call("GET", "/" + "tv/frame")
    }
  
    // @LINE:35
    def sides(gameId:String, color:String): Call = {
      
      Call("GET", "/" + "tv/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("color", color) + "/sides")
    }
  
    // @LINE:30
    def indexLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/tv")
    }
  
    // @LINE:37
    def gamesChannel(chanKey:String): Call = {
      
      Call("GET", "/" + "games/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("chanKey", chanKey)))
    }
  
    // @LINE:8
    def index: Call = {
      
      Call("GET", "/" + "tv")
    }
  
    // @LINE:39
    def channels: Call = {
      
      Call("GET", "/" + "api/tv/channels")
    }
  
    // @LINE:38
    def gameChannelReplacement(chanKey:String, gameId:String, exclude:List[String]): Call = {
      
      Call("GET", "/" + "games/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("chanKey", chanKey)) + "/replacement/" + implicitly[play.api.mvc.PathBindable[String]].unbind("gameId", gameId) + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[List[String]]].unbind("exclude", exclude)))))
    }
  
  }

  // @LINE:19
  final class ReverseSearch {

  
    // @LINE:19
    def index(page:Int = 1): Call = {
      
      Call("GET", "/" + "games/search" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
  }

  // @LINE:770
  final class ReverseOAuth {

  
    // @LINE:782
    def testTokens: Call = {
      
      Call("POST", "/" + "api/token/test")
    }
  
    // @LINE:770
    def authorize: Call = {
      
      Call("GET", "/" + "oauth")
    }
  
    // @LINE:774
    def revokeClient: Call = {
      
      Call("POST", "/" + "oauth/revoke-client")
    }
  
    // @LINE:771
    def legacyTokenApply: Call = {
      
      Call("POST", "/" + "oauth")
    }
  
    // @LINE:773
    def authorizeApply: Call = {
      
      Call("POST", "/" + "oauth/authorize")
    }
  
    // @LINE:781
    def challengeTokens: Call = {
      
      Call("POST", "/" + "api/token/admin-challenge")
    }
  
    // @LINE:775
    def tokenApply: Call = {
      
      Call("POST", "/" + "api/token")
    }
  
    // @LINE:776
    def tokenRevoke: Call = {
      
      Call("DELETE", "/" + "api/token")
    }
  
    // @LINE:772
    def legacyAuthorize: Call = {
      
      Call("GET", "/" + "oauth/authorize")
    }
  
  }

  // @LINE:637
  final class ReverseApi {

  
    // @LINE:645
    def user(name:String): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)))
    }
  
    // @LINE:653
    def game(id:String): Call = {
      
      Call("GET", "/" + "api/game/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:655
    def tournament(id:String): Call = {
      
      Call("GET", "/" + "api/tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:679
    def eventStream: Call = {
      
      Call("GET", "/" + "api/stream/event")
    }
  
    // @LINE:675
    def crosstable(u1:String, u2:String): Call = {
      
      Call("GET", "/" + "api/crosstable/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("u1", u1)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("u2", u2)))
    }
  
    // @LINE:680
    def moveStream(id:String): Call = {
      
      Call("GET", "/" + "api/stream/game/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:670
    def swissGames(id:String): Call = {
      
      Call("GET", "/" + "api/swiss/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/games")
    }
  
    // @LINE:658
    def tournamentTeams(id:String): Call = {
      
      Call("GET", "/" + "api/tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/teams")
    }
  
    // @LINE:654
    def currentTournaments: Call = {
      
      Call("GET", "/" + "api/tournament")
    }
  
    // @LINE:657
    def tournamentResults(id:String): Call = {
      
      Call("GET", "/" + "api/tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/results")
    }
  
    // @LINE:651
    def perfStat(name:String, perfKey:String): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/perf/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("perfKey", perfKey)))
    }
  
    // @LINE:638
    def usersByIds: Call = {
      
      Call("POST", "/" + "api/users")
    }
  
    // @LINE:646
    def activity(name:String): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/activity")
    }
  
    // @LINE:676
    def gamesByUsersStream: Call = {
      
      Call("POST", "/" + "api/stream/games-by-users")
    }
  
    // @LINE:671
    def swissResults(id:String): Call = {
      
      Call("GET", "/" + "api/swiss/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/results")
    }
  
    // @LINE:644
    def tournamentsByOwner(name:String, status:List[Int]): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/tournament/created" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[List[Int]]].unbind("status", status)))))
    }
  
    // @LINE:674
    def usersStatus: Call = {
      
      Call("GET", "/" + "api/users/status")
    }
  
    // @LINE:678
    def gamesByIdsStreamAddIds(streamId:String): Call = {
      
      Call("POST", "/" + "api/stream/games/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("streamId", streamId)) + "/add")
    }
  
    // @LINE:673
    def status: Call = {
      
      Call("GET", "/" + "api/status")
    }
  
    // @LINE:696
    def cloudEval: Call = {
      
      Call("GET", "/" + "api/cloud-eval")
    }
  
    // @LINE:677
    def gamesByIdsStream(streamId:String): Call = {
      
      Call("POST", "/" + "api/stream/games/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("streamId", streamId)))
    }
  
    // @LINE:637
    def index: Call = {
      
      Call("GET", "/" + "api")
    }
  
    // @LINE:715
    def userGames(name:String): Call = {
      
      Call("GET", "/" + "api/user/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("name", name)) + "/games")
    }
  
    // @LINE:656
    def tournamentGames(id:String): Call = {
      
      Call("GET", "/" + "api/tournament/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/games")
    }
  
  }

  // @LINE:357
  final class ReverseTournamentCrud {

  
    // @LINE:357
    def index(page:Int = 1): Call = {
      
      Call("GET", "/" + "tournament/manager" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:359
    def edit(id:String): Call = {
      
      Call("GET", "/" + "tournament/manager/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:362
    def create: Call = {
      
      Call("POST", "/" + "tournament/manager")
    }
  
    // @LINE:358
    def cloneT(id:String): Call = {
      
      Call("GET", "/" + "tournament/manager/clone/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:361
    def form: Call = {
      
      Call("GET", "/" + "tournament/manager/new")
    }
  
    // @LINE:360
    def update(id:String): Call = {
      
      Call("POST", "/" + "tournament/manager/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
  }

  // @LINE:482
  final class ReverseNotify {

  
    // @LINE:482
    def recent(page:Int = 1): Call = {
      
      Call("GET", "/" + "notify" + play.core.routing.queryString(List(if(page == 1) None else Some(implicitly[play.api.mvc.QueryStringBindable[Int]].unbind("page", page)))))
    }
  
    // @LINE:483
    def clear: Call = {
      
      Call("POST", "/" + "notify/clear")
    }
  
  }

  // @LINE:699
  final class ReverseBulkPairing {

  
    // @LINE:699
    def list: Call = {
      
      Call("GET", "/" + "api/bulk-pairing")
    }
  
    // @LINE:700
    def create: Call = {
      
      Call("POST", "/" + "api/bulk-pairing")
    }
  
    // @LINE:701
    def delete(id:String): Call = {
      
      Call("DELETE", "/" + "api/bulk-pairing/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:702
    def startClocks(id:String): Call = {
      
      Call("POST", "/" + "api/bulk-pairing/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/start-clocks")
    }
  
  }

  // @LINE:806
  final class ReverseDev {

  
    // @LINE:806
    def cli: Call = {
      
      Call("GET", "/" + "dev/cli")
    }
  
    // @LINE:807
    def cliPost: Call = {
      
      Call("POST", "/" + "dev/cli")
    }
  
    // @LINE:810
    def settingsPost(id:String): Call = {
      
      Call("POST", "/" + "dev/settings/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:808
    def command: Call = {
      
      Call("POST", "/" + "cli")
    }
  
    // @LINE:809
    def settings: Call = {
      
      Call("GET", "/" + "dev/settings")
    }
  
  }

  // @LINE:486
  final class ReverseVideo {

  
    // @LINE:486
    def index: Call = {
      
      Call("GET", "/" + "video")
    }
  
    // @LINE:487
    def tags: Call = {
      
      Call("GET", "/" + "video/tags")
    }
  
    // @LINE:488
    def author(author:String): Call = {
      
      Call("GET", "/" + "video/author/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("author", author)))
    }
  
    // @LINE:489
    def show(id:String): Call = {
      
      Call("GET", "/" + "video/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
  }

  // @LINE:12
  final class ReverseAccount {

  
    // @LINE:757
    def signout(sessionId:String): Call = {
      
      Call("POST", "/" + "account/signout/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("sessionId", sessionId)))
    }
  
    // @LINE:681
    def apiMe: Call = {
      
      Call("GET", "/" + "api/account")
    }
  
    // @LINE:746
    def kidPost: Call = {
      
      Call("POST", "/" + "account/kid")
    }
  
    // @LINE:743
    def username: Call = {
      
      Call("GET", "/" + "account/username")
    }
  
    // @LINE:735
    def email: Call = {
      
      Call("GET", "/" + "account/email")
    }
  
    // @LINE:753
    def reopenLogin(token:String): Call = {
      
      Call("GET", "/" + "account/reopen/login/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("token", token)))
    }
  
    // @LINE:748
    def setupTwoFactor: Call = {
      
      Call("POST", "/" + "account/twofactor/setup")
    }
  
    // @LINE:736
    def emailApply: Call = {
      
      Call("POST", "/" + "account/email")
    }
  
    // @LINE:682
    def apiNowPlaying: Call = {
      
      Call("GET", "/" + "api/account/playing")
    }
  
    // @LINE:752
    def reopenSent(email:String): Call = {
      
      Call("GET", "/" + "account/reopen/sent/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("email", email)))
    }
  
    // @LINE:741
    def profile: Call = {
      
      Call("GET", "/" + "account/profile")
    }
  
    // @LINE:758
    def nowPlaying: Call = {
      
      Call("GET", "/" + "account/now-playing")
    }
  
    // @LINE:734
    def passwdApply: Call = {
      
      Call("POST", "/" + "account/passwd")
    }
  
    // @LINE:756
    def security: Call = {
      
      Call("GET", "/" + "account/security")
    }
  
    // @LINE:739
    def close: Call = {
      
      Call("GET", "/" + "account/close")
    }
  
    // @LINE:745
    def kid: Call = {
      
      Call("GET", "/" + "account/kid")
    }
  
    // @LINE:683
    def apiEmail: Call = {
      
      Call("GET", "/" + "api/account/email")
    }
  
    // @LINE:685
    def apiKidPost: Call = {
      
      Call("POST", "/" + "api/account/kid")
    }
  
    // @LINE:747
    def twoFactor: Call = {
      
      Call("GET", "/" + "account/twofactor")
    }
  
    // @LINE:737
    def emailConfirmHelp: Call = {
      
      Call("GET", "/" + "contact/email-confirm/help")
    }
  
    // @LINE:733
    def passwd: Call = {
      
      Call("GET", "/" + "account/passwd")
    }
  
    // @LINE:749
    def disableTwoFactor: Call = {
      
      Call("POST", "/" + "account/twofactor/disable")
    }
  
    // @LINE:754
    def data: Call = {
      
      Call("GET", "/" + "account/personal-data")
    }
  
    // @LINE:744
    def usernameApply: Call = {
      
      Call("POST", "/" + "account/username")
    }
  
    // @LINE:684
    def apiKid: Call = {
      
      Call("GET", "/" + "api/account/kid")
    }
  
    // @LINE:740
    def closeConfirm: Call = {
      
      Call("POST", "/" + "account/closeConfirm")
    }
  
    // @LINE:751
    def reopenApply: Call = {
      
      Call("POST", "/" + "account/reopen/send")
    }
  
    // @LINE:750
    def reopen: Call = {
      
      Call("GET", "/" + "account/reopen")
    }
  
    // @LINE:12
    def info: Call = {
      
      Call("GET", "/" + "account/info")
    }
  
    // @LINE:742
    def profileApply: Call = {
      
      Call("POST", "/" + "account/profile")
    }
  
    // @LINE:738
    def emailConfirm(token:String): Call = {
      
      Call("GET", "/" + "account/email/confirm/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("token", token)))
    }
  
  }

  // @LINE:253
  final class ReverseLearn {

  
    // @LINE:253
    def index: Call = {
      
      Call("GET", "/" + "learn")
    }
  
    // @LINE:254
    def score: Call = {
      
      Call("POST", "/" + "learn/score")
    }
  
    // @LINE:255
    def reset: Call = {
      
      Call("POST", "/" + "learn/reset")
    }
  
    // @LINE:256
    def indexLang(lang:String): Call = {
      
      Call("GET", "/" + implicitly[play.api.mvc.PathBindable[String]].unbind("lang", lang) + "/learn")
    }
  
  }


}
