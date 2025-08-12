package lila.i18n



// format: OFF
private object `mi-NZ` {

  def load: java.util.HashMap[MessageKey, Translation] = {
    val m = new java.util.HashMap[MessageKey, Translation](2)
m.put("emails:emailConfirm_subject",new Simple("""Tēnā, whakaūhia tō pūkete mō te lichess.org, %s"""))
    m
  }
}
