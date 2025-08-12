package lila.i18n

import I18nQuantity._

// format: OFF
private object `sc-IT` {

  def load: java.util.HashMap[MessageKey, Translation] = {
    val m = new java.util.HashMap[MessageKey, Translation](34)
m.put("playWithAFriend",new Simple("""Gioga con unu amigu"""))
m.put("playWithTheMachine",new Simple("""Gioga chin su elaboradore"""))
m.put("toInviteSomeoneToPlayGiveThisUrl",new Simple("""Para inbidai calicunu dona issu custu URL"""))
m.put("gameOver",new Simple("""As perdiu"""))
m.put("waitingForOpponent",new Simple("""Ispettende unu enemigu"""))
m.put("waiting",new Simple("""Ispettende"""))
m.put("yourTurn",new Simple("""A tue"""))
m.put("aiNameLevelAiLevel",new Simple("""%1$s difficultade %2$s"""))
m.put("level",new Simple("""Difficultade"""))
m.put("strength",new Simple("""Fortza"""))
m.put("chat",new Simple("""Chat"""))
m.put("resign",new Simple("""Arrendidi"""))
m.put("checkmate",new Simple("""Scaccu maccu"""))
m.put("nbMinutes",new Plurals(new Map.Map2(One,"""%s minutu""",Other,"""%s minutos""")))
m.put("emails:emailConfirm_subject",new Simple("""Cunfirma su profilu de Lichess.org tou, %s"""))
m.put("emails:emailConfirm_click",new Simple("""Clica su lin pro abilitare su profilu Lichess tou:"""))
m.put("emails:emailConfirm_ignore",new Simple("""Si no ti ses registradu in Lichess, podes ignorare custu messagiu chena problemas."""))
m.put("emails:passwordReset_subject",new Simple("""Cambia sa password de lichess.org tua, %s"""))
m.put("emails:passwordReset_intro",new Simple("""Nos est bistadu pedidu de resetare sa password de profilu tou."""))
m.put("emails:passwordReset_clickOrIgnore",new Simple("""Si lu as pedidu tue, clica su lin a suta. Si nono, podes ignorare custa mail."""))
m.put("emails:emailChange_subject",new Escaped("""Cunfirma s'indiritzu email nou, %s""","""Cunfirma s&#39;indiritzu email nou, %s"""))
m.put("emails:emailChange_intro",new Escaped("""As pedidu de cambiare s'indiritzu email tou.""","""As pedidu de cambiare s&#39;indiritzu email tou."""))
m.put("emails:emailChange_click",new Simple("""Pro confirmare chi as atzessu a custa email, pro piaghere, clica in su link a suta:"""))
m.put("emails:welcome_subject",new Escaped("""Ben'ennidu in lichess.org, %s""","""Ben&#39;ennidu in lichess.org, %s"""))
m.put("emails:welcome_text",new Escaped("""As criadu su profilu tou de https://lichess.org cun sutzessu.

Custa est sa pagina de su profilu tou: %1$s. La podes acontzare in %2$s.

A ti divertire, e potan sos petzos tuos agatare sempre s'istrada cuntra de su re inimigu!""","""As criadu su profilu tou de https://lichess.org cun sutzessu.<br /><br />Custa est sa pagina de su profilu tou: %1$s. La podes acontzare in %2$s.<br /><br />A ti divertire, e potan sos petzos tuos agatare sempre s&#39;istrada cuntra de su re inimigu!"""))
m.put("emails:logInToLichess",new Simple("""Bintra in lichess.org, %s"""))
m.put("emails:common_orPaste",new Simple("""(No resessis a clicare? Proa a incollare in su browser tou!)"""))
m.put("emails:common_note",new Escaped("""Custa est una mail de servitziu, relativa a s'impitu tou de%s.""","""Custa est una mail de servitziu, relativa a s&#39;impitu tou de%s."""))
m.put("emails:common_contact",new Simple("""Pro nos contatare, pro piaghere impita %s."""))
m.put("learn:learnChess",new Simple("""Impara is scaccus"""))
m.put("learn:byPlaying",new Simple("""gioghendi!"""))
m.put("learn:menu",new Simple("""Menu"""))
m.put("learn:progressX",new Simple("""Progressusu: %s"""))
    m
  }
}
