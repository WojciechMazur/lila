// @GENERATOR:play-routes-compiler
// @SOURCE:conf/report.routes

import play.api.mvc.Call




// @LINE:1
package controllers.report {

  // @LINE:1
  final class ReverseReport {

  
    // @LINE:8
    def process(id:String): Call = {
      
      Call("POST", "/" + "report/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/process")
    }
  
    // @LINE:3
    def flag: Call = {
      
      Call("POST", "/" + "report/flag")
    }
  
    // @LINE:9
    def xfiles(id:String): Call = {
      
      Call("POST", "/" + "report/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/xfiles")
    }
  
    // @LINE:2
    def create: Call = {
      
      Call("POST", "/" + "report")
    }
  
    // @LINE:10
    def snooze(id:String, dur:String): Call = {
      
      Call("POST", "/" + "report/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/snooze/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("dur", dur)))
    }
  
    // @LINE:6
    def listWithFilter(room:String): Call = {
      
      Call("GET", "/" + "report/list/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("room", room)))
    }
  
    // @LINE:4
    def thanks(reported:String): Call = {
      
      Call("GET", "/" + "report/thanks" + play.core.routing.queryString(List(Some(implicitly[play.api.mvc.QueryStringBindable[String]].unbind("reported", reported)))))
    }
  
    // @LINE:11
    def currentCheatInquiry(username:String): Call = {
      
      Call("GET", "/" + "report/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("username", username)) + "/cheat-inquiry")
    }
  
    // @LINE:1
    def form: Call = {
      
      Call("GET", "/" + "report")
    }
  
    // @LINE:7
    def inquiry(id:String): Call = {
      
      Call("POST", "/" + "report/" + play.core.routing.dynamicString(implicitly[play.api.mvc.PathBindable[String]].unbind("id", id)) + "/inquiry")
    }
  
    // @LINE:5
    def list: Call = {
      
      Call("GET", "/" + "report/list")
    }
  
  }


}
