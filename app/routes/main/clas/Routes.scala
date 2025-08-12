// @GENERATOR:play-routes-compiler
// @SOURCE:conf/clas.routes

package clas

import play.core.routing._

import play.api.mvc._



final class Routes(
  override val errorHandler: play.api.http.HttpErrorHandler, 
  // @LINE:1
  Clas_0: controllers.clas.Clas,
) extends GeneratedRouter {

  final val prefix: String = "/"
  def withPrefix(addPrefix: String): Routes = ???



  // @LINE:1
  private[this] val controllers_clas_Clas_index0_route = Route("GET",
    PathPattern(List(StaticPart("class")))
  )

  // @LINE:2
  private[this] val controllers_clas_Clas_form1_route = Route("GET",
    PathPattern(List(StaticPart("class/new")))
  )

  // @LINE:3
  private[this] val controllers_clas_Clas_becomeTeacher2_route = Route("POST",
    PathPattern(List(StaticPart("class/become-teacher")))
  )

  // @LINE:4
  private[this] val controllers_clas_Clas_create3_route = Route("POST",
    PathPattern(List(StaticPart("class/new")))
  )

  // @LINE:5
  private[this] val controllers_clas_Clas_invitation4_route = Route("GET",
    PathPattern(List(StaticPart("class/invitation/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:6
  private[this] val controllers_clas_Clas_invitationAccept5_route = Route("POST",
    PathPattern(List(StaticPart("class/invitation/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:7
  private[this] val controllers_clas_Clas_teacher6_route = Route("GET",
    PathPattern(List(StaticPart("class/teacher/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:8
  private[this] val controllers_clas_Clas_show7_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:9
  private[this] val controllers_clas_Clas_edit8_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:10
  private[this] val controllers_clas_Clas_update9_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:11
  private[this] val controllers_clas_Clas_wall10_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/news")))
  )

  // @LINE:12
  private[this] val controllers_clas_Clas_wallEdit11_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/news/edit")))
  )

  // @LINE:13
  private[this] val controllers_clas_Clas_wallUpdate12_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/news/edit")))
  )

  // @LINE:14
  private[this] val controllers_clas_Clas_notifyStudents13_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/notify")))
  )

  // @LINE:15
  private[this] val controllers_clas_Clas_notifyPost14_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/notifyPost")))
  )

  // @LINE:16
  private[this] val controllers_clas_Clas_students15_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/students")))
  )

  // @LINE:17
  private[this] val controllers_clas_Clas_archive16_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/archive")))
  )

  // @LINE:18
  private[this] val controllers_clas_Clas_learn17_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/progress/learn")))
  )

  // @LINE:19
  private[this] val controllers_clas_Clas_progress18_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/progress/"), DynamicPart("pt", """[^/]+""",true), StaticPart("/"), DynamicPart("days", """[^/]+""",true)))
  )

  // @LINE:20
  private[this] val controllers_clas_Clas_studentForm19_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/add")))
  )

  // @LINE:21
  private[this] val controllers_clas_Clas_studentCreate20_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/new")))
  )

  // @LINE:22
  private[this] val controllers_clas_Clas_studentManyForm21_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/many")))
  )

  // @LINE:23
  private[this] val controllers_clas_Clas_studentManyCreate22_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/many")))
  )

  // @LINE:24
  private[this] val controllers_clas_Clas_studentInvite23_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/invite")))
  )

  // @LINE:25
  private[this] val controllers_clas_Clas_studentShow24_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:26
  private[this] val controllers_clas_Clas_studentArchive25_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true), StaticPart("/archive")))
  )

  // @LINE:27
  private[this] val controllers_clas_Clas_studentResetPassword26_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true), StaticPart("/reset-password")))
  )

  // @LINE:28
  private[this] val controllers_clas_Clas_studentEdit27_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true), StaticPart("/edit")))
  )

  // @LINE:29
  private[this] val controllers_clas_Clas_studentUpdate28_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true), StaticPart("/edit")))
  )

  // @LINE:30
  private[this] val controllers_clas_Clas_studentRelease29_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true), StaticPart("/release")))
  )

  // @LINE:31
  private[this] val controllers_clas_Clas_studentReleasePost30_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true), StaticPart("/release")))
  )

  // @LINE:32
  private[this] val controllers_clas_Clas_studentClose31_route = Route("GET",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true), StaticPart("/close")))
  )

  // @LINE:33
  private[this] val controllers_clas_Clas_studentClosePost32_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/student/"), DynamicPart("username", """[^/]+""",true), StaticPart("/close")))
  )

  // @LINE:34
  private[this] val controllers_clas_Clas_invitationRevoke33_route = Route("POST",
    PathPattern(List(StaticPart("class/"), DynamicPart("id", """\w{8}""",false), StaticPart("/invitation/revoke")))
  )


  val pathRouters: Map[String, PartialFunction[RequestHeader, Handler]] = Map(
    
      "class" -> {
        
          // @LINE:1
          case controllers_clas_Clas_index0_route(params@_) =>
            named("Clas.index") {
              call { 
                  Clas_0.index
              }
            }
        
          // @LINE:2
          case controllers_clas_Clas_form1_route(params@_) =>
            named("Clas.form") {
              call { 
                  Clas_0.form
              }
            }
        
          // @LINE:3
          case controllers_clas_Clas_becomeTeacher2_route(params@_) =>
            named("Clas.becomeTeacher") {
              call { 
                  Clas_0.becomeTeacher
              }
            }
        
          // @LINE:4
          case controllers_clas_Clas_create3_route(params@_) =>
            named("Clas.create") {
              call { 
                  Clas_0.create
              }
            }
        
          // @LINE:5
          case controllers_clas_Clas_invitation4_route(params@_) =>
            named("Clas.invitation") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.invitation(id)
              }
            }
        
          // @LINE:6
          case controllers_clas_Clas_invitationAccept5_route(params@_) =>
            named("Clas.invitationAccept") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.invitationAccept(id)
              }
            }
        
          // @LINE:7
          case controllers_clas_Clas_teacher6_route(params@_) =>
            named("Clas.teacher") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Clas_0.teacher(username)
              }
            }
        
          // @LINE:8
          case controllers_clas_Clas_show7_route(params@_) =>
            named("Clas.show") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.show(id)
              }
            }
        
          // @LINE:9
          case controllers_clas_Clas_edit8_route(params@_) =>
            named("Clas.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.edit(id)
              }
            }
        
          // @LINE:10
          case controllers_clas_Clas_update9_route(params@_) =>
            named("Clas.update") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.update(id)
              }
            }
        
          // @LINE:11
          case controllers_clas_Clas_wall10_route(params@_) =>
            named("Clas.wall") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.wall(id)
              }
            }
        
          // @LINE:12
          case controllers_clas_Clas_wallEdit11_route(params@_) =>
            named("Clas.wallEdit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.wallEdit(id)
              }
            }
        
          // @LINE:13
          case controllers_clas_Clas_wallUpdate12_route(params@_) =>
            named("Clas.wallUpdate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.wallUpdate(id)
              }
            }
        
          // @LINE:14
          case controllers_clas_Clas_notifyStudents13_route(params@_) =>
            named("Clas.notifyStudents") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.notifyStudents(id)
              }
            }
        
          // @LINE:15
          case controllers_clas_Clas_notifyPost14_route(params@_) =>
            named("Clas.notifyPost") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.notifyPost(id)
              }
            }
        
          // @LINE:16
          case controllers_clas_Clas_students15_route(params@_) =>
            named("Clas.students") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.students(id)
              }
            }
        
          // @LINE:17
          case controllers_clas_Clas_archive16_route(params@_) =>
            named("Clas.archive") {
              call(params.fromPath[String]("id", None), params.fromQuery[Boolean]("v", None)) { (id, v) =>
                  Clas_0.archive(id, v)
              }
            }
        
          // @LINE:18
          case controllers_clas_Clas_learn17_route(params@_) =>
            named("Clas.learn") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.learn(id)
              }
            }
        
          // @LINE:19
          case controllers_clas_Clas_progress18_route(params@_) =>
            named("Clas.progress") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("pt", None), params.fromPath[Int]("days", None)) { (id, pt, days) =>
                  Clas_0.progress(id, pt, days)
              }
            }
        
          // @LINE:20
          case controllers_clas_Clas_studentForm19_route(params@_) =>
            named("Clas.studentForm") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.studentForm(id)
              }
            }
        
          // @LINE:21
          case controllers_clas_Clas_studentCreate20_route(params@_) =>
            named("Clas.studentCreate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.studentCreate(id)
              }
            }
        
          // @LINE:22
          case controllers_clas_Clas_studentManyForm21_route(params@_) =>
            named("Clas.studentManyForm") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.studentManyForm(id)
              }
            }
        
          // @LINE:23
          case controllers_clas_Clas_studentManyCreate22_route(params@_) =>
            named("Clas.studentManyCreate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.studentManyCreate(id)
              }
            }
        
          // @LINE:24
          case controllers_clas_Clas_studentInvite23_route(params@_) =>
            named("Clas.studentInvite") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.studentInvite(id)
              }
            }
        
          // @LINE:25
          case controllers_clas_Clas_studentShow24_route(params@_) =>
            named("Clas.studentShow") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None)) { (id, username) =>
                  Clas_0.studentShow(id, username)
              }
            }
        
          // @LINE:26
          case controllers_clas_Clas_studentArchive25_route(params@_) =>
            named("Clas.studentArchive") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None), params.fromQuery[Boolean]("v", None)) { (id, username, v) =>
                  Clas_0.studentArchive(id, username, v)
              }
            }
        
          // @LINE:27
          case controllers_clas_Clas_studentResetPassword26_route(params@_) =>
            named("Clas.studentResetPassword") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None)) { (id, username) =>
                  Clas_0.studentResetPassword(id, username)
              }
            }
        
          // @LINE:28
          case controllers_clas_Clas_studentEdit27_route(params@_) =>
            named("Clas.studentEdit") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None)) { (id, username) =>
                  Clas_0.studentEdit(id, username)
              }
            }
        
          // @LINE:29
          case controllers_clas_Clas_studentUpdate28_route(params@_) =>
            named("Clas.studentUpdate") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None)) { (id, username) =>
                  Clas_0.studentUpdate(id, username)
              }
            }
        
          // @LINE:30
          case controllers_clas_Clas_studentRelease29_route(params@_) =>
            named("Clas.studentRelease") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None)) { (id, username) =>
                  Clas_0.studentRelease(id, username)
              }
            }
        
          // @LINE:31
          case controllers_clas_Clas_studentReleasePost30_route(params@_) =>
            named("Clas.studentReleasePost") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None)) { (id, username) =>
                  Clas_0.studentReleasePost(id, username)
              }
            }
        
          // @LINE:32
          case controllers_clas_Clas_studentClose31_route(params@_) =>
            named("Clas.studentClose") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None)) { (id, username) =>
                  Clas_0.studentClose(id, username)
              }
            }
        
          // @LINE:33
          case controllers_clas_Clas_studentClosePost32_route(params@_) =>
            named("Clas.studentClosePost") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("username", None)) { (id, username) =>
                  Clas_0.studentClosePost(id, username)
              }
            }
        
          // @LINE:34
          case controllers_clas_Clas_invitationRevoke33_route(params@_) =>
            named("Clas.invitationRevoke") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Clas_0.invitationRevoke(id)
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
