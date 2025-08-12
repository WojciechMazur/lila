// @GENERATOR:play-routes-compiler
// @SOURCE:conf/appeal.routes

package appeal

import play.core.routing._

import play.api.mvc._



final class Routes(
  override val errorHandler: play.api.http.HttpErrorHandler, 
  // @LINE:1
  Appeal_0: controllers.appeal.Appeal,
) extends GeneratedRouter {

  final val prefix: String = "/"
  def withPrefix(addPrefix: String): Routes = ???



  // @LINE:1
  private[this] val controllers_appeal_Appeal_home0_route = Route("GET",
    PathPattern(List(StaticPart("appeal")))
  )

  // @LINE:2
  private[this] val controllers_appeal_Appeal_post1_route = Route("POST",
    PathPattern(List(StaticPart("appeal")))
  )

  // @LINE:3
  private[this] val controllers_appeal_Appeal_landing2_route = Route("GET",
    PathPattern(List(StaticPart("appeal/landing")))
  )

  // @LINE:4
  private[this] val controllers_appeal_Appeal_queue3_route = Route("GET",
    PathPattern(List(StaticPart("appeal/queue")))
  )

  // @LINE:5
  private[this] val controllers_appeal_Appeal_show4_route = Route("GET",
    PathPattern(List(StaticPart("appeal/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:6
  private[this] val controllers_appeal_Appeal_reply5_route = Route("POST",
    PathPattern(List(StaticPart("appeal/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:7
  private[this] val controllers_appeal_Appeal_mute6_route = Route("POST",
    PathPattern(List(StaticPart("appeal/"), DynamicPart("username", """[^/]+""",true), StaticPart("/mute")))
  )

  // @LINE:8
  private[this] val controllers_appeal_Appeal_snooze7_route = Route("POST",
    PathPattern(List(StaticPart("appeal/"), DynamicPart("username", """[^/]+""",true), StaticPart("/snooze/"), DynamicPart("dur", """[^/]+""",true)))
  )

  // @LINE:9
  private[this] val controllers_appeal_Appeal_sendToZulip8_route = Route("POST",
    PathPattern(List(StaticPart("appeal/"), DynamicPart("username", """[^/]+""",true), StaticPart("/send-to-zulip")))
  )


  val pathRouters: Map[String, PartialFunction[RequestHeader, Handler]] = Map(
    
      "appeal" -> {
        
          // @LINE:1
          case controllers_appeal_Appeal_home0_route(params@_) =>
            named("Appeal.home") {
              call { 
                  Appeal_0.home
              }
            }
        
          // @LINE:2
          case controllers_appeal_Appeal_post1_route(params@_) =>
            named("Appeal.post") {
              call { 
                  Appeal_0.post
              }
            }
        
          // @LINE:3
          case controllers_appeal_Appeal_landing2_route(params@_) =>
            named("Appeal.landing") {
              call { 
                  Appeal_0.landing
              }
            }
        
          // @LINE:4
          case controllers_appeal_Appeal_queue3_route(params@_) =>
            named("Appeal.queue") {
              call { 
                  Appeal_0.queue
              }
            }
        
          // @LINE:5
          case controllers_appeal_Appeal_show4_route(params@_) =>
            named("Appeal.show") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Appeal_0.show(username)
              }
            }
        
          // @LINE:6
          case controllers_appeal_Appeal_reply5_route(params@_) =>
            named("Appeal.reply") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Appeal_0.reply(username)
              }
            }
        
          // @LINE:7
          case controllers_appeal_Appeal_mute6_route(params@_) =>
            named("Appeal.mute") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Appeal_0.mute(username)
              }
            }
        
          // @LINE:8
          case controllers_appeal_Appeal_snooze7_route(params@_) =>
            named("Appeal.snooze") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("dur", None)) { (username, dur) =>
                  Appeal_0.snooze(username, dur)
              }
            }
        
          // @LINE:9
          case controllers_appeal_Appeal_sendToZulip8_route(params@_) =>
            named("Appeal.sendToZulip") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Appeal_0.sendToZulip(username)
              }
            }
        
      },
    
  )

  val routes: PartialFunction[RequestHeader, Handler] =
    { 
      val emptyPathRouter = pathRouters get ""
      Function unlift { (req: RequestHeader) =>
        pathRouters.get(req.path.drop(1).takeWhile(_ != '/')).orElse(emptyPathRouter).flatMap(_ lift req)
      }
    }
}
