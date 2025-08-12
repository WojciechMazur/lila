package lila.i18n



// format: OFF
private object `rn-BI` {

  def load: java.util.HashMap[MessageKey, Translation] = {
    val m = new java.util.HashMap[MessageKey, Translation](16)
m.put("emails:emailConfirm_subject",new Simple("""Emeza i konte yawe ya lichess.org, %s"""))
m.put("emails:emailConfirm_click",new Simple("""Fyonda hano kugira wemeze i konte yawe ya lichess:"""))
m.put("emails:emailConfirm_ignore",new Simple("""Nimba uta koresheje Lichess mukwiyandikisha, ubu butumwa bwihoze."""))
m.put("emails:passwordReset_subject",new Simple("""Subiriza akajambobanga ka konte yawe ya lichess.org, %s"""))
m.put("emails:passwordReset_intro",new Simple("""Twaronse ubutumwa bwo gusubiriza akajambobanga ka konte yawe."""))
m.put("emails:passwordReset_clickOrIgnore",new Escaped("""Nimba ariwe warungitse ubwo butumwa, fyonda aho musi. Atar'uko, ubu butumwa bwihoze.""","""Nimba ariwe warungitse ubwo butumwa, fyonda aho musi. Atar&#39;uko, ubu butumwa bwihoze."""))
m.put("emails:emailChange_subject",new Simple("""Emeza email yawe nshasha, %s"""))
m.put("emails:emailChange_intro",new Simple("""Mwasavye guhindura email yanyu."""))
m.put("emails:emailChange_click",new Escaped("""Kugira mwemeze kwi'yi email ari gwanyu, fyonda aho musi:""","""Kugira mwemeze kwi&#39;yi email ari gwanyu, fyonda aho musi:"""))
m.put("emails:welcome_subject",new Simple("""Kaze kuri lichess.org, %s"""))
m.put("emails:welcome_text",new Escaped("""Mwahejeje gukora konte yanyu kuri lichess.

Aho mushikira n'aha: %1$s. Murashobora guhinyanyura konte yanyu aha %2$s.

Munezegwe!""","""Mwahejeje gukora konte yanyu kuri lichess.<br /><br />Aho mushikira n&#39;aha: %1$s. Murashobora guhinyanyura konte yanyu aha %2$s.<br /><br />Munezegwe!"""))
m.put("emails:logInToLichess",new Simple("""Injira muri lichess.org, %s"""))
m.put("emails:common_orPaste",new Simple("""(Ufyonze ntibikunda? Tereka link muri navigateur!)"""))
m.put("emails:common_note",new Simple("""Ubu ni service email ijanye na konte yanyu %s."""))
m.put("emails:common_contact",new Escaped("""%s ni link ya page yogufashwa: https://lichess.org/contact
Iyo page ijanye n'ukumenyesha ingorane mwagize, nkakarorero nkogu publia kuri forum canke kurungikira ubutumwa abakozi ba lichess.""","""%s ni link ya page yogufashwa: https://lichess.org/contact<br />Iyo page ijanye n&#39;ukumenyesha ingorane mwagize, nkakarorero nkogu publia kuri forum canke kurungikira ubutumwa abakozi ba lichess."""))
    m
  }
}
