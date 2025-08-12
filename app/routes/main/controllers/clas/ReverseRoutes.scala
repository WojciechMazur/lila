// @GENERATOR:play-routes-compiler
// @SOURCE:conf/clas.routes

import play.api.mvc.Call




// @LINE:1
package controllers.clas {

  // @LINE:1
  final class ReverseClas {

  
    // @LINE:29
    def studentUpdate(id:String, username:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/edit")
    }
  
    // @LINE:33
    def studentClosePost(id:String, username:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/close")
    }
  
    // @LINE:3
    def becomeTeacher: Call = {
      
      Call("POST", "/" + "class/become-teacher")
    }
  
    // @LINE:8
    def show(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id))
    }
  
    // @LINE:34
    def invitationRevoke(id:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/invitation/revoke")
    }
  
    // @LINE:21
    def studentCreate(id:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/new")
    }
  
    // @LINE:9
    def edit(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:26
    def studentArchive(id:String, username:String, v:Boolean): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/archive" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Boolean]].unbind("v", v)))))
    }
  
    // @LINE:4
    def create: Call = {
      
      Call("POST", "/" + "class/new")
    }
  
    // @LINE:18
    def learn(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/progress/learn")
    }
  
    // @LINE:22
    def studentManyForm(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/many")
    }
  
    // @LINE:12
    def wallEdit(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/news/edit")
    }
  
    // @LINE:23
    def studentManyCreate(id:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/many")
    }
  
    // @LINE:25
    def studentShow(id:String, username:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:24
    def studentInvite(id:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/invite")
    }
  
    // @LINE:7
    def teacher(username:String): Call = {
      
      Call("GET", "/" + "class/teacher/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:15
    def notifyPost(id:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/notifyPost")
    }
  
    // @LINE:28
    def studentEdit(id:String, username:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/edit")
    }
  
    // @LINE:5
    def invitation(id:String): Call = {
      
      Call("GET", "/" + "class/invitation/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:2
    def form: Call = {
      
      Call("GET", "/" + "class/new")
    }
  
    // @LINE:27
    def studentResetPassword(id:String, username:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/reset-password")
    }
  
    // @LINE:6
    def invitationAccept(id:String): Call = {
      
      Call("POST", "/" + "class/invitation/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)))
    }
  
    // @LINE:32
    def studentClose(id:String, username:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/close")
    }
  
    // @LINE:13
    def wallUpdate(id:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/news/edit")
    }
  
    // @LINE:30
    def studentRelease(id:String, username:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/release")
    }
  
    // @LINE:20
    def studentForm(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/add")
    }
  
    // @LINE:17
    def archive(id:String, v:Boolean): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/archive" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[Boolean]].unbind("v", v)))))
    }
  
    // @LINE:10
    def update(id:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/edit")
    }
  
    // @LINE:11
    def wall(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/news")
    }
  
    // @LINE:16
    def students(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/students")
    }
  
    // @LINE:19
    def progress(id:String, pt:String, days:Int): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/progress/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("pt", pt)) + "/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[Int]].unbind("days", days)))
    }
  
    // @LINE:1
    def index: Call = {
      
      Call("GET", "/" + "class")
    }
  
    // @LINE:31
    def studentReleasePost(id:String, username:String): Call = {
      
      Call("POST", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/student/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/release")
    }
  
    // @LINE:14
    def notifyStudents(id:String): Call = {
      
      Call("GET", "/" + "class/" + implicitly[play.api.mvc.PathBindable[String]].unbind("id", id) + "/notify")
    }
  
  }


}
