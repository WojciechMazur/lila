package lila.i18n



// format: OFF
private object `ak-GH` {

  def load: java.util.HashMap[MessageKey, Translation] = {
    val m = new java.util.HashMap[MessageKey, Translation](3)
m.put("playWithAFriend",new Simple("""Hello"""))
m.put("playWithTheMachine",new Simple("""Ok"""))
    m
  }
}
