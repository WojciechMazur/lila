// @GENERATOR:play-routes-compiler
// @SOURCE:conf/report.routes

package report

import play.core.routing._

import play.api.mvc._



final class Routes(
  override val errorHandler: play.api.http.HttpErrorHandler, 
  // @LINE:1
  Report_0: controllers.report.Report,
) extends GeneratedRouter {

  final val prefix: String = "/"
  def withPrefix(addPrefix: String): Routes = ???



  // @LINE:1
  private[this] val controllers_report_Report_form0_route = Route("GET",
    PathPattern(List(StaticPart("report")))
  )

  // @LINE:2
  private[this] val controllers_report_Report_create1_route = Route("POST",
    PathPattern(List(StaticPart("report")))
  )

  // @LINE:3
  private[this] val controllers_report_Report_flag2_route = Route("POST",
    PathPattern(List(StaticPart("report/flag")))
  )

  // @LINE:4
  private[this] val controllers_report_Report_thanks3_route = Route("GET",
    PathPattern(List(StaticPart("report/thanks")))
  )

  // @LINE:5
  private[this] val controllers_report_Report_list4_route = Route("GET",
    PathPattern(List(StaticPart("report/list")))
  )

  // @LINE:6
  private[this] val controllers_report_Report_listWithFilter5_route = Route("GET",
    PathPattern(List(StaticPart("report/list/"), DynamicPart("room", """[^/]+""",true)))
  )

  // @LINE:7
  private[this] val controllers_report_Report_inquiry6_route = Route("POST",
    PathPattern(List(StaticPart("report/"), DynamicPart("id", """[^/]+""",true), StaticPart("/inquiry")))
  )

  // @LINE:8
  private[this] val controllers_report_Report_process7_route = Route("POST",
    PathPattern(List(StaticPart("report/"), DynamicPart("id", """[^/]+""",true), StaticPart("/process")))
  )

  // @LINE:9
  private[this] val controllers_report_Report_xfiles8_route = Route("POST",
    PathPattern(List(StaticPart("report/"), DynamicPart("id", """[^/]+""",true), StaticPart("/xfiles")))
  )

  // @LINE:10
  private[this] val controllers_report_Report_snooze9_route = Route("POST",
    PathPattern(List(StaticPart("report/"), DynamicPart("id", """[^/]+""",true), StaticPart("/snooze/"), DynamicPart("dur", """[^/]+""",true)))
  )

  // @LINE:11
  private[this] val controllers_report_Report_currentCheatInquiry10_route = Route("GET",
    PathPattern(List(StaticPart("report/"), DynamicPart("username", """[^/]+""",true), StaticPart("/cheat-inquiry")))
  )


  val pathRouters: Map[String, PartialFunction[RequestHeader, Handler]] = Map(
    
      "report" -> {
        
          // @LINE:1
          case controllers_report_Report_form0_route(params@_) =>
            named("Report.form") {
              call { 
                  Report_0.form
              }
            }
        
          // @LINE:2
          case controllers_report_Report_create1_route(params@_) =>
            named("Report.create") {
              call { 
                  Report_0.create
              }
            }
        
          // @LINE:3
          case controllers_report_Report_flag2_route(params@_) =>
            named("Report.flag") {
              call { 
                  Report_0.flag
              }
            }
        
          // @LINE:4
          case controllers_report_Report_thanks3_route(params@_) =>
            named("Report.thanks") {
              call(params.fromQuery[String]("reported", None)) { (reported) =>
                  Report_0.thanks(reported)
              }
            }
        
          // @LINE:5
          case controllers_report_Report_list4_route(params@_) =>
            named("Report.list") {
              call { 
                  Report_0.list
              }
            }
        
          // @LINE:6
          case controllers_report_Report_listWithFilter5_route(params@_) =>
            named("Report.listWithFilter") {
              call(params.fromPath[String]("room", None)) { (room) =>
                  Report_0.listWithFilter(room)
              }
            }
        
          // @LINE:7
          case controllers_report_Report_inquiry6_route(params@_) =>
            named("Report.inquiry") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Report_0.inquiry(id)
              }
            }
        
          // @LINE:8
          case controllers_report_Report_process7_route(params@_) =>
            named("Report.process") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Report_0.process(id)
              }
            }
        
          // @LINE:9
          case controllers_report_Report_xfiles8_route(params@_) =>
            named("Report.xfiles") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Report_0.xfiles(id)
              }
            }
        
          // @LINE:10
          case controllers_report_Report_snooze9_route(params@_) =>
            named("Report.snooze") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("dur", None)) { (id, dur) =>
                  Report_0.snooze(id, dur)
              }
            }
        
          // @LINE:11
          case controllers_report_Report_currentCheatInquiry10_route(params@_) =>
            named("Report.currentCheatInquiry") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Report_0.currentCheatInquiry(username)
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
