// @GENERATOR:play-routes-compiler
// @SOURCE:conf/appeal.routes

import play.api.mvc.Call




// @LINE:1
package controllers.appeal {

  // @LINE:1
  final class ReverseAppeal {

  
    // @LINE:5
    def show(username:String): Call = {
      
      Call("GET", "/" + "appeal/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:3
    def landing: Call = {
      
      Call("GET", "/" + "appeal/landing")
    }
  
    // @LINE:8
    def snooze(username:String, dur:String): Call = {
      
      Call("POST", "/" + "appeal/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/snooze/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("dur", dur)))
    }
  
    // @LINE:4
    def queue: Call = {
      
      Call("GET", "/" + "appeal/queue")
    }
  
    // @LINE:2
    def post: Call = {
      
      Call("POST", "/" + "appeal")
    }
  
    // @LINE:6
    def reply(username:String): Call = {
      
      Call("POST", "/" + "appeal/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)))
    }
  
    // @LINE:9
    def sendToZulip(username:String): Call = {
      
      Call("POST", "/" + "appeal/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/send-to-zulip")
    }
  
    // @LINE:7
    def mute(username:String): Call = {
      
      Call("POST", "/" + "appeal/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/mute")
    }
  
    // @LINE:1
    def home: Call = {
      
      Call("GET", "/" + "appeal")
    }
  
  }


}
