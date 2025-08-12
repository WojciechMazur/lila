package lila.i18n



// format: OFF
private object `aa-ER` {

  def load: java.util.HashMap[MessageKey, Translation] = {
    val m = new java.util.HashMap[MessageKey, Translation](4)
m.put("emails:emailConfirm_subject",new Simple("""Bevestig jou lichess.org-rekening, %s"""))
m.put("emails:emailConfirm_click",new Simple("""Klik op die skakel om jou Lichess-rekening te aktiveer."""))
m.put("emails:emailConfirm_ignore",new Simple("""As jy nie by Lichess geregistreer het nie, kan jy hierdie boodskap veilig ignoreer."""))
    m
  }
}
