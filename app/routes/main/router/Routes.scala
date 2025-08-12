// @GENERATOR:play-routes-compiler
// @SOURCE:conf/routes

package router

import play.core.routing._

import play.api.mvc._



final class Routes(
  override val errorHandler: play.api.http.HttpErrorHandler, 
  // @LINE:4
  Lobby_55: controllers.Lobby,
  // @LINE:8
  Tv_17: controllers.Tv,
  // @LINE:12
  Account_8: controllers.Account,
  // @LINE:15
  Timeline_14: controllers.Timeline,
  // @LINE:19
  Search_43: controllers.Search,
  // @LINE:22
  Game_5: controllers.Game,
  // @LINE:33
  Main_16: controllers.Main,
  // @LINE:44
  Relation_62: controllers.Relation,
  // @LINE:56
  Insight_0: controllers.Insight,
  // @LINE:63
  UserTournament_47: controllers.UserTournament,
  // @LINE:66
  Ublog_4: controllers.Ublog,
  // @LINE:82
  User_20: controllers.User,
  // @LINE:102
  Dasher_21: controllers.Dasher,
  // @LINE:105
  Blog_37: controllers.Blog,
  // @LINE:123
  Opening_49: controllers.Opening,
  // @LINE:131
  Coordinate_3: controllers.Coordinate,
  // @LINE:136
  Puzzle_48: controllers.Puzzle,
  // @LINE:140
  Export_19: controllers.Export,
  // @LINE:171
  Storm_35: controllers.Storm,
  // @LINE:179
  Racer_45: controllers.Racer,
  // @LINE:188
  UserAnalysis_40: controllers.UserAnalysis,
  // @LINE:194
  Study_60: controllers.Study,
  // @LINE:231
  RelayTour_38: controllers.RelayTour,
  // @LINE:240
  RelayRound_54: controllers.RelayRound,
  // @LINE:253
  Learn_41: controllers.Learn,
  // @LINE:259
  Plan_42: controllers.Plan,
  // @LINE:274
  Practice_39: controllers.Practice,
  // @LINE:286
  Streamer_24: controllers.Streamer,
  // @LINE:300
  Round_31: controllers.Round,
  // @LINE:310
  Editor_9: controllers.Editor,
  // @LINE:316
  Analyse_25: controllers.Analyse,
  // @LINE:329
  Tournament_2: controllers.Tournament,
  // @LINE:357
  TournamentCrud_27: controllers.TournamentCrud,
  // @LINE:365
  Swiss_29: controllers.Swiss,
  // @LINE:383
  Simul_52: controllers.Simul,
  // @LINE:400
  Team_59: controllers.Team,
  // @LINE:453
  Fishnet_61: controllers.Fishnet,
  // @LINE:460
  Pref_1: controllers.Pref,
  // @LINE:465
  Setup_50: controllers.Setup,
  // @LINE:473
  Challenge_32: controllers.Challenge,
  // @LINE:482
  Notify_64: controllers.Notify,
  // @LINE:486
  Video_28: controllers.Video,
  // @LINE:492
  I18n_15: controllers.I18n,
  // @LINE:495
  Auth_12: controllers.Auth,
  // @LINE:521
  Mod_58: controllers.Mod,
  // @LINE:538
  GameMod_10: controllers.GameMod,
  // @LINE:571
  Irwin_46: controllers.Irwin,
  // @LINE:579
  ForumCateg_30: controllers.ForumCateg,
  // @LINE:580
  ForumPost_53: controllers.ForumPost,
  // @LINE:582
  ForumTopic_18: controllers.ForumTopic,
  // @LINE:595
  Msg_36: controllers.Msg,
  // @LINE:607
  Coach_56: controllers.Coach,
  // @LINE:620
  Importer_13: controllers.Importer,
  // @LINE:629
  appeal_Routes_0: appeal.Routes,
  // @LINE:630
  report_Routes_1: report.Routes,
  // @LINE:631
  clas_Routes_2: clas.Routes,
  // @LINE:637
  Api_63: controllers.Api,
  // @LINE:699
  BulkPairing_22: controllers.BulkPairing,
  // @LINE:718
  PlayApi_11: controllers.PlayApi,
  // @LINE:760
  Tutor_7: controllers.Tutor,
  // @LINE:770
  OAuth_57: controllers.OAuth,
  // @LINE:777
  OAuthToken_51: controllers.OAuthToken,
  // @LINE:785
  Event_26: controllers.Event,
  // @LINE:806
  Dev_33: controllers.Dev,
  // @LINE:813
  Push_23: controllers.Push,
  // @LINE:818
  Page_6: controllers.Page,
  // @LINE:837
  DgtCtrl_34: controllers.DgtCtrl,
  // @LINE:848
  ExternalAssets_44: controllers.ExternalAssets,
) extends GeneratedRouter {

  final val prefix: String = "/"
  def withPrefix(addPrefix: String): Routes = ???



  // @LINE:112
  private[this] val controllers_Blog_sitemapTxt0_route = Route("GET",
    PathPattern(List(StaticPart("blog.txt")))
  )


  // @LINE:482
  private[this] val controllers_Notify_recent1000_route = Route("GET",
    PathPattern(List(StaticPart("notify")))
  )

  // @LINE:483
  private[this] val controllers_Notify_clear1001_route = Route("POST",
    PathPattern(List(StaticPart("notify/clear")))
  )


  // @LINE:4
  private[this] val controllers_Lobby_home2000_route = Route("GET",
    PathPattern(List())
  )

  // @LINE:9
  private[this] val controllers_Lobby_homeLang2001_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false)))
  )

  // @LINE:30
  private[this] val controllers_Tv_indexLang2002_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/tv")))
  )

  // @LINE:116
  private[this] val controllers_Ublog_communityLang2003_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/blog/community")))
  )

  // @LINE:133
  private[this] val controllers_Coordinate_homeLang2004_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/training/coordinate")))
  )

  // @LINE:162
  private[this] val controllers_Puzzle_homeLang2005_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/training")))
  )

  // @LINE:163
  private[this] val controllers_Puzzle_themesLang2006_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/training/themes")))
  )

  // @LINE:164
  private[this] val controllers_Puzzle_showLang2007_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/training/"), DynamicPart("angleOrId", """[^/]+""",true)))
  )

  // @LINE:168
  private[this] val controllers_Puzzle_streakLang2008_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/streak")))
  )

  // @LINE:176
  private[this] val controllers_Storm_homeLang2009_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/storm")))
  )

  // @LINE:185
  private[this] val controllers_Racer_homeLang2010_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/racer")))
  )

  // @LINE:227
  private[this] val controllers_Study_homeLang2011_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/study")))
  )

  // @LINE:256
  private[this] val controllers_Learn_indexLang2012_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/learn")))
  )

  // @LINE:300
  private[this] val controllers_Round_watcher2013_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false)))
  )

  // @LINE:301
  private[this] val controllers_Round_watcher2014_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/"), DynamicPart("color", """white|black""",false)))
  )

  // @LINE:302
  private[this] val controllers_Round_player2015_route = Route("GET",
    PathPattern(List(DynamicPart("fullId", """\w{12}""",false)))
  )

  // @LINE:303
  private[this] val controllers_Round_sides2016_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/"), DynamicPart("color", """white|black""",false), StaticPart("/sides")))
  )

  // @LINE:304
  private[this] val controllers_Round_continue2017_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/continue/"), DynamicPart("mode", """[^/]+""",true)))
  )

  // @LINE:305
  private[this] val controllers_Round_readNote2018_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/note")))
  )

  // @LINE:306
  private[this] val controllers_Round_writeNote2019_route = Route("POST",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/note")))
  )

  // @LINE:307
  private[this] val controllers_Round_mini2020_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/mini")))
  )

  // @LINE:308
  private[this] val controllers_Round_mini2021_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/"), DynamicPart("color", """white|black""",false), StaticPart("/mini")))
  )

  // @LINE:309
  private[this] val controllers_Round_miniFullId2022_route = Route("GET",
    PathPattern(List(DynamicPart("fullId", """\w{12}""",false), StaticPart("/mini")))
  )

  // @LINE:310
  private[this] val controllers_Editor_game2023_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:311
  private[this] val controllers_UserAnalysis_game2024_route = Route("GET",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/"), DynamicPart("color", """white|black""",false), StaticPart("/analysis")))
  )

  // @LINE:312
  private[this] val controllers_UserAnalysis_forecasts2025_route = Route("POST",
    PathPattern(List(DynamicPart("fullId", """\w{12}""",false), StaticPart("/forecasts")))
  )

  // @LINE:313
  private[this] val controllers_UserAnalysis_forecastsOnMyTurn2026_route = Route("POST",
    PathPattern(List(DynamicPart("fullId", """\w{12}""",false), StaticPart("/forecasts/"), DynamicPart("uci", """[^/]+""",true)))
  )

  // @LINE:314
  private[this] val controllers_Round_resign2027_route = Route("POST",
    PathPattern(List(DynamicPart("fullId", """\w{12}""",false), StaticPart("/resign")))
  )

  // @LINE:322
  private[this] val controllers_Game_delete2028_route = Route("POST",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/delete")))
  )

  // @LINE:354
  private[this] val controllers_Tournament_homeLang2029_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/tournament")))
  )

  // @LINE:380
  private[this] val controllers_Swiss_homeLang2030_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/swiss")))
  )

  // @LINE:397
  private[this] val controllers_Simul_homeLang2031_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/simul")))
  )

  // @LINE:442
  private[this] val controllers_Analyse_requestAnalysis2032_route = Route("POST",
    PathPattern(List(DynamicPart("gameId", """\w{8}""",false), StaticPart("/request-analysis")))
  )

  // @LINE:497
  private[this] val controllers_Auth_loginLang2033_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/login")))
  )

  // @LINE:502
  private[this] val controllers_Auth_signupLang2034_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/signup")))
  )

  // @LINE:617
  private[this] val controllers_Coach_homeLang2035_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/coach")))
  )

  // @LINE:797
  private[this] val controllers_Main_mobileLang2036_route = Route("GET",
    PathPattern(List(DynamicPart("lang", """\w\w""",false), StaticPart("/mobile")))
  )

  // @LINE:819
  private[this] val controllers_Page_menuBookmark2037_route = Route("GET",
    PathPattern(List(DynamicPart("bookmark", """privacy|thanks|about|ads|changelog|nft""",false)))
  )

  // @LINE:853
  private[this] val controllers_User_redirect2038_route = Route("GET",
    PathPattern(List(DynamicPart("username", """[\w-]{2,30}""",false)))
  )


  // @LINE:71
  private[this] val controllers_Ublog_create3000_route = Route("POST",
    PathPattern(List(StaticPart("ublog/new")))
  )

  // @LINE:72
  private[this] val controllers_Ublog_discuss3001_route = Route("GET",
    PathPattern(List(StaticPart("ublog/"), DynamicPart("id", """\w{8}""",false), StaticPart("/discuss")))
  )

  // @LINE:73
  private[this] val controllers_Ublog_redirect3002_route = Route("GET",
    PathPattern(List(StaticPart("ublog/"), DynamicPart("id", """\w{8}""",false), StaticPart("/redirect")))
  )

  // @LINE:74
  private[this] val controllers_Ublog_edit3003_route = Route("GET",
    PathPattern(List(StaticPart("ublog/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:75
  private[this] val controllers_Ublog_update3004_route = Route("POST",
    PathPattern(List(StaticPart("ublog/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:76
  private[this] val controllers_Ublog_delete3005_route = Route("POST",
    PathPattern(List(StaticPart("ublog/"), DynamicPart("id", """\w{8}""",false), StaticPart("/del")))
  )

  // @LINE:77
  private[this] val controllers_Ublog_like3006_route = Route("POST",
    PathPattern(List(StaticPart("ublog/"), DynamicPart("id", """\w{8}""",false), StaticPart("/like")))
  )

  // @LINE:78
  private[this] val controllers_Ublog_setTier3007_route = Route("POST",
    PathPattern(List(StaticPart("ublog/"), DynamicPart("blogId", """[^/]+""",true), StaticPart("/tier")))
  )


  // @LINE:473
  private[this] val controllers_Challenge_all4000_route = Route("GET",
    PathPattern(List(StaticPart("challenge")))
  )

  // @LINE:474
  private[this] val controllers_Challenge_show4001_route = Route("GET",
    PathPattern(List(StaticPart("challenge/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:475
  private[this] val controllers_Challenge_accept4002_route = Route("POST",
    PathPattern(List(StaticPart("challenge/"), DynamicPart("id", """\w{8}""",false), StaticPart("/accept")))
  )

  // @LINE:476
  private[this] val controllers_Challenge_decline4003_route = Route("POST",
    PathPattern(List(StaticPart("challenge/"), DynamicPart("id", """\w{8}""",false), StaticPart("/decline")))
  )

  // @LINE:477
  private[this] val controllers_Challenge_cancel4004_route = Route("POST",
    PathPattern(List(StaticPart("challenge/"), DynamicPart("id", """\w{8}""",false), StaticPart("/cancel")))
  )

  // @LINE:478
  private[this] val controllers_Challenge_toFriend4005_route = Route("POST",
    PathPattern(List(StaticPart("challenge/"), DynamicPart("id", """\w{8}""",false), StaticPart("/to-friend")))
  )

  // @LINE:479
  private[this] val controllers_Challenge_offerRematchForGame4006_route = Route("POST",
    PathPattern(List(StaticPart("challenge/rematch-of/"), DynamicPart("id", """\w{8}""",false)))
  )


  // @LINE:498
  private[this] val controllers_Auth_logoutGet5000_route = Route("GET",
    PathPattern(List(StaticPart("logout")))
  )

  // @LINE:499
  private[this] val controllers_Auth_logout5001_route = Route("POST",
    PathPattern(List(StaticPart("logout")))
  )


  // @LINE:571
  private[this] val controllers_Irwin_dashboard6000_route = Route("GET",
    PathPattern(List(StaticPart("irwin")))
  )

  // @LINE:572
  private[this] val controllers_Irwin_saveReport6001_route = Route("POST",
    PathPattern(List(StaticPart("irwin/report")))
  )


  // @LINE:822
  private[this] val controllers_Page_source7000_route = Route("GET",
    PathPattern(List(StaticPart("source")))
  )


  // @LINE:847
  private[this] val controllers_Main_devAsset8000_route = Route("GET",
    PathPattern(List(StaticPart("assets/_"), DynamicPart("v", """\w{6}""",false), StaticPart("/"), DynamicPart("file", """.+""",false)))
  )

  // @LINE:848
  private[this] val controllers_ExternalAssets_at8001_route = Route("GET",
    PathPattern(List(StaticPart("assets/"), DynamicPart("file", """.+""",false)))
  )


  // @LINE:253
  private[this] val controllers_Learn_index9000_route = Route("GET",
    PathPattern(List(StaticPart("learn")))
  )

  // @LINE:254
  private[this] val controllers_Learn_score9001_route = Route("POST",
    PathPattern(List(StaticPart("learn/score")))
  )

  // @LINE:255
  private[this] val controllers_Learn_reset9002_route = Route("POST",
    PathPattern(List(StaticPart("learn/reset")))
  )


  // @LINE:625
  private[this] val controllers_Editor_data10000_route = Route("GET",
    PathPattern(List(StaticPart("editor.json")))
  )


  // @LINE:576
  private[this] val controllers_Irwin_kaladin11000_route = Route("GET",
    PathPattern(List(StaticPart("kaladin")))
  )


  // @LINE:521
  private[this] val controllers_Mod_alt12000_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/alt/"), DynamicPart("v", """[^/]+""",true)))
  )

  // @LINE:522
  private[this] val controllers_Mod_engine12001_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/engine/"), DynamicPart("v", """[^/]+""",true)))
  )

  // @LINE:523
  private[this] val controllers_Mod_booster12002_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/booster/"), DynamicPart("v", """[^/]+""",true)))
  )

  // @LINE:524
  private[this] val controllers_Mod_troll12003_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/troll/"), DynamicPart("v", """[^/]+""",true)))
  )

  // @LINE:525
  private[this] val controllers_Mod_deletePmsAndChats12004_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/delete-pms-and-chats")))
  )

  // @LINE:526
  private[this] val controllers_Mod_warn12005_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/warn")))
  )

  // @LINE:527
  private[this] val controllers_Mod_kid12006_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/kid")))
  )

  // @LINE:528
  private[this] val controllers_Mod_disableTwoFactor12007_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/disable-2fa")))
  )

  // @LINE:529
  private[this] val controllers_Mod_closeAccount12008_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/close")))
  )

  // @LINE:530
  private[this] val controllers_Mod_reopenAccount12009_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/reopen")))
  )

  // @LINE:531
  private[this] val controllers_Mod_setTitle12010_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/title")))
  )

  // @LINE:532
  private[this] val controllers_Mod_spontaneousInquiry12011_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/inquiry")))
  )

  // @LINE:533
  private[this] val controllers_Mod_communicationPublic12012_route = Route("GET",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/communication")))
  )

  // @LINE:534
  private[this] val controllers_Mod_communicationPrivate12013_route = Route("GET",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/communication/private")))
  )

  // @LINE:535
  private[this] val controllers_Mod_rankban12014_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/rankban/"), DynamicPart("v", """[^/]+""",true)))
  )

  // @LINE:536
  private[this] val controllers_Mod_reportban12015_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/reportban/"), DynamicPart("v", """[^/]+""",true)))
  )

  // @LINE:537
  private[this] val controllers_Mod_impersonate12016_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/impersonate")))
  )

  // @LINE:538
  private[this] val controllers_GameMod_index12017_route = Route("GET",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/games")))
  )

  // @LINE:539
  private[this] val controllers_GameMod_post12018_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/games")))
  )

  // @LINE:540
  private[this] val controllers_Mod_table12019_route = Route("GET",
    PathPattern(List(StaticPart("mod/table")))
  )

  // @LINE:541
  private[this] val controllers_Mod_log12020_route = Route("GET",
    PathPattern(List(StaticPart("mod/log")))
  )

  // @LINE:542
  private[this] val controllers_Mod_refreshUserAssess12021_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/refreshUserAssess")))
  )

  // @LINE:543
  private[this] val controllers_Mod_setEmail12022_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/email")))
  )

  // @LINE:544
  private[this] val controllers_Mod_inquiryToZulip12023_route = Route("POST",
    PathPattern(List(StaticPart("mod/inquiry-to-zulip")))
  )

  // @LINE:545
  private[this] val controllers_Mod_createNameCloseVote12024_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/create-name-close-vote")))
  )

  // @LINE:546
  private[this] val controllers_Mod_askUsertableCheck12025_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/ask-usertable-check")))
  )

  // @LINE:547
  private[this] val controllers_Mod_gamify12026_route = Route("GET",
    PathPattern(List(StaticPart("mod/leaderboard")))
  )

  // @LINE:548
  private[this] val controllers_Mod_gamifyPeriod12027_route = Route("GET",
    PathPattern(List(StaticPart("mod/leaderboard/"), DynamicPart("period", """[^/]+""",true)))
  )

  // @LINE:549
  private[this] val controllers_Mod_activity12028_route = Route("GET",
    PathPattern(List(StaticPart("mod/activity")))
  )

  // @LINE:550
  private[this] val controllers_Mod_activityOf12029_route = Route("GET",
    PathPattern(List(StaticPart("mod/activity/"), DynamicPart("who", """[^/]+""",true), StaticPart("/"), DynamicPart("period", """[^/]+""",true)))
  )

  // @LINE:551
  private[this] val controllers_Mod_queues12030_route = Route("GET",
    PathPattern(List(StaticPart("mod/queues/"), DynamicPart("period", """[^/]+""",true)))
  )

  // @LINE:552
  private[this] val controllers_Mod_search12031_route = Route("GET",
    PathPattern(List(StaticPart("mod/search")))
  )

  // @LINE:553
  private[this] val controllers_Mod_chatUser12032_route = Route("GET",
    PathPattern(List(StaticPart("mod/chat-user/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:554
  private[this] val controllers_Mod_permissions12033_route = Route("GET",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/permissions")))
  )

  // @LINE:555
  private[this] val controllers_Mod_savePermissions12034_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/permissions")))
  )

  // @LINE:556
  private[this] val controllers_Mod_gdprErase12035_route = Route("POST",
    PathPattern(List(StaticPart("mod/"), DynamicPart("username", """[^/]+""",true), StaticPart("/gdpr-erase")))
  )

  // @LINE:557
  private[this] val controllers_Mod_publicChat12036_route = Route("GET",
    PathPattern(List(StaticPart("mod/public-chat")))
  )

  // @LINE:558
  private[this] val controllers_Mod_publicChatTimeout12037_route = Route("POST",
    PathPattern(List(StaticPart("mod/public-chat/timeout")))
  )

  // @LINE:559
  private[this] val controllers_Mod_emailConfirm12038_route = Route("GET",
    PathPattern(List(StaticPart("mod/email-confirm")))
  )

  // @LINE:560
  private[this] val controllers_Mod_chatPanic12039_route = Route("GET",
    PathPattern(List(StaticPart("mod/chat-panic")))
  )

  // @LINE:561
  private[this] val controllers_Mod_chatPanicPost12040_route = Route("POST",
    PathPattern(List(StaticPart("mod/chat-panic")))
  )

  // @LINE:562
  private[this] val controllers_Mod_print12041_route = Route("GET",
    PathPattern(List(StaticPart("mod/print/"), DynamicPart("fh", """[^/]+""",true)))
  )

  // @LINE:563
  private[this] val controllers_Mod_printBan12042_route = Route("POST",
    PathPattern(List(StaticPart("mod/print/ban/"), DynamicPart("v", """[^/]+""",true), StaticPart("/"), DynamicPart("fh", """[^/]+""",true)))
  )

  // @LINE:564
  private[this] val controllers_Mod_singleIp12043_route = Route("GET",
    PathPattern(List(StaticPart("mod/ip/"), DynamicPart("ip", """[^/]+""",true)))
  )

  // @LINE:565
  private[this] val controllers_Mod_singleIpBan12044_route = Route("POST",
    PathPattern(List(StaticPart("mod/ip/ban/"), DynamicPart("v", """[^/]+""",true), StaticPart("/"), DynamicPart("ip", """[^/]+""",true)))
  )

  // @LINE:566
  private[this] val controllers_Mod_presets12045_route = Route("GET",
    PathPattern(List(StaticPart("mod/presets/"), DynamicPart("group", """[^/]+""",true)))
  )

  // @LINE:567
  private[this] val controllers_Mod_presetsUpdate12046_route = Route("POST",
    PathPattern(List(StaticPart("mod/presets/"), DynamicPart("group", """[^/]+""",true)))
  )


  // @LINE:620
  private[this] val controllers_Importer_importGame13000_route = Route("GET",
    PathPattern(List(StaticPart("paste")))
  )


  // @LINE:511
  private[this] val controllers_Auth_setFingerPrint14000_route = Route("POST",
    PathPattern(List(StaticPart("auth/set-fp/"), DynamicPart("fp", """[^/]+""",true), StaticPart("/"), DynamicPart("ms", """[^/]+""",true)))
  )

  // @LINE:512
  private[this] val controllers_Auth_makeLoginToken14001_route = Route("POST",
    PathPattern(List(StaticPart("auth/token")))
  )

  // @LINE:513
  private[this] val controllers_Auth_loginWithToken14002_route = Route("GET",
    PathPattern(List(StaticPart("auth/token/"), DynamicPart("token", """[^/]+""",true)))
  )

  // @LINE:514
  private[this] val controllers_Auth_loginWithTokenPost14003_route = Route("POST",
    PathPattern(List(StaticPart("auth/token/"), DynamicPart("token", """[^/]+""",true)))
  )

  // @LINE:515
  private[this] val controllers_Auth_magicLink14004_route = Route("GET",
    PathPattern(List(StaticPart("auth/magic-link")))
  )

  // @LINE:516
  private[this] val controllers_Auth_magicLinkApply14005_route = Route("POST",
    PathPattern(List(StaticPart("auth/magic-link/send")))
  )

  // @LINE:517
  private[this] val controllers_Auth_magicLinkSent14006_route = Route("GET",
    PathPattern(List(StaticPart("auth/magic-link/sent/"), DynamicPart("email", """[^/]+""",true)))
  )

  // @LINE:518
  private[this] val controllers_Auth_magicLinkLogin14007_route = Route("GET",
    PathPattern(List(StaticPart("auth/magic-link/login/"), DynamicPart("token", """[^/]+""",true)))
  )


  // @LINE:595
  private[this] val controllers_Msg_compatCreate15000_route = Route("POST",
    PathPattern(List(StaticPart("inbox/new")))
  )

  // @LINE:597
  private[this] val controllers_Msg_home15001_route = Route("GET",
    PathPattern(List(StaticPart("inbox")))
  )

  // @LINE:598
  private[this] val controllers_Msg_search15002_route = Route("GET",
    PathPattern(List(StaticPart("inbox/search")))
  )

  // @LINE:599
  private[this] val controllers_Msg_unreadCount15003_route = Route("GET",
    PathPattern(List(StaticPart("inbox/unread-count")))
  )

  // @LINE:600
  private[this] val controllers_Msg_convo15004_route = Route("GET",
    PathPattern(List(StaticPart("inbox/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:601
  private[this] val controllers_Msg_convoDelete15005_route = Route("DELETE",
    PathPattern(List(StaticPart("inbox/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:603
  private[this] val controllers_Msg_apiPost15006_route = Route("POST",
    PathPattern(List(StaticPart("inbox/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:604
  private[this] val controllers_Msg_convoDelete15007_route = Route("POST",
    PathPattern(List(StaticPart("inbox/"), DynamicPart("username", """[^/]+""",true), StaticPart("/delete")))
  )


  // @LINE:821
  private[this] val controllers_Main_faq16000_route = Route("GET",
    PathPattern(List(StaticPart("faq")))
  )


  // @LINE:785
  private[this] val controllers_Event_show17000_route = Route("GET",
    PathPattern(List(StaticPart("event/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:786
  private[this] val controllers_Event_manager17001_route = Route("GET",
    PathPattern(List(StaticPart("event/manager")))
  )

  // @LINE:787
  private[this] val controllers_Event_edit17002_route = Route("GET",
    PathPattern(List(StaticPart("event/manager/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:788
  private[this] val controllers_Event_update17003_route = Route("POST",
    PathPattern(List(StaticPart("event/manager/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:789
  private[this] val controllers_Event_cloneE17004_route = Route("GET",
    PathPattern(List(StaticPart("event/manager/clone/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:790
  private[this] val controllers_Event_form17005_route = Route("GET",
    PathPattern(List(StaticPart("event/manager/new")))
  )

  // @LINE:791
  private[this] val controllers_Event_create17006_route = Route("POST",
    PathPattern(List(StaticPart("event/manager")))
  )


  // @LINE:801
  private[this] val controllers_Main_verifyTitle18000_route = Route("GET",
    PathPattern(List(StaticPart("verify-title")))
  )


  // @LINE:167
  private[this] val controllers_Puzzle_streak19000_route = Route("GET",
    PathPattern(List(StaticPart("streak")))
  )


  // @LINE:171
  private[this] val controllers_Storm_home20000_route = Route("GET",
    PathPattern(List(StaticPart("storm")))
  )

  // @LINE:172
  private[this] val controllers_Storm_record20001_route = Route("POST",
    PathPattern(List(StaticPart("storm")))
  )

  // @LINE:173
  private[this] val controllers_Storm_dashboard20002_route = Route("GET",
    PathPattern(List(StaticPart("storm/dashboard")))
  )

  // @LINE:174
  private[this] val controllers_Storm_dashboardOf20003_route = Route("GET",
    PathPattern(List(StaticPart("storm/dashboard/"), DynamicPart("username", """[^/]+""",true)))
  )


  // @LINE:271
  private[this] val controllers_Plan_features21000_route = Route("GET",
    PathPattern(List(StaticPart("features")))
  )


  // @LINE:286
  private[this] val controllers_Streamer_index22000_route = Route("GET",
    PathPattern(List(StaticPart("streamer")))
  )

  // @LINE:289
  private[this] val controllers_Main_movedPermanently22001_route = Route("GET",
    PathPattern(List(StaticPart("streamer/live")))
  )

  // @LINE:290
  private[this] val controllers_Streamer_edit22002_route = Route("GET",
    PathPattern(List(StaticPart("streamer/edit")))
  )

  // @LINE:291
  private[this] val controllers_Streamer_create22003_route = Route("POST",
    PathPattern(List(StaticPart("streamer/new")))
  )

  // @LINE:292
  private[this] val controllers_Streamer_editApply22004_route = Route("POST",
    PathPattern(List(StaticPart("streamer/edit")))
  )

  // @LINE:293
  private[this] val controllers_Streamer_approvalRequest22005_route = Route("POST",
    PathPattern(List(StaticPart("streamer/approval/request")))
  )

  // @LINE:294
  private[this] val controllers_Streamer_picture22006_route = Route("GET",
    PathPattern(List(StaticPart("streamer/picture/edit")))
  )

  // @LINE:296
  private[this] val controllers_Streamer_show22007_route = Route("GET",
    PathPattern(List(StaticPart("streamer/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:297
  private[this] val controllers_Streamer_redirect22008_route = Route("GET",
    PathPattern(List(StaticPart("streamer/"), DynamicPart("username", """[^/]+""",true), StaticPart("/redirect")))
  )


  // @LINE:825
  private[this] val controllers_Page_loneBookmark23000_route = Route("GET",
    PathPattern(List(StaticPart("page/"), DynamicPart("bookmark", """[^/]+""",true)))
  )


  // @LINE:837
  private[this] val controllers_DgtCtrl_index24000_route = Route("GET",
    PathPattern(List(StaticPart("dgt")))
  )

  // @LINE:838
  private[this] val controllers_DgtCtrl_play24001_route = Route("GET",
    PathPattern(List(StaticPart("dgt/play")))
  )

  // @LINE:839
  private[this] val controllers_DgtCtrl_config24002_route = Route("GET",
    PathPattern(List(StaticPart("dgt/config")))
  )

  // @LINE:840
  private[this] val controllers_DgtCtrl_generateToken24003_route = Route("POST",
    PathPattern(List(StaticPart("dgt/config/token")))
  )


  // @LINE:798
  private[this] val controllers_Main_lag25000_route = Route("GET",
    PathPattern(List(StaticPart("lag")))
  )


  // @LINE:634
  private[this] val controllers_User_ratingDistribution26000_route = Route("GET",
    PathPattern(List(StaticPart("stat/rating/distribution/"), DynamicPart("perf", """[^/]+""",true)))
  )


  // @LINE:815
  private[this] val controllers_Push_webSubscribe27000_route = Route("POST",
    PathPattern(List(StaticPart("push/subscribe")))
  )


  // @LINE:44
  private[this] val controllers_Relation_follow28000_route = Route("POST",
    PathPattern(List(StaticPart("rel/follow/"), DynamicPart("userId", """[^/]+""",true)))
  )

  // @LINE:45
  private[this] val controllers_Relation_unfollow28001_route = Route("POST",
    PathPattern(List(StaticPart("rel/unfollow/"), DynamicPart("userId", """[^/]+""",true)))
  )

  // @LINE:49
  private[this] val controllers_Relation_block28002_route = Route("POST",
    PathPattern(List(StaticPart("rel/block/"), DynamicPart("userId", """[^/]+""",true)))
  )

  // @LINE:50
  private[this] val controllers_Relation_unblock28003_route = Route("POST",
    PathPattern(List(StaticPart("rel/unblock/"), DynamicPart("userId", """[^/]+""",true)))
  )

  // @LINE:53
  private[this] val controllers_Relation_blocks28004_route = Route("GET",
    PathPattern(List(StaticPart("rel/blocks")))
  )


  // @LINE:802
  private[this] val controllers_Main_instantChess29000_route = Route("GET",
    PathPattern(List(StaticPart("InstantChess.com")))
  )


  // @LINE:823
  private[this] val controllers_Main_legacyQaQuestion30000_route = Route("GET",
    PathPattern(List(StaticPart("qa/"), DynamicPart("id", """[^/]+""",true), StaticPart("/"), DynamicPart("slug", """[^/]+""",true)))
  )


  // @LINE:794
  private[this] val controllers_Main_captchaCheck31000_route = Route("GET",
    PathPattern(List(StaticPart("captcha/"), DynamicPart("id", """\w{8}""",false)))
  )


  // @LINE:56
  private[this] val controllers_Insight_refresh32000_route = Route("POST",
    PathPattern(List(StaticPart("insights/refresh/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:57
  private[this] val controllers_Insight_json32001_route = Route("POST",
    PathPattern(List(StaticPart("insights/data/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:58
  private[this] val controllers_Insight_index32002_route = Route("GET",
    PathPattern(List(StaticPart("insights/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:59
  private[this] val controllers_Insight_path32003_route = Route("GET",
    PathPattern(List(StaticPart("insights/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("metric", """[^/]+""",true), StaticPart("/"), DynamicPart("dimension", """[^/]+""",true)))
  )

  // @LINE:60
  private[this] val controllers_Insight_path32004_route = Route("GET",
    PathPattern(List(StaticPart("insights/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("metric", """[^/]+""",true), StaticPart("/"), DynamicPart("dimension", """[^/]+""",true), StaticPart("/"), DynamicPart("filters", """.+""",false)))
  )


  // @LINE:131
  private[this] val controllers_Coordinate_home33000_route = Route("GET",
    PathPattern(List(StaticPart("training/coordinate")))
  )

  // @LINE:132
  private[this] val controllers_Coordinate_score33001_route = Route("POST",
    PathPattern(List(StaticPart("training/coordinate/score")))
  )

  // @LINE:136
  private[this] val controllers_Puzzle_home33002_route = Route("GET",
    PathPattern(List(StaticPart("training")))
  )

  // @LINE:137
  private[this] val controllers_Puzzle_daily33003_route = Route("GET",
    PathPattern(List(StaticPart("training/daily")))
  )

  // @LINE:138
  private[this] val controllers_Puzzle_frame33004_route = Route("GET",
    PathPattern(List(StaticPart("training/frame")))
  )

  // @LINE:139
  private[this] val controllers_Puzzle_help33005_route = Route("GET",
    PathPattern(List(StaticPart("training/help")))
  )

  // @LINE:140
  private[this] val controllers_Export_puzzleThumbnail33006_route = Route("GET",
    PathPattern(List(StaticPart("training/export/gif/thumbnail/"), DynamicPart("id", """[^/]+""",true), StaticPart(".gif")))
  )

  // @LINE:141
  private[this] val controllers_Puzzle_themes33007_route = Route("GET",
    PathPattern(List(StaticPart("training/themes")))
  )

  // @LINE:142
  private[this] val controllers_Puzzle_openings33008_route = Route("GET",
    PathPattern(List(StaticPart("training/openings")))
  )

  // @LINE:143
  private[this] val controllers_Puzzle_ofPlayer33009_route = Route("GET",
    PathPattern(List(StaticPart("training/of-player")))
  )

  // @LINE:144
  private[this] val controllers_Puzzle_dashboard33010_route = Route("GET",
    PathPattern(List(StaticPart("training/dashboard/"), DynamicPart("days", """\d+""",false)))
  )

  // @LINE:145
  private[this] val controllers_Puzzle_dashboard33011_route = Route("GET",
    PathPattern(List(StaticPart("training/dashboard/"), DynamicPart("days", """\d+""",false), StaticPart("/"), DynamicPart("path", """[^/]+""",true)))
  )

  // @LINE:146
  private[this] val controllers_Puzzle_replay33012_route = Route("GET",
    PathPattern(List(StaticPart("training/replay/"), DynamicPart("days", """\d+""",false), StaticPart("/"), DynamicPart("theme", """[^/]+""",true)))
  )

  // @LINE:147
  private[this] val controllers_Puzzle_history33013_route = Route("GET",
    PathPattern(List(StaticPart("training/history")))
  )

  // @LINE:148
  private[this] val controllers_Puzzle_mobileHistory33014_route = Route("GET",
    PathPattern(List(StaticPart("training/mobile/history")))
  )

  // @LINE:149
  private[this] val controllers_Puzzle_mobileBcBatchSelect33015_route = Route("GET",
    PathPattern(List(StaticPart("training/batch")))
  )

  // @LINE:150
  private[this] val controllers_Puzzle_mobileBcBatchSolve33016_route = Route("POST",
    PathPattern(List(StaticPart("training/batch")))
  )

  // @LINE:151
  private[this] val controllers_Puzzle_mobileBcNew33017_route = Route("GET",
    PathPattern(List(StaticPart("training/new")))
  )

  // @LINE:152
  private[this] val controllers_Puzzle_mobileBcLoad33018_route = Route("GET",
    PathPattern(List(StaticPart("training/"), DynamicPart("numericalId", """\d{6,}""",false), StaticPart("/load")))
  )

  // @LINE:153
  private[this] val controllers_Puzzle_mobileBcVote33019_route = Route("POST",
    PathPattern(List(StaticPart("training/"), DynamicPart("numericalId", """\d{6,}""",false), StaticPart("/vote")))
  )

  // @LINE:154
  private[this] val controllers_Puzzle_show33020_route = Route("GET",
    PathPattern(List(StaticPart("training/"), DynamicPart("angleOrId", """[^/]+""",true)))
  )

  // @LINE:155
  private[this] val controllers_Puzzle_angleAndColor33021_route = Route("GET",
    PathPattern(List(StaticPart("training/"), DynamicPart("angle", """[^/]+""",true), StaticPart("/"), DynamicPart("color", """white|black|random""",false)))
  )

  // @LINE:156
  private[this] val controllers_Puzzle_showWithAngle33022_route = Route("GET",
    PathPattern(List(StaticPart("training/"), DynamicPart("angle", """[^/]+""",true), StaticPart("/"), DynamicPart("id", """\w{5}""",false)))
  )

  // @LINE:157
  private[this] val controllers_Puzzle_mobileBcRound33023_route = Route("POST",
    PathPattern(List(StaticPart("training/"), DynamicPart("numericalId", """\d{6,}""",false), StaticPart("/round2")))
  )

  // @LINE:158
  private[this] val controllers_Puzzle_vote33024_route = Route("POST",
    PathPattern(List(StaticPart("training/"), DynamicPart("id", """\w{5}""",false), StaticPart("/vote")))
  )

  // @LINE:159
  private[this] val controllers_Puzzle_voteTheme33025_route = Route("POST",
    PathPattern(List(StaticPart("training/"), DynamicPart("id", """\w{5}""",false), StaticPart("/vote/"), DynamicPart("theme", """[^/]+""",true)))
  )

  // @LINE:160
  private[this] val controllers_Puzzle_complete33026_route = Route("POST",
    PathPattern(List(StaticPart("training/complete/"), DynamicPart("theme", """[^/]+""",true), StaticPart("/"), DynamicPart("id", """\w{5}""",false)))
  )

  // @LINE:161
  private[this] val controllers_Puzzle_setDifficulty33027_route = Route("POST",
    PathPattern(List(StaticPart("training/difficulty/"), DynamicPart("theme", """[^/]+""",true)))
  )


  // @LINE:803
  private[this] val controllers_Main_dailyPuzzleSlackApp34000_route = Route("GET",
    PathPattern(List(StaticPart("daily-puzzle-slack")))
  )


  // @LINE:383
  private[this] val controllers_Simul_home35000_route = Route("GET",
    PathPattern(List(StaticPart("simul")))
  )

  // @LINE:384
  private[this] val controllers_Simul_form35001_route = Route("GET",
    PathPattern(List(StaticPart("simul/new")))
  )

  // @LINE:385
  private[this] val controllers_Simul_create35002_route = Route("POST",
    PathPattern(List(StaticPart("simul/new")))
  )

  // @LINE:386
  private[this] val controllers_Simul_homeReload35003_route = Route("GET",
    PathPattern(List(StaticPart("simul/reload")))
  )

  // @LINE:387
  private[this] val controllers_Simul_show35004_route = Route("GET",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:388
  private[this] val controllers_Simul_edit35005_route = Route("GET",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:389
  private[this] val controllers_Simul_update35006_route = Route("POST",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:390
  private[this] val controllers_Simul_hostPing35007_route = Route("POST",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/host-ping")))
  )

  // @LINE:391
  private[this] val controllers_Simul_accept35008_route = Route("POST",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/accept/"), DynamicPart("user", """[^/]+""",true)))
  )

  // @LINE:392
  private[this] val controllers_Simul_reject35009_route = Route("POST",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/reject/"), DynamicPart("user", """[^/]+""",true)))
  )

  // @LINE:393
  private[this] val controllers_Simul_start35010_route = Route("POST",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/start")))
  )

  // @LINE:394
  private[this] val controllers_Simul_abort35011_route = Route("POST",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/abort")))
  )

  // @LINE:395
  private[this] val controllers_Simul_join35012_route = Route("POST",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/join/"), DynamicPart("variant", """[^/]+""",true)))
  )

  // @LINE:396
  private[this] val controllers_Simul_withdraw35013_route = Route("POST",
    PathPattern(List(StaticPart("simul/"), DynamicPart("id", """\w{8}""",false), StaticPart("/withdraw")))
  )


  // @LINE:828
  private[this] val controllers_Page_variantHome36000_route = Route("GET",
    PathPattern(List(StaticPart("variant")))
  )

  // @LINE:829
  private[this] val controllers_Page_variant36001_route = Route("GET",
    PathPattern(List(StaticPart("variant/"), DynamicPart("key", """[^/]+""",true)))
  )


  // @LINE:8
  private[this] val controllers_Tv_index37000_route = Route("GET",
    PathPattern(List(StaticPart("tv")))
  )

  // @LINE:31
  private[this] val controllers_Tv_frame37001_route = Route("GET",
    PathPattern(List(StaticPart("tv/frame")))
  )

  // @LINE:32
  private[this] val controllers_Tv_feed37002_route = Route("GET",
    PathPattern(List(StaticPart("tv/feed")))
  )

  // @LINE:33
  private[this] val controllers_Main_movedPermanently37003_route = Route("GET",
    PathPattern(List(StaticPart("tv/channels")))
  )

  // @LINE:34
  private[this] val controllers_Tv_onChannel37004_route = Route("GET",
    PathPattern(List(StaticPart("tv/"), DynamicPart("chanKey", """[^/]+""",true)))
  )

  // @LINE:35
  private[this] val controllers_Tv_sides37005_route = Route("GET",
    PathPattern(List(StaticPart("tv/"), DynamicPart("gameId", """\w{8}""",false), StaticPart("/"), DynamicPart("color", """white|black""",false), StaticPart("/sides")))
  )


  // @LINE:629
  private[this] val prefixed_appeal_Routes_0_38000 = Include(appeal_Routes_0)


  // @LINE:329
  private[this] val controllers_Tournament_home39000_route = Route("GET",
    PathPattern(List(StaticPart("tournament")))
  )

  // @LINE:330
  private[this] val controllers_Tournament_featured39001_route = Route("GET",
    PathPattern(List(StaticPart("tournament/featured")))
  )

  // @LINE:331
  private[this] val controllers_Tournament_form39002_route = Route("GET",
    PathPattern(List(StaticPart("tournament/new")))
  )

  // @LINE:332
  private[this] val controllers_Tournament_create39003_route = Route("POST",
    PathPattern(List(StaticPart("tournament/new")))
  )

  // @LINE:333
  private[this] val controllers_Tournament_teamBattleForm39004_route = Route("GET",
    PathPattern(List(StaticPart("tournament/team-battle/new/"), DynamicPart("teamId", """[^/]+""",true)))
  )

  // @LINE:334
  private[this] val controllers_Tournament_teamBattleEdit39005_route = Route("GET",
    PathPattern(List(StaticPart("tournament/team-battle/edit/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:335
  private[this] val controllers_Tournament_teamBattleUpdate39006_route = Route("POST",
    PathPattern(List(StaticPart("tournament/team-battle/edit/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:336
  private[this] val controllers_Tournament_calendar39007_route = Route("GET",
    PathPattern(List(StaticPart("tournament/calendar")))
  )

  // @LINE:337
  private[this] val controllers_Tournament_history39008_route = Route("GET",
    PathPattern(List(StaticPart("tournament/history")))
  )

  // @LINE:338
  private[this] val controllers_Tournament_history39009_route = Route("GET",
    PathPattern(List(StaticPart("tournament/history/"), DynamicPart("freq", """[^/]+""",true)))
  )

  // @LINE:339
  private[this] val controllers_Tournament_show39010_route = Route("GET",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:340
  private[this] val controllers_Tournament_standing39011_route = Route("GET",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/standing/"), DynamicPart("page", """[^/]+""",true)))
  )

  // @LINE:341
  private[this] val controllers_Tournament_pageOf39012_route = Route("GET",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/page-of/"), DynamicPart("userId", """[^/]+""",true)))
  )

  // @LINE:342
  private[this] val controllers_Tournament_join39013_route = Route("POST",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/join")))
  )

  // @LINE:343
  private[this] val controllers_Tournament_pause39014_route = Route("POST",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/withdraw")))
  )

  // @LINE:344
  private[this] val controllers_Tournament_player39015_route = Route("GET",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/player/"), DynamicPart("user", """[^/]+""",true)))
  )

  // @LINE:345
  private[this] val controllers_Tournament_teamInfo39016_route = Route("GET",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/team/"), DynamicPart("team", """[^/]+""",true)))
  )

  // @LINE:346
  private[this] val controllers_Tournament_terminate39017_route = Route("POST",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/terminate")))
  )

  // @LINE:347
  private[this] val controllers_Tournament_edit39018_route = Route("GET",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:348
  private[this] val controllers_Tournament_update39019_route = Route("POST",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:349
  private[this] val controllers_Tournament_battleTeams39020_route = Route("GET",
    PathPattern(List(StaticPart("tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/teams")))
  )

  // @LINE:350
  private[this] val controllers_Tournament_help39021_route = Route("GET",
    PathPattern(List(StaticPart("tournament/help")))
  )

  // @LINE:351
  private[this] val controllers_Tournament_leaderboard39022_route = Route("GET",
    PathPattern(List(StaticPart("tournament/leaderboard")))
  )

  // @LINE:352
  private[this] val controllers_Tournament_shields39023_route = Route("GET",
    PathPattern(List(StaticPart("tournament/shields")))
  )

  // @LINE:353
  private[this] val controllers_Tournament_categShields39024_route = Route("GET",
    PathPattern(List(StaticPart("tournament/shields/"), DynamicPart("categ", """[^/]+""",true)))
  )

  // @LINE:357
  private[this] val controllers_TournamentCrud_index39025_route = Route("GET",
    PathPattern(List(StaticPart("tournament/manager")))
  )

  // @LINE:358
  private[this] val controllers_TournamentCrud_cloneT39026_route = Route("GET",
    PathPattern(List(StaticPart("tournament/manager/clone/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:359
  private[this] val controllers_TournamentCrud_edit39027_route = Route("GET",
    PathPattern(List(StaticPart("tournament/manager/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:360
  private[this] val controllers_TournamentCrud_update39028_route = Route("POST",
    PathPattern(List(StaticPart("tournament/manager/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:361
  private[this] val controllers_TournamentCrud_form39029_route = Route("GET",
    PathPattern(List(StaticPart("tournament/manager/new")))
  )

  // @LINE:362
  private[this] val controllers_TournamentCrud_create39030_route = Route("POST",
    PathPattern(List(StaticPart("tournament/manager")))
  )


  // @LINE:316
  private[this] val controllers_Analyse_embed40000_route = Route("GET",
    PathPattern(List(StaticPart("embed/"), DynamicPart("gameId", """\w{8}""",false)))
  )

  // @LINE:317
  private[this] val controllers_Analyse_embed40001_route = Route("GET",
    PathPattern(List(StaticPart("embed/"), DynamicPart("gameId", """\w{8}""",false), StaticPart("/"), DynamicPart("color", """white|black""",false)))
  )

  // @LINE:319
  private[this] val controllers_Analyse_embedReplayGame40002_route = Route("GET",
    PathPattern(List(StaticPart("embed/game/"), DynamicPart("gameId", """\w{8}""",false)))
  )

  // @LINE:320
  private[this] val controllers_Analyse_embedReplayGame40003_route = Route("GET",
    PathPattern(List(StaticPart("embed/game/"), DynamicPart("gameId", """\w{8}""",false), StaticPart("/"), DynamicPart("color", """white|black""",false)))
  )


  // @LINE:737
  private[this] val controllers_Account_emailConfirmHelp41000_route = Route("GET",
    PathPattern(List(StaticPart("contact/email-confirm/help")))
  )

  // @LINE:820
  private[this] val controllers_Main_contact41001_route = Route("GET",
    PathPattern(List(StaticPart("contact")))
  )


  // @LINE:851
  private[this] val controllers_Main_robots42000_route = Route("GET",
    PathPattern(List(StaticPart("robots.txt")))
  )


  // @LINE:365
  private[this] val controllers_Swiss_home43000_route = Route("GET",
    PathPattern(List(StaticPart("swiss")))
  )

  // @LINE:366
  private[this] val controllers_Swiss_form43001_route = Route("GET",
    PathPattern(List(StaticPart("swiss/new/"), DynamicPart("teamId", """[^/]+""",true)))
  )

  // @LINE:367
  private[this] val controllers_Swiss_create43002_route = Route("POST",
    PathPattern(List(StaticPart("swiss/new/"), DynamicPart("teamId", """[^/]+""",true)))
  )

  // @LINE:368
  private[this] val controllers_Swiss_show43003_route = Route("GET",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:369
  private[this] val controllers_Swiss_round43004_route = Route("GET",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/round/"), DynamicPart("round", """[^/]+""",true)))
  )

  // @LINE:370
  private[this] val controllers_Swiss_exportTrf43005_route = Route("GET",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart(".trf")))
  )

  // @LINE:371
  private[this] val controllers_Swiss_join43006_route = Route("POST",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/join")))
  )

  // @LINE:372
  private[this] val controllers_Swiss_withdraw43007_route = Route("POST",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/withdraw")))
  )

  // @LINE:373
  private[this] val controllers_Swiss_edit43008_route = Route("GET",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:374
  private[this] val controllers_Swiss_update43009_route = Route("POST",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:375
  private[this] val controllers_Swiss_terminate43010_route = Route("POST",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/terminate")))
  )

  // @LINE:376
  private[this] val controllers_Swiss_standing43011_route = Route("GET",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/standing/"), DynamicPart("page", """[^/]+""",true)))
  )

  // @LINE:377
  private[this] val controllers_Swiss_pageOf43012_route = Route("GET",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/page-of/"), DynamicPart("user", """[^/]+""",true)))
  )

  // @LINE:378
  private[this] val controllers_Swiss_player43013_route = Route("GET",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/player/"), DynamicPart("user", """[^/]+""",true)))
  )

  // @LINE:379
  private[this] val controllers_Swiss_scheduleNextRound43014_route = Route("POST",
    PathPattern(List(StaticPart("swiss/"), DynamicPart("id", """\w{8}""",false), StaticPart("/schedule-next-round")))
  )


  // @LINE:259
  private[this] val controllers_Plan_index44000_route = Route("GET",
    PathPattern(List(StaticPart("patron")))
  )

  // @LINE:260
  private[this] val controllers_Plan_thanks44001_route = Route("GET",
    PathPattern(List(StaticPart("patron/thanks")))
  )

  // @LINE:261
  private[this] val controllers_Plan_list44002_route = Route("GET",
    PathPattern(List(StaticPart("patron/list")))
  )

  // @LINE:262
  private[this] val controllers_Plan_switch44003_route = Route("POST",
    PathPattern(List(StaticPart("patron/switch")))
  )

  // @LINE:263
  private[this] val controllers_Plan_cancel44004_route = Route("POST",
    PathPattern(List(StaticPart("patron/cancel")))
  )

  // @LINE:264
  private[this] val controllers_Plan_webhook44005_route = Route("POST",
    PathPattern(List(StaticPart("patron/webhook")))
  )

  // @LINE:265
  private[this] val controllers_Plan_stripeCheckout44006_route = Route("POST",
    PathPattern(List(StaticPart("patron/stripe/checkout")))
  )

  // @LINE:266
  private[this] val controllers_Plan_updatePayment44007_route = Route("POST",
    PathPattern(List(StaticPart("patron/stripe/update-payment")))
  )

  // @LINE:267
  private[this] val controllers_Plan_updatePaymentCallback44008_route = Route("GET",
    PathPattern(List(StaticPart("patron/stripe/update-payment")))
  )

  // @LINE:268
  private[this] val controllers_Plan_payPalIpn44009_route = Route("POST",
    PathPattern(List(StaticPart("patron/ipn")))
  )

  // @LINE:269
  private[this] val controllers_Plan_payPalCheckout44010_route = Route("POST",
    PathPattern(List(StaticPart("patron/paypal/checkout")))
  )

  // @LINE:270
  private[this] val controllers_Plan_payPalCapture44011_route = Route("POST",
    PathPattern(List(StaticPart("patron/paypal/capture/"), DynamicPart("id", """[^/]+""",true)))
  )


  // @LINE:102
  private[this] val controllers_Dasher_get45000_route = Route("GET",
    PathPattern(List(StaticPart("dasher")))
  )


  // @LINE:51
  private[this] val controllers_Relation_following46000_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/following")))
  )

  // @LINE:52
  private[this] val controllers_Relation_followers46001_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/followers")))
  )

  // @LINE:63
  private[this] val controllers_UserTournament_path46002_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/tournaments/"), DynamicPart("path", """[^/]+""",true)))
  )

  // @LINE:66
  private[this] val controllers_Ublog_index46003_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/blog")))
  )

  // @LINE:67
  private[this] val controllers_Ublog_post46004_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/blog/"), DynamicPart("slug", """[^/]+""",true), StaticPart("/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:68
  private[this] val controllers_Ublog_drafts46005_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/blog/drafts")))
  )

  // @LINE:69
  private[this] val controllers_Ublog_form46006_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/blog/new")))
  )

  // @LINE:70
  private[this] val controllers_Ublog_userAtom46007_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/blog.atom")))
  )

  // @LINE:83
  private[this] val controllers_User_writeNote46008_route = Route("POST",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/note")))
  )

  // @LINE:85
  private[this] val controllers_User_showMini46009_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/mini")))
  )

  // @LINE:86
  private[this] val controllers_User_tv46010_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/tv")))
  )

  // @LINE:87
  private[this] val controllers_User_perfStat46011_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/perf/"), DynamicPart("perfKey", """[^/]+""",true)))
  )

  // @LINE:88
  private[this] val controllers_User_gamesAll46012_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/all")))
  )

  // @LINE:89
  private[this] val controllers_User_download46013_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/download")))
  )

  // @LINE:90
  private[this] val controllers_User_games46014_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("filterName", """[^/]+""",true)))
  )

  // @LINE:91
  private[this] val controllers_User_show46015_route = Route("GET",
    PathPattern(List(StaticPart("@/"), DynamicPart("username", """[^/]+""",true)))
  )


  // @LINE:845
  private[this] val controllers_Main_jslog47000_route = Route("POST",
    PathPattern(List(StaticPart("jslog/"), DynamicPart("id", """\w{12}""",false)))
  )


  // @LINE:450
  private[this] val controllers_Export_fenThumbnail48000_route = Route("GET",
    PathPattern(List(StaticPart("export/fen.gif")))
  )


  // @LINE:850
  private[this] val controllers_Main_manifest49000_route = Route("GET",
    PathPattern(List(StaticPart("manifest.json")))
  )


  // @LINE:832
  private[this] val controllers_Page_help50000_route = Route("GET",
    PathPattern(List(StaticPart("help/contribute")))
  )

  // @LINE:833
  private[this] val controllers_Page_master50001_route = Route("GET",
    PathPattern(List(StaticPart("help/master")))
  )

  // @LINE:834
  private[this] val controllers_Main_keyboardMoveHelp50002_route = Route("GET",
    PathPattern(List(StaticPart("help/keyboard-move")))
  )


  // @LINE:626
  private[this] val controllers_Editor_load51000_route = Route("GET",
    PathPattern(List(StaticPart("editor/"), DynamicPart("urlFen", """.+""",false)))
  )

  // @LINE:627
  private[this] val controllers_Editor_index51001_route = Route("GET",
    PathPattern(List(StaticPart("editor")))
  )


  // @LINE:607
  private[this] val controllers_Coach_all52000_route = Route("GET",
    PathPattern(List(StaticPart("coach")))
  )

  // @LINE:608
  private[this] val controllers_Coach_edit52001_route = Route("GET",
    PathPattern(List(StaticPart("coach/edit")))
  )

  // @LINE:609
  private[this] val controllers_Coach_editApply52002_route = Route("POST",
    PathPattern(List(StaticPart("coach/edit")))
  )

  // @LINE:610
  private[this] val controllers_Coach_picture52003_route = Route("GET",
    PathPattern(List(StaticPart("coach/picture/edit")))
  )

  // @LINE:612
  private[this] val controllers_Coach_approveReview52004_route = Route("POST",
    PathPattern(List(StaticPart("coach/approve-review/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:613
  private[this] val controllers_Coach_modReview52005_route = Route("POST",
    PathPattern(List(StaticPart("coach/mod-review/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:614
  private[this] val controllers_Coach_show52006_route = Route("GET",
    PathPattern(List(StaticPart("coach/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:615
  private[this] val controllers_Coach_review52007_route = Route("POST",
    PathPattern(List(StaticPart("coach/"), DynamicPart("username", """[^/]+""",true), StaticPart("/review")))
  )

  // @LINE:616
  private[this] val controllers_Coach_search52008_route = Route("GET",
    PathPattern(List(StaticPart("coach/"), DynamicPart("lang", """[^/]+""",true), StaticPart("/"), DynamicPart("country", """[^/]+""",true), StaticPart("/"), DynamicPart("order", """[^/]+""",true)))
  )


  // @LINE:105
  private[this] val controllers_Blog_index53000_route = Route("GET",
    PathPattern(List(StaticPart("blog")))
  )

  // @LINE:106
  private[this] val controllers_Blog_all53001_route = Route("GET",
    PathPattern(List(StaticPart("blog/all")))
  )

  // @LINE:107
  private[this] val controllers_Blog_year53002_route = Route("GET",
    PathPattern(List(StaticPart("blog/"), DynamicPart("year", """2\d{3}""",false)))
  )

  // @LINE:108
  private[this] val controllers_Blog_discuss53003_route = Route("GET",
    PathPattern(List(StaticPart("blog/discuss/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:109
  private[this] val controllers_Ublog_topics53004_route = Route("GET",
    PathPattern(List(StaticPart("blog/topic")))
  )

  // @LINE:110
  private[this] val controllers_Ublog_topic53005_route = Route("GET",
    PathPattern(List(StaticPart("blog/topic/"), DynamicPart("topic", """[^/]+""",true)))
  )

  // @LINE:113
  private[this] val controllers_Ublog_friends53006_route = Route("GET",
    PathPattern(List(StaticPart("blog/friends")))
  )

  // @LINE:114
  private[this] val controllers_Ublog_liked53007_route = Route("GET",
    PathPattern(List(StaticPart("blog/liked")))
  )

  // @LINE:115
  private[this] val controllers_Ublog_communityAll53008_route = Route("GET",
    PathPattern(List(StaticPart("blog/community")))
  )

  // @LINE:117
  private[this] val controllers_Ublog_communityAtom53009_route = Route("GET",
    PathPattern(List(StaticPart("blog/community.atom")))
  )

  // @LINE:118
  private[this] val controllers_Ublog_communityAtom53010_route = Route("GET",
    PathPattern(List(StaticPart("blog/community/"), DynamicPart("lang", """[\w-]{2,6}""",false), StaticPart(".atom")))
  )

  // @LINE:119
  private[this] val controllers_Ublog_communityLangBC53011_route = Route("GET",
    PathPattern(List(StaticPart("blog/community/"), DynamicPart("lang", """[\w-]{2,6}""",false)))
  )

  // @LINE:120
  private[this] val controllers_Blog_show53012_route = Route("GET",
    PathPattern(List(StaticPart("blog/"), DynamicPart("id", """[^/]+""",true), StaticPart("/"), DynamicPart("slug", """[^/]+""",true)))
  )

  // @LINE:121
  private[this] val controllers_Blog_preview53013_route = Route("GET",
    PathPattern(List(StaticPart("blog/prismic-preview")))
  )


  // @LINE:621
  private[this] val controllers_Importer_sendGame54000_route = Route("POST",
    PathPattern(List(StaticPart("import")))
  )

  // @LINE:622
  private[this] val controllers_Importer_masterGame54001_route = Route("GET",
    PathPattern(List(StaticPart("import/master/"), DynamicPart("id", """\w{8}""",false), StaticPart("/"), DynamicPart("color", """[^/]+""",true)))
  )


  // @LINE:188
  private[this] val controllers_UserAnalysis_help55000_route = Route("GET",
    PathPattern(List(StaticPart("analysis/help")))
  )

  // @LINE:189
  private[this] val controllers_UserAnalysis_pgn55001_route = Route("GET",
    PathPattern(List(StaticPart("analysis/pgn/"), DynamicPart("pgn", """.+""",false)))
  )

  // @LINE:190
  private[this] val controllers_UserAnalysis_parseArg55002_route = Route("GET",
    PathPattern(List(StaticPart("analysis/"), DynamicPart("something", """.+""",false)))
  )

  // @LINE:191
  private[this] val controllers_UserAnalysis_index55003_route = Route("GET",
    PathPattern(List(StaticPart("analysis")))
  )


  // @LINE:92
  private[this] val controllers_User_myself56000_route = Route("GET",
    PathPattern(List(StaticPart("player/myself")))
  )

  // @LINE:93
  private[this] val controllers_User_opponents56001_route = Route("GET",
    PathPattern(List(StaticPart("player/opponents")))
  )

  // @LINE:94
  private[this] val controllers_User_list56002_route = Route("GET",
    PathPattern(List(StaticPart("player")))
  )

  // @LINE:95
  private[this] val controllers_User_topNb56003_route = Route("GET",
    PathPattern(List(StaticPart("player/top/"), DynamicPart("nb", """[^/]+""",true), StaticPart("/"), DynamicPart("perfKey", """[^/]+""",true)))
  )

  // @LINE:97
  private[this] val controllers_User_topWeek56004_route = Route("GET",
    PathPattern(List(StaticPart("player/top/week")))
  )

  // @LINE:98
  private[this] val controllers_User_online56005_route = Route("GET",
    PathPattern(List(StaticPart("player/online")))
  )

  // @LINE:99
  private[this] val controllers_User_autocomplete56006_route = Route("GET",
    PathPattern(List(StaticPart("player/autocomplete")))
  )

  // @LINE:723
  private[this] val controllers_PlayApi_botOnline56007_route = Route("GET",
    PathPattern(List(StaticPart("player/bots")))
  )


  // @LINE:460
  private[this] val controllers_Pref_set57000_route = Route("POST",
    PathPattern(List(StaticPart("pref/"), DynamicPart("name", """[^/]+""",true)))
  )


  // @LINE:806
  private[this] val controllers_Dev_cli58000_route = Route("GET",
    PathPattern(List(StaticPart("dev/cli")))
  )

  // @LINE:807
  private[this] val controllers_Dev_cliPost58001_route = Route("POST",
    PathPattern(List(StaticPart("dev/cli")))
  )

  // @LINE:809
  private[this] val controllers_Dev_settings58002_route = Route("GET",
    PathPattern(List(StaticPart("dev/settings")))
  )

  // @LINE:810
  private[this] val controllers_Dev_settingsPost58003_route = Route("POST",
    PathPattern(List(StaticPart("dev/settings/"), DynamicPart("id", """[^/]+""",true)))
  )


  // @LINE:231
  private[this] val controllers_RelayTour_index59000_route = Route("GET",
    PathPattern(List(StaticPart("broadcast")))
  )

  // @LINE:232
  private[this] val controllers_RelayTour_form59001_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/new")))
  )

  // @LINE:233
  private[this] val controllers_RelayTour_create59002_route = Route("POST",
    PathPattern(List(StaticPart("broadcast/new")))
  )

  // @LINE:234
  private[this] val controllers_RelayTour_calendar59003_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/calendar")))
  )

  // @LINE:235
  private[this] val controllers_RelayTour_help59004_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/help")))
  )

  // @LINE:236
  private[this] val controllers_RelayTour_redirectOrApiTour59005_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/"), DynamicPart("rs", """[^/]+""",true), StaticPart("/"), DynamicPart("anyId", """\w{8}""",false)))
  )

  // @LINE:238
  private[this] val controllers_RelayTour_edit59006_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/"), DynamicPart("tourId", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:239
  private[this] val controllers_RelayTour_update59007_route = Route("POST",
    PathPattern(List(StaticPart("broadcast/"), DynamicPart("tourId", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:240
  private[this] val controllers_RelayRound_form59008_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/"), DynamicPart("tourId", """\w{8}""",false), StaticPart("/new")))
  )

  // @LINE:241
  private[this] val controllers_RelayRound_create59009_route = Route("POST",
    PathPattern(List(StaticPart("broadcast/"), DynamicPart("tourId", """\w{8}""",false), StaticPart("/new")))
  )

  // @LINE:242
  private[this] val controllers_RelayRound_show59010_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/"), DynamicPart("ts", """[^/]+""",true), StaticPart("/"), DynamicPart("rs", """[^/]+""",true), StaticPart("/"), DynamicPart("roundId", """\w{8}""",false)))
  )

  // @LINE:243
  private[this] val controllers_RelayRound_chapter59011_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/"), DynamicPart("ts", """[^/]+""",true), StaticPart("/"), DynamicPart("rs", """[^/]+""",true), StaticPart("/"), DynamicPart("roundId", """\w{8}""",false), StaticPart("/"), DynamicPart("chapterId", """\w{8}""",false)))
  )

  // @LINE:244
  private[this] val controllers_RelayRound_edit59012_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/round/"), DynamicPart("roundId", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:245
  private[this] val controllers_RelayRound_update59013_route = Route("POST",
    PathPattern(List(StaticPart("broadcast/round/"), DynamicPart("roundId", """\w{8}""",false), StaticPart("/edit")))
  )

  // @LINE:246
  private[this] val controllers_RelayRound_reset59014_route = Route("POST",
    PathPattern(List(StaticPart("broadcast/round/"), DynamicPart("roundId", """\w{8}""",false), StaticPart("/reset")))
  )

  // @LINE:247
  private[this] val controllers_RelayRound_push59015_route = Route("POST",
    PathPattern(List(StaticPart("broadcast/round/"), DynamicPart("roundId", """\w{8}""",false), StaticPart("/push")))
  )

  // @LINE:248
  private[this] val controllers_RelayRound_pgn59016_route = Route("GET",
    PathPattern(List(StaticPart("broadcast/"), DynamicPart("ts", """[^/]+""",true), StaticPart("/"), DynamicPart("rs", """[^/]+""",true), StaticPart("/"), DynamicPart("roundId", """\w{8}""",false), StaticPart(".pgn")))
  )


  // @LINE:84
  private[this] val controllers_User_deleteNote60000_route = Route("POST",
    PathPattern(List(StaticPart("note/delete/"), DynamicPart("id", """[^/]+""",true)))
  )


  // @LINE:123
  private[this] val controllers_Opening_index61000_route = Route("GET",
    PathPattern(List(StaticPart("opening")))
  )

  // @LINE:124
  private[this] val controllers_Opening_config61001_route = Route("POST",
    PathPattern(List(StaticPart("opening/config/"), DynamicPart("key", """[^/]+""",true)))
  )

  // @LINE:125
  private[this] val controllers_Opening_wikiWrite61002_route = Route("POST",
    PathPattern(List(StaticPart("opening/wiki/"), DynamicPart("key", """[^/]+""",true), StaticPart("/"), DynamicPart("moves", """[^/]+""",true)))
  )

  // @LINE:126
  private[this] val controllers_Opening_tree61003_route = Route("GET",
    PathPattern(List(StaticPart("opening/tree")))
  )

  // @LINE:127
  private[this] val controllers_Opening_byKeyAndMoves61004_route = Route("GET",
    PathPattern(List(StaticPart("opening/"), DynamicPart("key", """[^/]+""",true)))
  )

  // @LINE:128
  private[this] val controllers_Opening_byKeyAndMoves61005_route = Route("GET",
    PathPattern(List(StaticPart("opening/"), DynamicPart("key", """[^/]+""",true), StaticPart("/"), DynamicPart("moves", """[^/]+""",true)))
  )


  // @LINE:486
  private[this] val controllers_Video_index62000_route = Route("GET",
    PathPattern(List(StaticPart("video")))
  )

  // @LINE:487
  private[this] val controllers_Video_tags62001_route = Route("GET",
    PathPattern(List(StaticPart("video/tags")))
  )

  // @LINE:488
  private[this] val controllers_Video_author62002_route = Route("GET",
    PathPattern(List(StaticPart("video/author/"), DynamicPart("author", """[^/]+""",true)))
  )

  // @LINE:489
  private[this] val controllers_Video_show62003_route = Route("GET",
    PathPattern(List(StaticPart("video/"), DynamicPart("id", """[^/]+""",true)))
  )


  // @LINE:111
  private[this] val controllers_Blog_atom63000_route = Route("GET",
    PathPattern(List(StaticPart("blog.atom")))
  )


  // @LINE:579
  private[this] val controllers_ForumCateg_index64000_route = Route("GET",
    PathPattern(List(StaticPart("forum")))
  )

  // @LINE:580
  private[this] val controllers_ForumPost_search64001_route = Route("GET",
    PathPattern(List(StaticPart("forum/search")))
  )

  // @LINE:581
  private[this] val controllers_ForumCateg_show64002_route = Route("GET",
    PathPattern(List(StaticPart("forum/"), DynamicPart("slug", """[^/]+""",true)))
  )

  // @LINE:582
  private[this] val controllers_ForumTopic_form64003_route = Route("GET",
    PathPattern(List(StaticPart("forum/"), DynamicPart("categSlug", """[^/]+""",true), StaticPart("/form")))
  )

  // @LINE:583
  private[this] val controllers_ForumTopic_create64004_route = Route("POST",
    PathPattern(List(StaticPart("forum/"), DynamicPart("categSlug", """[^/]+""",true), StaticPart("/new")))
  )

  // @LINE:584
  private[this] val controllers_ForumTopic_participants64005_route = Route("GET",
    PathPattern(List(StaticPart("forum/participants/"), DynamicPart("topicId", """[^/]+""",true)))
  )

  // @LINE:585
  private[this] val controllers_ForumTopic_show64006_route = Route("GET",
    PathPattern(List(StaticPart("forum/"), DynamicPart("categSlug", """[^/]+""",true), StaticPart("/"), DynamicPart("slug", """[^/]+""",true)))
  )

  // @LINE:586
  private[this] val controllers_ForumTopic_close64007_route = Route("POST",
    PathPattern(List(StaticPart("forum/"), DynamicPart("categSlug", """[^/]+""",true), StaticPart("/"), DynamicPart("slug", """[^/]+""",true), StaticPart("/close")))
  )

  // @LINE:587
  private[this] val controllers_ForumTopic_sticky64008_route = Route("POST",
    PathPattern(List(StaticPart("forum/"), DynamicPart("categSlug", """[^/]+""",true), StaticPart("/"), DynamicPart("slug", """[^/]+""",true), StaticPart("/sticky")))
  )

  // @LINE:588
  private[this] val controllers_ForumPost_create64009_route = Route("POST",
    PathPattern(List(StaticPart("forum/"), DynamicPart("categSlug", """[^/]+""",true), StaticPart("/"), DynamicPart("slug", """[^/]+""",true), StaticPart("/new")))
  )

  // @LINE:589
  private[this] val controllers_ForumPost_delete64010_route = Route("POST",
    PathPattern(List(StaticPart("forum/"), DynamicPart("categSlug", """[^/]+""",true), StaticPart("/delete/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:590
  private[this] val controllers_ForumPost_react64011_route = Route("POST",
    PathPattern(List(StaticPart("forum/"), DynamicPart("categSlug", """[^/]+""",true), StaticPart("/react/"), DynamicPart("id", """[^/]+""",true), StaticPart("/"), DynamicPart("reaction", """[^/]+""",true), StaticPart("/"), DynamicPart("v", """[^/]+""",true)))
  )

  // @LINE:591
  private[this] val controllers_ForumPost_edit64012_route = Route("POST",
    PathPattern(List(StaticPart("forum/post/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:592
  private[this] val controllers_ForumPost_redirect64013_route = Route("GET",
    PathPattern(List(StaticPart("forum/redirect/post/"), DynamicPart("id", """[^/]+""",true)))
  )


  // @LINE:843
  private[this] val controllers_Main_toggleBlindMode65000_route = Route("POST",
    PathPattern(List(StaticPart("toggle-blind-mode")))
  )


  // @LINE:79
  private[this] val controllers_Ublog_image66000_route = Route("POST",
    PathPattern(List(StaticPart("upload/image/ublog/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:295
  private[this] val controllers_Streamer_pictureApply66001_route = Route("POST",
    PathPattern(List(StaticPart("upload/image/streamer")))
  )

  // @LINE:611
  private[this] val controllers_Coach_pictureApply66002_route = Route("POST",
    PathPattern(List(StaticPart("upload/image/coach")))
  )


  // @LINE:400
  private[this] val controllers_Team_home67000_route = Route("GET",
    PathPattern(List(StaticPart("team")))
  )

  // @LINE:401
  private[this] val controllers_Team_form67001_route = Route("GET",
    PathPattern(List(StaticPart("team/new")))
  )

  // @LINE:402
  private[this] val controllers_Team_create67002_route = Route("POST",
    PathPattern(List(StaticPart("team/new")))
  )

  // @LINE:403
  private[this] val controllers_Team_mine67003_route = Route("GET",
    PathPattern(List(StaticPart("team/me")))
  )

  // @LINE:404
  private[this] val controllers_Team_leader67004_route = Route("GET",
    PathPattern(List(StaticPart("team/leader")))
  )

  // @LINE:405
  private[this] val controllers_Team_all67005_route = Route("GET",
    PathPattern(List(StaticPart("team/all")))
  )

  // @LINE:406
  private[this] val controllers_Team_requests67006_route = Route("GET",
    PathPattern(List(StaticPart("team/requests")))
  )

  // @LINE:407
  private[this] val controllers_Team_search67007_route = Route("GET",
    PathPattern(List(StaticPart("team/search")))
  )

  // @LINE:408
  private[this] val controllers_Team_autocomplete67008_route = Route("GET",
    PathPattern(List(StaticPart("team/autocomplete")))
  )

  // @LINE:409
  private[this] val controllers_Team_show67009_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:410
  private[this] val controllers_Team_join67010_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/join")))
  )

  // @LINE:411
  private[this] val controllers_Team_quit67011_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/quit")))
  )

  // @LINE:412
  private[this] val controllers_Team_requestForm67012_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/request/new")))
  )

  // @LINE:413
  private[this] val controllers_Team_requestCreate67013_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/request/new")))
  )

  // @LINE:414
  private[this] val controllers_Team_requestProcess67014_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/request/process")))
  )

  // @LINE:415
  private[this] val controllers_Team_declinedRequests67015_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/declined-requests")))
  )

  // @LINE:416
  private[this] val controllers_Team_edit67016_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/edit")))
  )

  // @LINE:417
  private[this] val controllers_Team_update67017_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/edit")))
  )

  // @LINE:418
  private[this] val controllers_Team_kickForm67018_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/kick")))
  )

  // @LINE:419
  private[this] val controllers_Team_kick67019_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/kick")))
  )

  // @LINE:420
  private[this] val controllers_Team_kickUser67020_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/kick/"), DynamicPart("user", """[^/]+""",true)))
  )

  // @LINE:421
  private[this] val controllers_Team_leadersForm67021_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/leaders")))
  )

  // @LINE:422
  private[this] val controllers_Team_leaders67022_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/leaders")))
  )

  // @LINE:423
  private[this] val controllers_Team_members67023_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/members")))
  )

  // @LINE:424
  private[this] val controllers_Team_close67024_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/close")))
  )

  // @LINE:425
  private[this] val controllers_Team_disable67025_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/disable")))
  )

  // @LINE:426
  private[this] val controllers_Team_tournaments67026_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/tournaments")))
  )

  // @LINE:427
  private[this] val controllers_Team_pmAll67027_route = Route("GET",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/pm-all")))
  )

  // @LINE:428
  private[this] val controllers_Team_pmAllSubmit67028_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/pm-all")))
  )

  // @LINE:429
  private[this] val controllers_Team_subscribe67029_route = Route("POST",
    PathPattern(List(StaticPart("team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/subscribe")))
  )


  // @LINE:5
  private[this] val controllers_Lobby_seeks68000_route = Route("GET",
    PathPattern(List(StaticPart("lobby/seeks")))
  )


  // @LINE:15
  private[this] val controllers_Timeline_home69000_route = Route("GET",
    PathPattern(List(StaticPart("timeline")))
  )

  // @LINE:16
  private[this] val controllers_Timeline_unsub69001_route = Route("POST",
    PathPattern(List(StaticPart("timeline/unsub/"), DynamicPart("channel", """[^/]+""",true)))
  )


  // @LINE:630
  private[this] val prefixed_report_Routes_1_70000 = Include(report_Routes_1)


  // @LINE:795
  private[this] val controllers_Main_webmasters71000_route = Route("GET",
    PathPattern(List(StaticPart("developers")))
  )


  // @LINE:631
  private[this] val prefixed_clas_Routes_2_72000 = Include(clas_Routes_2)


  // @LINE:326
  private[this] val controllers_Round_help73000_route = Route("GET",
    PathPattern(List(StaticPart("round/help")))
  )


  // @LINE:12
  private[this] val controllers_Account_info74000_route = Route("GET",
    PathPattern(List(StaticPart("account/info")))
  )

  // @LINE:461
  private[this] val controllers_Pref_form74001_route = Route("GET",
    PathPattern(List(StaticPart("account/preferences/"), DynamicPart("categ", """[^/]+""",true)))
  )

  // @LINE:462
  private[this] val controllers_Pref_formApply74002_route = Route("POST",
    PathPattern(List(StaticPart("account/preferences")))
  )

  // @LINE:733
  private[this] val controllers_Account_passwd74003_route = Route("GET",
    PathPattern(List(StaticPart("account/passwd")))
  )

  // @LINE:734
  private[this] val controllers_Account_passwdApply74004_route = Route("POST",
    PathPattern(List(StaticPart("account/passwd")))
  )

  // @LINE:735
  private[this] val controllers_Account_email74005_route = Route("GET",
    PathPattern(List(StaticPart("account/email")))
  )

  // @LINE:736
  private[this] val controllers_Account_emailApply74006_route = Route("POST",
    PathPattern(List(StaticPart("account/email")))
  )

  // @LINE:738
  private[this] val controllers_Account_emailConfirm74007_route = Route("GET",
    PathPattern(List(StaticPart("account/email/confirm/"), DynamicPart("token", """[^/]+""",true)))
  )

  // @LINE:739
  private[this] val controllers_Account_close74008_route = Route("GET",
    PathPattern(List(StaticPart("account/close")))
  )

  // @LINE:740
  private[this] val controllers_Account_closeConfirm74009_route = Route("POST",
    PathPattern(List(StaticPart("account/closeConfirm")))
  )

  // @LINE:741
  private[this] val controllers_Account_profile74010_route = Route("GET",
    PathPattern(List(StaticPart("account/profile")))
  )

  // @LINE:742
  private[this] val controllers_Account_profileApply74011_route = Route("POST",
    PathPattern(List(StaticPart("account/profile")))
  )

  // @LINE:743
  private[this] val controllers_Account_username74012_route = Route("GET",
    PathPattern(List(StaticPart("account/username")))
  )

  // @LINE:744
  private[this] val controllers_Account_usernameApply74013_route = Route("POST",
    PathPattern(List(StaticPart("account/username")))
  )

  // @LINE:745
  private[this] val controllers_Account_kid74014_route = Route("GET",
    PathPattern(List(StaticPart("account/kid")))
  )

  // @LINE:746
  private[this] val controllers_Account_kidPost74015_route = Route("POST",
    PathPattern(List(StaticPart("account/kid")))
  )

  // @LINE:747
  private[this] val controllers_Account_twoFactor74016_route = Route("GET",
    PathPattern(List(StaticPart("account/twofactor")))
  )

  // @LINE:748
  private[this] val controllers_Account_setupTwoFactor74017_route = Route("POST",
    PathPattern(List(StaticPart("account/twofactor/setup")))
  )

  // @LINE:749
  private[this] val controllers_Account_disableTwoFactor74018_route = Route("POST",
    PathPattern(List(StaticPart("account/twofactor/disable")))
  )

  // @LINE:750
  private[this] val controllers_Account_reopen74019_route = Route("GET",
    PathPattern(List(StaticPart("account/reopen")))
  )

  // @LINE:751
  private[this] val controllers_Account_reopenApply74020_route = Route("POST",
    PathPattern(List(StaticPart("account/reopen/send")))
  )

  // @LINE:752
  private[this] val controllers_Account_reopenSent74021_route = Route("GET",
    PathPattern(List(StaticPart("account/reopen/sent/"), DynamicPart("email", """[^/]+""",true)))
  )

  // @LINE:753
  private[this] val controllers_Account_reopenLogin74022_route = Route("GET",
    PathPattern(List(StaticPart("account/reopen/login/"), DynamicPart("token", """[^/]+""",true)))
  )

  // @LINE:754
  private[this] val controllers_Account_data74023_route = Route("GET",
    PathPattern(List(StaticPart("account/personal-data")))
  )

  // @LINE:756
  private[this] val controllers_Account_security74024_route = Route("GET",
    PathPattern(List(StaticPart("account/security")))
  )

  // @LINE:757
  private[this] val controllers_Account_signout74025_route = Route("POST",
    PathPattern(List(StaticPart("account/signout/"), DynamicPart("sessionId", """[^/]+""",true)))
  )

  // @LINE:758
  private[this] val controllers_Account_nowPlaying74026_route = Route("GET",
    PathPattern(List(StaticPart("account/now-playing")))
  )

  // @LINE:777
  private[this] val controllers_OAuthToken_index74027_route = Route("GET",
    PathPattern(List(StaticPart("account/oauth/token")))
  )

  // @LINE:778
  private[this] val controllers_OAuthToken_create74028_route = Route("GET",
    PathPattern(List(StaticPart("account/oauth/token/create")))
  )

  // @LINE:779
  private[this] val controllers_OAuthToken_createApply74029_route = Route("POST",
    PathPattern(List(StaticPart("account/oauth/token/create")))
  )

  // @LINE:780
  private[this] val controllers_OAuthToken_delete74030_route = Route("POST",
    PathPattern(List(StaticPart("account/oauth/token/"), DynamicPart("id", """[^/]+""",true), StaticPart("/delete")))
  )


  // @LINE:23
  private[this] val controllers_Game_exportByIds75000_route = Route("POST",
    PathPattern(List(StaticPart("api/games/export/_ids")))
  )

  // @LINE:39
  private[this] val controllers_Tv_channels75001_route = Route("GET",
    PathPattern(List(StaticPart("api/tv/channels")))
  )

  // @LINE:40
  private[this] val controllers_Tv_feed75002_route = Route("GET",
    PathPattern(List(StaticPart("api/tv/feed")))
  )

  // @LINE:41
  private[this] val controllers_Tv_apiGamesChannel75003_route = Route("GET",
    PathPattern(List(StaticPart("api/tv/"), DynamicPart("chanKey", """[^/]+""",true)))
  )

  // @LINE:46
  private[this] val controllers_Relation_apiFollowing75004_route = Route("GET",
    PathPattern(List(StaticPart("api/rel/following")))
  )

  // @LINE:47
  private[this] val controllers_Relation_apiFollow75005_route = Route("POST",
    PathPattern(List(StaticPart("api/rel/follow/"), DynamicPart("userId", """[^/]+""",true)))
  )

  // @LINE:48
  private[this] val controllers_Relation_apiUnfollow75006_route = Route("POST",
    PathPattern(List(StaticPart("api/rel/unfollow/"), DynamicPart("userId", """[^/]+""",true)))
  )

  // @LINE:82
  private[this] val controllers_User_mod75007_route = Route("GET",
    PathPattern(List(StaticPart("api/stream/"), DynamicPart("username", """[^/]+""",true), StaticPart("/mod")))
  )

  // @LINE:96
  private[this] val controllers_User_topNbApi75008_route = Route("GET",
    PathPattern(List(StaticPart("api/player/top/"), DynamicPart("nb", """[^/]+""",true), StaticPart("/"), DynamicPart("perfKey", """[^/]+""",true)))
  )

  // @LINE:100
  private[this] val controllers_User_apiList75009_route = Route("GET",
    PathPattern(List(StaticPart("api/player")))
  )

  // @LINE:175
  private[this] val controllers_Storm_apiDashboardOf75010_route = Route("GET",
    PathPattern(List(StaticPart("api/storm/dashboard/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:181
  private[this] val controllers_Racer_apiCreate75011_route = Route("POST",
    PathPattern(List(StaticPart("api/racer")))
  )

  // @LINE:228
  private[this] val controllers_Study_apiPgn75012_route = Route("GET",
    PathPattern(List(StaticPart("api/study/"), DynamicPart("id", """\w{8}""",false), StaticPart(".pgn")))
  )

  // @LINE:237
  private[this] val controllers_RelayTour_pgn75013_route = Route("GET",
    PathPattern(List(StaticPart("api/broadcast/"), DynamicPart("tourId", """\w{8}""",false), StaticPart(".pgn")))
  )

  // @LINE:249
  private[this] val controllers_RelayRound_apiPgn75014_route = Route("GET",
    PathPattern(List(StaticPart("api/broadcast/round/"), DynamicPart("roundId", """\w{8}""",false), StaticPart(".pgn")))
  )

  // @LINE:250
  private[this] val controllers_RelayRound_stream75015_route = Route("GET",
    PathPattern(List(StaticPart("api/stream/broadcast/round/"), DynamicPart("roundId", """\w{8}""",false), StaticPart(".pgn")))
  )

  // @LINE:287
  private[this] val controllers_Streamer_featured75016_route = Route("GET",
    PathPattern(List(StaticPart("api/streamer/featured")))
  )

  // @LINE:288
  private[this] val controllers_Streamer_live75017_route = Route("GET",
    PathPattern(List(StaticPart("api/streamer/live")))
  )

  // @LINE:431
  private[this] val controllers_Team_apiAll75018_route = Route("GET",
    PathPattern(List(StaticPart("api/team/all")))
  )

  // @LINE:432
  private[this] val controllers_Team_apiSearch75019_route = Route("GET",
    PathPattern(List(StaticPart("api/team/search")))
  )

  // @LINE:433
  private[this] val controllers_Team_apiTeamsOf75020_route = Route("GET",
    PathPattern(List(StaticPart("api/team/of/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:434
  private[this] val controllers_Team_apiShow75021_route = Route("GET",
    PathPattern(List(StaticPart("api/team/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:435
  private[this] val controllers_Team_users75022_route = Route("GET",
    PathPattern(List(StaticPart("api/team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/users")))
  )

  // @LINE:436
  private[this] val controllers_Tournament_byTeam75023_route = Route("GET",
    PathPattern(List(StaticPart("api/team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/arena")))
  )

  // @LINE:437
  private[this] val controllers_Swiss_byTeam75024_route = Route("GET",
    PathPattern(List(StaticPart("api/team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/swiss")))
  )

  // @LINE:438
  private[this] val controllers_Team_apiRequests75025_route = Route("GET",
    PathPattern(List(StaticPart("api/team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/requests")))
  )

  // @LINE:439
  private[this] val controllers_Team_apiRequestProcess75026_route = Route("POST",
    PathPattern(List(StaticPart("api/team/"), DynamicPart("id", """[^/]+""",true), StaticPart("/request/"), DynamicPart("userId", """[^/]+""",true), StaticPart("/"), DynamicPart("decision", """[^/]+""",true)))
  )

  // @LINE:568
  private[this] val controllers_Mod_eventStream75027_route = Route("GET",
    PathPattern(List(StaticPart("api/stream/mod")))
  )

  // @LINE:573
  private[this] val controllers_Irwin_eventStream75028_route = Route("GET",
    PathPattern(List(StaticPart("api/stream/irwin")))
  )

  // @LINE:637
  private[this] val controllers_Api_index75029_route = Route("GET",
    PathPattern(List(StaticPart("api")))
  )

  // @LINE:638
  private[this] val controllers_Api_usersByIds75030_route = Route("POST",
    PathPattern(List(StaticPart("api/users")))
  )

  // @LINE:639
  private[this] val controllers_Puzzle_activity75031_route = Route("GET",
    PathPattern(List(StaticPart("api/user/puzzle-activity")))
  )

  // @LINE:640
  private[this] val controllers_Puzzle_apiDaily75032_route = Route("GET",
    PathPattern(List(StaticPart("api/puzzle/daily")))
  )

  // @LINE:641
  private[this] val controllers_Puzzle_activity75033_route = Route("GET",
    PathPattern(List(StaticPart("api/puzzle/activity")))
  )

  // @LINE:642
  private[this] val controllers_Puzzle_apiDashboard75034_route = Route("GET",
    PathPattern(List(StaticPart("api/puzzle/dashboard/"), DynamicPart("days", """\d+""",false)))
  )

  // @LINE:643
  private[this] val controllers_Puzzle_apiShow75035_route = Route("GET",
    PathPattern(List(StaticPart("api/puzzle/"), DynamicPart("id", """\w{5}""",false)))
  )

  // @LINE:644
  private[this] val controllers_Api_tournamentsByOwner75036_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/tournament/created")))
  )

  // @LINE:645
  private[this] val controllers_Api_user75037_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true)))
  )

  // @LINE:646
  private[this] val controllers_Api_activity75038_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/activity")))
  )

  // @LINE:647
  private[this] val controllers_User_apiReadNote75039_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/note")))
  )

  // @LINE:648
  private[this] val controllers_User_apiWriteNote75040_route = Route("POST",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/note")))
  )

  // @LINE:649
  private[this] val controllers_User_ratingHistory75041_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/rating-history")))
  )

  // @LINE:650
  private[this] val controllers_User_tvExport75042_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/current-game")))
  )

  // @LINE:651
  private[this] val controllers_Api_perfStat75043_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/perf/"), DynamicPart("perfKey", """[^/]+""",true)))
  )

  // @LINE:652
  private[this] val controllers_Mod_apiUserLog75044_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/mod-log")))
  )

  // @LINE:653
  private[this] val controllers_Api_game75045_route = Route("GET",
    PathPattern(List(StaticPart("api/game/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:654
  private[this] val controllers_Api_currentTournaments75046_route = Route("GET",
    PathPattern(List(StaticPart("api/tournament")))
  )

  // @LINE:655
  private[this] val controllers_Api_tournament75047_route = Route("GET",
    PathPattern(List(StaticPart("api/tournament/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:656
  private[this] val controllers_Api_tournamentGames75048_route = Route("GET",
    PathPattern(List(StaticPart("api/tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/games")))
  )

  // @LINE:657
  private[this] val controllers_Api_tournamentResults75049_route = Route("GET",
    PathPattern(List(StaticPart("api/tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/results")))
  )

  // @LINE:658
  private[this] val controllers_Api_tournamentTeams75050_route = Route("GET",
    PathPattern(List(StaticPart("api/tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/teams")))
  )

  // @LINE:659
  private[this] val controllers_Tournament_apiCreate75051_route = Route("POST",
    PathPattern(List(StaticPart("api/tournament")))
  )

  // @LINE:660
  private[this] val controllers_Tournament_apiUpdate75052_route = Route("POST",
    PathPattern(List(StaticPart("api/tournament/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:661
  private[this] val controllers_Tournament_apiJoin75053_route = Route("POST",
    PathPattern(List(StaticPart("api/tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/join")))
  )

  // @LINE:662
  private[this] val controllers_Tournament_apiWithdraw75054_route = Route("POST",
    PathPattern(List(StaticPart("api/tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/withdraw")))
  )

  // @LINE:663
  private[this] val controllers_Tournament_apiTerminate75055_route = Route("POST",
    PathPattern(List(StaticPart("api/tournament/"), DynamicPart("id", """\w{8}""",false), StaticPart("/terminate")))
  )

  // @LINE:664
  private[this] val controllers_Tournament_apiTeamBattleUpdate75056_route = Route("POST",
    PathPattern(List(StaticPart("api/tournament/team-battle/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:665
  private[this] val controllers_Swiss_apiCreate75057_route = Route("POST",
    PathPattern(List(StaticPart("api/swiss/new/"), DynamicPart("teamId", """[^/]+""",true)))
  )

  // @LINE:666
  private[this] val controllers_Swiss_apiUpdate75058_route = Route("POST",
    PathPattern(List(StaticPart("api/swiss/"), DynamicPart("id", """[^/]+""",true), StaticPart("/edit")))
  )

  // @LINE:667
  private[this] val controllers_Swiss_apiJoin75059_route = Route("POST",
    PathPattern(List(StaticPart("api/swiss/"), DynamicPart("id", """[^/]+""",true), StaticPart("/join")))
  )

  // @LINE:668
  private[this] val controllers_Swiss_apiTerminate75060_route = Route("POST",
    PathPattern(List(StaticPart("api/swiss/"), DynamicPart("id", """[^/]+""",true), StaticPart("/terminate")))
  )

  // @LINE:669
  private[this] val controllers_Swiss_apiShow75061_route = Route("GET",
    PathPattern(List(StaticPart("api/swiss/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:670
  private[this] val controllers_Api_swissGames75062_route = Route("GET",
    PathPattern(List(StaticPart("api/swiss/"), DynamicPart("id", """[^/]+""",true), StaticPart("/games")))
  )

  // @LINE:671
  private[this] val controllers_Api_swissResults75063_route = Route("GET",
    PathPattern(List(StaticPart("api/swiss/"), DynamicPart("id", """[^/]+""",true), StaticPart("/results")))
  )

  // @LINE:672
  private[this] val controllers_Simul_apiList75064_route = Route("GET",
    PathPattern(List(StaticPart("api/simul")))
  )

  // @LINE:673
  private[this] val controllers_Api_status75065_route = Route("GET",
    PathPattern(List(StaticPart("api/status")))
  )

  // @LINE:674
  private[this] val controllers_Api_usersStatus75066_route = Route("GET",
    PathPattern(List(StaticPart("api/users/status")))
  )

  // @LINE:675
  private[this] val controllers_Api_crosstable75067_route = Route("GET",
    PathPattern(List(StaticPart("api/crosstable/"), DynamicPart("u1", """[^/]+""",true), StaticPart("/"), DynamicPart("u2", """[^/]+""",true)))
  )

  // @LINE:676
  private[this] val controllers_Api_gamesByUsersStream75068_route = Route("POST",
    PathPattern(List(StaticPart("api/stream/games-by-users")))
  )

  // @LINE:677
  private[this] val controllers_Api_gamesByIdsStream75069_route = Route("POST",
    PathPattern(List(StaticPart("api/stream/games/"), DynamicPart("streamId", """[^/]+""",true)))
  )

  // @LINE:678
  private[this] val controllers_Api_gamesByIdsStreamAddIds75070_route = Route("POST",
    PathPattern(List(StaticPart("api/stream/games/"), DynamicPart("streamId", """[^/]+""",true), StaticPart("/add")))
  )

  // @LINE:679
  private[this] val controllers_Api_eventStream75071_route = Route("GET",
    PathPattern(List(StaticPart("api/stream/event")))
  )

  // @LINE:680
  private[this] val controllers_Api_moveStream75072_route = Route("GET",
    PathPattern(List(StaticPart("api/stream/game/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:681
  private[this] val controllers_Account_apiMe75073_route = Route("GET",
    PathPattern(List(StaticPart("api/account")))
  )

  // @LINE:682
  private[this] val controllers_Account_apiNowPlaying75074_route = Route("GET",
    PathPattern(List(StaticPart("api/account/playing")))
  )

  // @LINE:683
  private[this] val controllers_Account_apiEmail75075_route = Route("GET",
    PathPattern(List(StaticPart("api/account/email")))
  )

  // @LINE:684
  private[this] val controllers_Account_apiKid75076_route = Route("GET",
    PathPattern(List(StaticPart("api/account/kid")))
  )

  // @LINE:685
  private[this] val controllers_Account_apiKidPost75077_route = Route("POST",
    PathPattern(List(StaticPart("api/account/kid")))
  )

  // @LINE:686
  private[this] val controllers_Pref_apiGet75078_route = Route("GET",
    PathPattern(List(StaticPart("api/account/preferences")))
  )

  // @LINE:687
  private[this] val controllers_Challenge_apiList75079_route = Route("GET",
    PathPattern(List(StaticPart("api/challenge")))
  )

  // @LINE:688
  private[this] val controllers_Setup_apiAi75080_route = Route("POST",
    PathPattern(List(StaticPart("api/challenge/ai")))
  )

  // @LINE:689
  private[this] val controllers_Challenge_openCreate75081_route = Route("POST",
    PathPattern(List(StaticPart("api/challenge/open")))
  )

  // @LINE:690
  private[this] val controllers_Challenge_apiCreate75082_route = Route("POST",
    PathPattern(List(StaticPart("api/challenge/"), DynamicPart("user", """[^/]+""",true)))
  )

  // @LINE:691
  private[this] val controllers_Challenge_apiAccept75083_route = Route("POST",
    PathPattern(List(StaticPart("api/challenge/"), DynamicPart("id", """\w{8}""",false), StaticPart("/accept")))
  )

  // @LINE:692
  private[this] val controllers_Challenge_apiDecline75084_route = Route("POST",
    PathPattern(List(StaticPart("api/challenge/"), DynamicPart("id", """\w{8}""",false), StaticPart("/decline")))
  )

  // @LINE:693
  private[this] val controllers_Challenge_apiCancel75085_route = Route("POST",
    PathPattern(List(StaticPart("api/challenge/"), DynamicPart("id", """\w{8}""",false), StaticPart("/cancel")))
  )

  // @LINE:694
  private[this] val controllers_Challenge_apiStartClocks75086_route = Route("POST",
    PathPattern(List(StaticPart("api/challenge/"), DynamicPart("id", """\w{8}""",false), StaticPart("/start-clocks")))
  )

  // @LINE:695
  private[this] val controllers_Round_apiAddTime75087_route = Route("POST",
    PathPattern(List(StaticPart("api/round/"), DynamicPart("id", """\w{8}""",false), StaticPart("/add-time/"), DynamicPart("seconds", """[^/]+""",true)))
  )

  // @LINE:696
  private[this] val controllers_Api_cloudEval75088_route = Route("GET",
    PathPattern(List(StaticPart("api/cloud-eval")))
  )

  // @LINE:697
  private[this] val controllers_RelayTour_apiIndex75089_route = Route("GET",
    PathPattern(List(StaticPart("api/broadcast")))
  )

  // @LINE:698
  private[this] val controllers_Importer_apiSendGame75090_route = Route("POST",
    PathPattern(List(StaticPart("api/import")))
  )

  // @LINE:699
  private[this] val controllers_BulkPairing_list75091_route = Route("GET",
    PathPattern(List(StaticPart("api/bulk-pairing")))
  )

  // @LINE:700
  private[this] val controllers_BulkPairing_create75092_route = Route("POST",
    PathPattern(List(StaticPart("api/bulk-pairing")))
  )

  // @LINE:701
  private[this] val controllers_BulkPairing_delete75093_route = Route("DELETE",
    PathPattern(List(StaticPart("api/bulk-pairing/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:702
  private[this] val controllers_BulkPairing_startClocks75094_route = Route("POST",
    PathPattern(List(StaticPart("api/bulk-pairing/"), DynamicPart("id", """[^/]+""",true), StaticPart("/start-clocks")))
  )

  // @LINE:704
  private[this] val controllers_Game_apiExportByUser75095_route = Route("GET",
    PathPattern(List(StaticPart("api/games/user/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:705
  private[this] val controllers_Game_apiExportByUserImportedGames75096_route = Route("GET",
    PathPattern(List(StaticPart("api/games/user/"), DynamicPart("username", """[^/]+""",true), StaticPart("/imports")))
  )

  // @LINE:708
  private[this] val controllers_Analyse_externalEngineList75097_route = Route("GET",
    PathPattern(List(StaticPart("api/external-engine")))
  )

  // @LINE:709
  private[this] val controllers_Analyse_externalEngineCreate75098_route = Route("POST",
    PathPattern(List(StaticPart("api/external-engine")))
  )

  // @LINE:710
  private[this] val controllers_Analyse_externalEngineShow75099_route = Route("GET",
    PathPattern(List(StaticPart("api/external-engine/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:711
  private[this] val controllers_Analyse_externalEngineUpdate75100_route = Route("PUT",
    PathPattern(List(StaticPart("api/external-engine/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:712
  private[this] val controllers_Analyse_externalEngineDelete75101_route = Route("DELETE",
    PathPattern(List(StaticPart("api/external-engine/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:715
  private[this] val controllers_Api_userGames75102_route = Route("GET",
    PathPattern(List(StaticPart("api/user/"), DynamicPart("name", """[^/]+""",true), StaticPart("/games")))
  )

  // @LINE:718
  private[this] val controllers_PlayApi_botGameStream75103_route = Route("GET",
    PathPattern(List(StaticPart("api/bot/game/stream/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:719
  private[this] val controllers_PlayApi_botMove75104_route = Route("POST",
    PathPattern(List(StaticPart("api/bot/game/"), DynamicPart("id", """[^/]+""",true), StaticPart("/move/"), DynamicPart("uci", """[^/]+""",true)))
  )

  // @LINE:720
  private[this] val controllers_PlayApi_botOnlineApi75105_route = Route("GET",
    PathPattern(List(StaticPart("api/bot/online")))
  )

  // @LINE:721
  private[this] val controllers_PlayApi_botCommand75106_route = Route("POST",
    PathPattern(List(StaticPart("api/bot/"), DynamicPart("cmd", """.+""",false)))
  )

  // @LINE:722
  private[this] val controllers_PlayApi_botCommandGet75107_route = Route("GET",
    PathPattern(List(StaticPart("api/bot/"), DynamicPart("cmd", """.+""",false)))
  )

  // @LINE:726
  private[this] val controllers_PlayApi_boardGameStream75108_route = Route("GET",
    PathPattern(List(StaticPart("api/board/game/stream/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:727
  private[this] val controllers_PlayApi_boardMove75109_route = Route("POST",
    PathPattern(List(StaticPart("api/board/game/"), DynamicPart("id", """[^/]+""",true), StaticPart("/move/"), DynamicPart("uci", """[^/]+""",true)))
  )

  // @LINE:728
  private[this] val controllers_Setup_boardApiHook75110_route = Route("POST",
    PathPattern(List(StaticPart("api/board/seek")))
  )

  // @LINE:729
  private[this] val controllers_PlayApi_boardCommandPost75111_route = Route("POST",
    PathPattern(List(StaticPart("api/board/"), DynamicPart("cmd", """.+""",false)))
  )

  // @LINE:730
  private[this] val controllers_PlayApi_boardCommandGet75112_route = Route("GET",
    PathPattern(List(StaticPart("api/board/"), DynamicPart("cmd", """.+""",false)))
  )

  // @LINE:775
  private[this] val controllers_OAuth_tokenApply75113_route = Route("POST",
    PathPattern(List(StaticPart("api/token")))
  )

  // @LINE:776
  private[this] val controllers_OAuth_tokenRevoke75114_route = Route("DELETE",
    PathPattern(List(StaticPart("api/token")))
  )

  // @LINE:781
  private[this] val controllers_OAuth_challengeTokens75115_route = Route("POST",
    PathPattern(List(StaticPart("api/token/admin-challenge")))
  )

  // @LINE:782
  private[this] val controllers_OAuth_testTokens75116_route = Route("POST",
    PathPattern(List(StaticPart("api/token/test")))
  )


  // @LINE:799
  private[this] val controllers_Main_getFishnet76000_route = Route("GET",
    PathPattern(List(StaticPart("get-fishnet")))
  )


  // @LINE:500
  private[this] val controllers_Auth_signup77000_route = Route("GET",
    PathPattern(List(StaticPart("signup")))
  )

  // @LINE:501
  private[this] val controllers_Auth_signupPost77001_route = Route("POST",
    PathPattern(List(StaticPart("signup")))
  )

  // @LINE:503
  private[this] val controllers_Auth_checkYourEmail77002_route = Route("GET",
    PathPattern(List(StaticPart("signup/check-your-email")))
  )

  // @LINE:504
  private[this] val controllers_Auth_fixEmail77003_route = Route("POST",
    PathPattern(List(StaticPart("signup/fix-email")))
  )

  // @LINE:505
  private[this] val controllers_Auth_signupConfirmEmail77004_route = Route("GET",
    PathPattern(List(StaticPart("signup/confirm/"), DynamicPart("token", """[^/]+""",true)))
  )


  // @LINE:808
  private[this] val controllers_Dev_command78000_route = Route("POST",
    PathPattern(List(StaticPart("cli")))
  )


  // @LINE:495
  private[this] val controllers_Auth_login79000_route = Route("GET",
    PathPattern(List(StaticPart("login")))
  )

  // @LINE:496
  private[this] val controllers_Auth_authenticate79001_route = Route("POST",
    PathPattern(List(StaticPart("login")))
  )


  // @LINE:818
  private[this] val controllers_Page_tos80000_route = Route("GET",
    PathPattern(List(StaticPart("terms-of-service")))
  )


  // @LINE:492
  private[this] val controllers_I18n_select81000_route = Route("POST",
    PathPattern(List(StaticPart("translation/select")))
  )


  // @LINE:27
  private[this] val controllers_Game_bookmark82000_route = Route("POST",
    PathPattern(List(StaticPart("bookmark/"), DynamicPart("gameId", """\w{8}""",false)))
  )


  // @LINE:444
  private[this] val controllers_Game_exportOne83000_route = Route("GET",
    PathPattern(List(StaticPart("game/export/"), DynamicPart("gameId", """\w{8}""",false)))
  )

  // @LINE:445
  private[this] val controllers_Game_exportOne83001_route = Route("GET",
    PathPattern(List(StaticPart("game/export/"), DynamicPart("gameId", """\w{8}""",false), StaticPart(".pgn")))
  )

  // @LINE:446
  private[this] val controllers_Export_legacyGameThumbnail83002_route = Route("GET",
    PathPattern(List(StaticPart("game/export/png/"), DynamicPart("gameId", """\w{8}""",false), StaticPart(".png")))
  )

  // @LINE:447
  private[this] val controllers_Export_gameThumbnail83003_route = Route("GET",
    PathPattern(List(StaticPart("game/export/gif/thumbnail/"), DynamicPart("gameId", """\w{8}""",false), StaticPart(".gif")))
  )

  // @LINE:448
  private[this] val controllers_Export_gif83004_route = Route("GET",
    PathPattern(List(StaticPart("game/export/gif/"), DynamicPart("gameId", """\w{8}""",false), StaticPart(".gif")))
  )

  // @LINE:449
  private[this] val controllers_Export_gif83005_route = Route("GET",
    PathPattern(List(StaticPart("game/export/gif/"), DynamicPart("color", """white|black""",false), StaticPart("/"), DynamicPart("gameId", """\w{8}""",false), StaticPart(".gif")))
  )


  // @LINE:796
  private[this] val controllers_Main_mobile84000_route = Route("GET",
    PathPattern(List(StaticPart("mobile")))
  )

  // @LINE:813
  private[this] val controllers_Push_mobileRegister84001_route = Route("POST",
    PathPattern(List(StaticPart("mobile/register/"), DynamicPart("platform", """[^/]+""",true), StaticPart("/"), DynamicPart("deviceId", """[^/]+""",true)))
  )

  // @LINE:814
  private[this] val controllers_Push_mobileUnregister84002_route = Route("POST",
    PathPattern(List(StaticPart("mobile/unregister")))
  )


  // @LINE:824
  private[this] val controllers_Page_loneBookmark85000_route = Route("GET",
    PathPattern(List(StaticPart("how-to-cheat")))
  )


  // @LINE:179
  private[this] val controllers_Racer_home86000_route = Route("GET",
    PathPattern(List(StaticPart("racer")))
  )

  // @LINE:180
  private[this] val controllers_Racer_create86001_route = Route("POST",
    PathPattern(List(StaticPart("racer")))
  )

  // @LINE:182
  private[this] val controllers_Racer_show86002_route = Route("GET",
    PathPattern(List(StaticPart("racer/"), DynamicPart("id", """[^/]+""",true)))
  )

  // @LINE:183
  private[this] val controllers_Racer_rematch86003_route = Route("GET",
    PathPattern(List(StaticPart("racer/"), DynamicPart("id", """[^/]+""",true), StaticPart("/rematch")))
  )

  // @LINE:184
  private[this] val controllers_Racer_lobby86004_route = Route("POST",
    PathPattern(List(StaticPart("racer/lobby")))
  )


  // @LINE:453
  private[this] val controllers_Fishnet_acquire87000_route = Route("POST",
    PathPattern(List(StaticPart("fishnet/acquire")))
  )

  // @LINE:454
  private[this] val controllers_Fishnet_analysis87001_route = Route("POST",
    PathPattern(List(StaticPart("fishnet/analysis/"), DynamicPart("workId", """\w{8}""",false)))
  )

  // @LINE:455
  private[this] val controllers_Fishnet_abort87002_route = Route("POST",
    PathPattern(List(StaticPart("fishnet/abort/"), DynamicPart("workId", """\w{8}""",false)))
  )

  // @LINE:456
  private[this] val controllers_Fishnet_keyExists87003_route = Route("GET",
    PathPattern(List(StaticPart("fishnet/key/"), DynamicPart("key", """\w{8}""",false)))
  )

  // @LINE:457
  private[this] val controllers_Fishnet_status87004_route = Route("GET",
    PathPattern(List(StaticPart("fishnet/status")))
  )


  // @LINE:19
  private[this] val controllers_Search_index88000_route = Route("GET",
    PathPattern(List(StaticPart("games/search")))
  )

  // @LINE:22
  private[this] val controllers_Game_exportByIds88001_route = Route("POST",
    PathPattern(List(StaticPart("games/export/_ids")))
  )

  // @LINE:24
  private[this] val controllers_Game_exportByUser88002_route = Route("GET",
    PathPattern(List(StaticPart("games/export/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:36
  private[this] val controllers_Tv_games88003_route = Route("GET",
    PathPattern(List(StaticPart("games")))
  )

  // @LINE:37
  private[this] val controllers_Tv_gamesChannel88004_route = Route("GET",
    PathPattern(List(StaticPart("games/"), DynamicPart("chanKey", """[^/]+""",true)))
  )

  // @LINE:38
  private[this] val controllers_Tv_gameChannelReplacement88005_route = Route("GET",
    PathPattern(List(StaticPart("games/"), DynamicPart("chanKey", """[^/]+""",true), StaticPart("/replacement/"), DynamicPart("gameId", """\w{8}""",false)))
  )


  // @LINE:760
  private[this] val controllers_Tutor_home89000_route = Route("GET",
    PathPattern(List(StaticPart("tutor")))
  )

  // @LINE:761
  private[this] val controllers_Tutor_user89001_route = Route("GET",
    PathPattern(List(StaticPart("tutor/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:762
  private[this] val controllers_Tutor_refresh89002_route = Route("POST",
    PathPattern(List(StaticPart("tutor/"), DynamicPart("username", """[^/]+""",true), StaticPart("/refresh")))
  )

  // @LINE:763
  private[this] val controllers_Tutor_perf89003_route = Route("GET",
    PathPattern(List(StaticPart("tutor/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("perf", """[^/]+""",true)))
  )

  // @LINE:764
  private[this] val controllers_Tutor_openings89004_route = Route("GET",
    PathPattern(List(StaticPart("tutor/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("perf", """[^/]+""",true), StaticPart("/opening")))
  )

  // @LINE:765
  private[this] val controllers_Tutor_opening89005_route = Route("GET",
    PathPattern(List(StaticPart("tutor/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("perf", """[^/]+""",true), StaticPart("/opening/"), DynamicPart("color", """[^/]+""",true), StaticPart("/"), DynamicPart("opening", """[^/]+""",true)))
  )

  // @LINE:766
  private[this] val controllers_Tutor_phases89006_route = Route("GET",
    PathPattern(List(StaticPart("tutor/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("perf", """[^/]+""",true), StaticPart("/phase")))
  )

  // @LINE:767
  private[this] val controllers_Tutor_time89007_route = Route("GET",
    PathPattern(List(StaticPart("tutor/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("perf", """[^/]+""",true), StaticPart("/time")))
  )


  // @LINE:194
  private[this] val controllers_Study_allDefault90000_route = Route("GET",
    PathPattern(List(StaticPart("study")))
  )

  // @LINE:195
  private[this] val controllers_Study_staffPicks90001_route = Route("GET",
    PathPattern(List(StaticPart("study/staff-picks")))
  )

  // @LINE:196
  private[this] val controllers_Study_all90002_route = Route("GET",
    PathPattern(List(StaticPart("study/all/"), DynamicPart("order", """[^/]+""",true)))
  )

  // @LINE:197
  private[this] val controllers_Study_mine90003_route = Route("GET",
    PathPattern(List(StaticPart("study/mine/"), DynamicPart("order", """[^/]+""",true)))
  )

  // @LINE:198
  private[this] val controllers_Study_mineMember90004_route = Route("GET",
    PathPattern(List(StaticPart("study/member/"), DynamicPart("order", """[^/]+""",true)))
  )

  // @LINE:199
  private[this] val controllers_Study_minePublic90005_route = Route("GET",
    PathPattern(List(StaticPart("study/public/"), DynamicPart("order", """[^/]+""",true)))
  )

  // @LINE:200
  private[this] val controllers_Study_minePrivate90006_route = Route("GET",
    PathPattern(List(StaticPart("study/private/"), DynamicPart("order", """[^/]+""",true)))
  )

  // @LINE:201
  private[this] val controllers_Study_mineLikes90007_route = Route("GET",
    PathPattern(List(StaticPart("study/likes/"), DynamicPart("order", """[^/]+""",true)))
  )

  // @LINE:202
  private[this] val controllers_Study_byOwnerDefault90008_route = Route("GET",
    PathPattern(List(StaticPart("study/by/"), DynamicPart("username", """[^/]+""",true)))
  )

  // @LINE:203
  private[this] val controllers_Study_exportPgn90009_route = Route("GET",
    PathPattern(List(StaticPart("study/by/"), DynamicPart("username", """[^/]+""",true), StaticPart("/export.pgn")))
  )

  // @LINE:204
  private[this] val controllers_Study_byOwner90010_route = Route("GET",
    PathPattern(List(StaticPart("study/by/"), DynamicPart("username", """[^/]+""",true), StaticPart("/"), DynamicPart("order", """[^/]+""",true)))
  )

  // @LINE:205
  private[this] val controllers_Study_search90011_route = Route("GET",
    PathPattern(List(StaticPart("study/search")))
  )

  // @LINE:206
  private[this] val controllers_Study_show90012_route = Route("GET",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false)))
  )

  // @LINE:207
  private[this] val controllers_Study_create90013_route = Route("POST",
    PathPattern(List(StaticPart("study")))
  )

  // @LINE:208
  private[this] val controllers_Study_createAs90014_route = Route("POST",
    PathPattern(List(StaticPart("study/as")))
  )

  // @LINE:209
  private[this] val controllers_Study_pgn90015_route = Route("GET",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart(".pgn")))
  )

  // @LINE:210
  private[this] val controllers_Study_chapterPgn90016_route = Route("GET",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/"), DynamicPart("chapterId", """\w{8}""",false), StaticPart(".pgn")))
  )

  // @LINE:211
  private[this] val controllers_Study_chapterGif90017_route = Route("GET",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/"), DynamicPart("chapterId", """\w{8}""",false), StaticPart(".gif")))
  )

  // @LINE:212
  private[this] val controllers_Study_delete90018_route = Route("POST",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/delete")))
  )

  // @LINE:213
  private[this] val controllers_Study_cloneStudy90019_route = Route("GET",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/clone")))
  )

  // @LINE:214
  private[this] val controllers_Study_cloneApply90020_route = Route("POST",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/cloneApply")))
  )

  // @LINE:215
  private[this] val controllers_Study_chapter90021_route = Route("GET",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/"), DynamicPart("chapterId", """\w{8}""",false)))
  )

  // @LINE:216
  private[this] val controllers_Study_chapterMeta90022_route = Route("GET",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/"), DynamicPart("chapterId", """\w{8}""",false), StaticPart("/meta")))
  )

  // @LINE:217
  private[this] val controllers_Study_embed90023_route = Route("GET",
    PathPattern(List(StaticPart("study/embed/"), DynamicPart("id", """\w{8}""",false), StaticPart("/"), DynamicPart("chapterId", """\w{8}""",false)))
  )

  // @LINE:218
  private[this] val controllers_Study_clearChat90024_route = Route("POST",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/clear-chat")))
  )

  // @LINE:219
  private[this] val controllers_Study_importPgn90025_route = Route("POST",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/import-pgn")))
  )

  // @LINE:220
  private[this] val controllers_Study_multiBoard90026_route = Route("GET",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/multi-board")))
  )

  // @LINE:221
  private[this] val controllers_Study_admin90027_route = Route("POST",
    PathPattern(List(StaticPart("study/"), DynamicPart("id", """\w{8}""",false), StaticPart("/admin")))
  )

  // @LINE:222
  private[this] val controllers_Study_topics90028_route = Route("GET",
    PathPattern(List(StaticPart("study/topic")))
  )

  // @LINE:223
  private[this] val controllers_Study_setTopics90029_route = Route("POST",
    PathPattern(List(StaticPart("study/topic")))
  )

  // @LINE:224
  private[this] val controllers_Study_byTopic90030_route = Route("GET",
    PathPattern(List(StaticPart("study/topic/"), DynamicPart("topic", """[^/]+""",true), StaticPart("/"), DynamicPart("order", """[^/]+""",true)))
  )

  // @LINE:225
  private[this] val controllers_Study_topicAutocomplete90031_route = Route("GET",
    PathPattern(List(StaticPart("study/topic/autocomplete")))
  )

  // @LINE:226
  private[this] val controllers_Study_glyphs90032_route = Route("GET",
    PathPattern(List(StaticPart("study/glyphs/"), DynamicPart("lang", """[^/]+""",true), StaticPart(".json")))
  )


  // @LINE:274
  private[this] val controllers_Practice_index91000_route = Route("GET",
    PathPattern(List(StaticPart("practice")))
  )

  // @LINE:275
  private[this] val controllers_Practice_chapter91001_route = Route("GET",
    PathPattern(List(StaticPart("practice/load/"), DynamicPart("studyId", """[^/]+""",true), StaticPart("/"), DynamicPart("chapterId", """[^/]+""",true)))
  )

  // @LINE:276
  private[this] val controllers_Practice_config91002_route = Route("GET",
    PathPattern(List(StaticPart("practice/config")))
  )

  // @LINE:277
  private[this] val controllers_Practice_configSave91003_route = Route("POST",
    PathPattern(List(StaticPart("practice/config")))
  )

  // @LINE:278
  private[this] val controllers_Practice_reset91004_route = Route("POST",
    PathPattern(List(StaticPart("practice/reset")))
  )

  // @LINE:279
  private[this] val controllers_Practice_showSection91005_route = Route("GET",
    PathPattern(List(StaticPart("practice/"), DynamicPart("sectionId", """[^/]+""",true)))
  )

  // @LINE:280
  private[this] val controllers_Practice_showStudySlug91006_route = Route("GET",
    PathPattern(List(StaticPart("practice/"), DynamicPart("sectionId", """[^/]+""",true), StaticPart("/"), DynamicPart("studySlug", """[^/]+""",true)))
  )

  // @LINE:281
  private[this] val controllers_Practice_show91007_route = Route("GET",
    PathPattern(List(StaticPart("practice/"), DynamicPart("sectionId", """[^/]+""",true), StaticPart("/"), DynamicPart("studySlug", """[^/]+""",true), StaticPart("/"), DynamicPart("studyId", """[^/]+""",true)))
  )

  // @LINE:282
  private[this] val controllers_Practice_showChapter91008_route = Route("GET",
    PathPattern(List(StaticPart("practice/"), DynamicPart("sectionId", """[^/]+""",true), StaticPart("/"), DynamicPart("studySlug", """[^/]+""",true), StaticPart("/"), DynamicPart("studyId", """[^/]+""",true), StaticPart("/"), DynamicPart("chapterId", """[^/]+""",true)))
  )

  // @LINE:283
  private[this] val controllers_Practice_complete91009_route = Route("POST",
    PathPattern(List(StaticPart("practice/complete/"), DynamicPart("chapterId", """[^/]+""",true), StaticPart("/"), DynamicPart("moves", """[^/]+""",true)))
  )


  // @LINE:465
  private[this] val controllers_Setup_ai92000_route = Route("POST",
    PathPattern(List(StaticPart("setup/ai")))
  )

  // @LINE:466
  private[this] val controllers_Setup_friend92001_route = Route("POST",
    PathPattern(List(StaticPart("setup/friend")))
  )

  // @LINE:467
  private[this] val controllers_Setup_like92002_route = Route("POST",
    PathPattern(List(StaticPart("setup/hook/"), DynamicPart("sri", """[^/]+""",true), StaticPart("/like/"), DynamicPart("gameId", """[^/]+""",true)))
  )

  // @LINE:468
  private[this] val controllers_Setup_hook92003_route = Route("POST",
    PathPattern(List(StaticPart("setup/hook/"), DynamicPart("sri", """[^/]+""",true)))
  )

  // @LINE:469
  private[this] val controllers_Setup_filterForm92004_route = Route("GET",
    PathPattern(List(StaticPart("setup/filter")))
  )

  // @LINE:470
  private[this] val controllers_Setup_validateFen92005_route = Route("GET",
    PathPattern(List(StaticPart("setup/validate-fen")))
  )


  // @LINE:770
  private[this] val controllers_OAuth_authorize93000_route = Route("GET",
    PathPattern(List(StaticPart("oauth")))
  )

  // @LINE:771
  private[this] val controllers_OAuth_legacyTokenApply93001_route = Route("POST",
    PathPattern(List(StaticPart("oauth")))
  )

  // @LINE:772
  private[this] val controllers_OAuth_legacyAuthorize93002_route = Route("GET",
    PathPattern(List(StaticPart("oauth/authorize")))
  )

  // @LINE:773
  private[this] val controllers_OAuth_authorizeApply93003_route = Route("POST",
    PathPattern(List(StaticPart("oauth/authorize")))
  )

  // @LINE:774
  private[this] val controllers_OAuth_revokeClient93004_route = Route("POST",
    PathPattern(List(StaticPart("oauth/revoke-client")))
  )


  // @LINE:506
  private[this] val controllers_Auth_passwordReset94000_route = Route("GET",
    PathPattern(List(StaticPart("password/reset")))
  )

  // @LINE:507
  private[this] val controllers_Auth_passwordResetApply94001_route = Route("POST",
    PathPattern(List(StaticPart("password/reset/send")))
  )

  // @LINE:508
  private[this] val controllers_Auth_passwordResetSent94002_route = Route("GET",
    PathPattern(List(StaticPart("password/reset/sent/"), DynamicPart("email", """[^/]+""",true)))
  )

  // @LINE:509
  private[this] val controllers_Auth_passwordResetConfirm94003_route = Route("GET",
    PathPattern(List(StaticPart("password/reset/confirm/"), DynamicPart("token", """[^/]+""",true)))
  )

  // @LINE:510
  private[this] val controllers_Auth_passwordResetConfirmApply94004_route = Route("POST",
    PathPattern(List(StaticPart("password/reset/confirm/"), DynamicPart("token", """[^/]+""",true)))
  )


  // @LINE:800
  private[this] val controllers_Main_costs95000_route = Route("GET",
    PathPattern(List(StaticPart("costs")))
  )


  // @LINE:324
  private[this] val controllers_Round_next96000_route = Route("GET",
    PathPattern(List(StaticPart("round-next/"), DynamicPart("gameId", """\w{8}""",false)))
  )


  // @LINE:325
  private[this] val controllers_Round_whatsNext97000_route = Route("GET",
    PathPattern(List(StaticPart("whats-next/"), DynamicPart("fullId", """\w{12}""",false)))
  )


  val pathRouters: Map[String, PartialFunction[RequestHeader, Handler]] = Map(
    
      "blog.txt" -> {
        
          // @LINE:112
          case controllers_Blog_sitemapTxt0_route(params@_) =>
            named("Blog.sitemapTxt") {
              call { 
                  Blog_37.sitemapTxt
              }
            }
        
      },
    
      "notify" -> {
        
          // @LINE:482
          case controllers_Notify_recent1000_route(params@_) =>
            named("Notify.recent") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Notify_64.recent(page)
              }
            }
        
          // @LINE:483
          case controllers_Notify_clear1001_route(params@_) =>
            named("Notify.clear") {
              call { 
                  Notify_64.clear
              }
            }
        
      },
    
      "" -> {
        
          // @LINE:4
          case controllers_Lobby_home2000_route(params@_) =>
            named("Lobby.home") {
              call { 
                  Lobby_55.home
              }
            }
        
          // @LINE:9
          case controllers_Lobby_homeLang2001_route(params@_) =>
            named("Lobby.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Lobby_55.homeLang(lang)
              }
            }
        
          // @LINE:30
          case controllers_Tv_indexLang2002_route(params@_) =>
            named("Tv.indexLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Tv_17.indexLang(lang)
              }
            }
        
          // @LINE:116
          case controllers_Ublog_communityLang2003_route(params@_) =>
            named("Ublog.communityLang") {
              call(params.fromPath[String]("lang", None), params.fromQuery[Int]("page", Some(1))) { (lang, page) =>
                  Ublog_4.communityLang(lang, page)
              }
            }
        
          // @LINE:133
          case controllers_Coordinate_homeLang2004_route(params@_) =>
            named("Coordinate.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Coordinate_3.homeLang(lang)
              }
            }
        
          // @LINE:162
          case controllers_Puzzle_homeLang2005_route(params@_) =>
            named("Puzzle.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Puzzle_48.homeLang(lang)
              }
            }
        
          // @LINE:163
          case controllers_Puzzle_themesLang2006_route(params@_) =>
            named("Puzzle.themesLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Puzzle_48.themesLang(lang)
              }
            }
        
          // @LINE:164
          case controllers_Puzzle_showLang2007_route(params@_) =>
            named("Puzzle.showLang") {
              call(params.fromPath[String]("lang", None), params.fromPath[String]("angleOrId", None)) { (lang, angleOrId) =>
                  Puzzle_48.showLang(lang, angleOrId)
              }
            }
        
          // @LINE:168
          case controllers_Puzzle_streakLang2008_route(params@_) =>
            named("Puzzle.streakLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Puzzle_48.streakLang(lang)
              }
            }
        
          // @LINE:176
          case controllers_Storm_homeLang2009_route(params@_) =>
            named("Storm.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Storm_35.homeLang(lang)
              }
            }
        
          // @LINE:185
          case controllers_Racer_homeLang2010_route(params@_) =>
            named("Racer.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Racer_45.homeLang(lang)
              }
            }
        
          // @LINE:227
          case controllers_Study_homeLang2011_route(params@_) =>
            named("Study.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Study_60.homeLang(lang)
              }
            }
        
          // @LINE:256
          case controllers_Learn_indexLang2012_route(params@_) =>
            named("Learn.indexLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Learn_41.indexLang(lang)
              }
            }
        
          // @LINE:300
          case controllers_Round_watcher2013_route(params@_) =>
            named("Round.watcher") {
              call(params.fromPath[String]("gameId", None), Param[String]("color", Right("white"))) { (gameId, color) =>
                  Round_31.watcher(gameId, color)
              }
            }
        
          // @LINE:301
          case controllers_Round_watcher2014_route(params@_) =>
            named("Round.watcher") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("color", None)) { (gameId, color) =>
                  Round_31.watcher(gameId, color)
              }
            }
        
          // @LINE:302
          case controllers_Round_player2015_route(params@_) =>
            named("Round.player") {
              call(params.fromPath[String]("fullId", None)) { (fullId) =>
                  Round_31.player(fullId)
              }
            }
        
          // @LINE:303
          case controllers_Round_sides2016_route(params@_) =>
            named("Round.sides") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("color", None)) { (gameId, color) =>
                  Round_31.sides(gameId, color)
              }
            }
        
          // @LINE:304
          case controllers_Round_continue2017_route(params@_) =>
            named("Round.continue") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("mode", None)) { (gameId, mode) =>
                  Round_31.continue(gameId, mode)
              }
            }
        
          // @LINE:305
          case controllers_Round_readNote2018_route(params@_) =>
            named("Round.readNote") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Round_31.readNote(gameId)
              }
            }
        
          // @LINE:306
          case controllers_Round_writeNote2019_route(params@_) =>
            named("Round.writeNote") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Round_31.writeNote(gameId)
              }
            }
        
          // @LINE:307
          case controllers_Round_mini2020_route(params@_) =>
            named("Round.mini") {
              call(params.fromPath[String]("gameId", None), Param[String]("color", Right("white"))) { (gameId, color) =>
                  Round_31.mini(gameId, color)
              }
            }
        
          // @LINE:308
          case controllers_Round_mini2021_route(params@_) =>
            named("Round.mini") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("color", None)) { (gameId, color) =>
                  Round_31.mini(gameId, color)
              }
            }
        
          // @LINE:309
          case controllers_Round_miniFullId2022_route(params@_) =>
            named("Round.miniFullId") {
              call(params.fromPath[String]("fullId", None)) { (fullId) =>
                  Round_31.miniFullId(fullId)
              }
            }
        
          // @LINE:310
          case controllers_Editor_game2023_route(params@_) =>
            named("Editor.game") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Editor_9.game(gameId)
              }
            }
        
          // @LINE:311
          case controllers_UserAnalysis_game2024_route(params@_) =>
            named("UserAnalysis.game") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("color", None)) { (gameId, color) =>
                  UserAnalysis_40.game(gameId, color)
              }
            }
        
          // @LINE:312
          case controllers_UserAnalysis_forecasts2025_route(params@_) =>
            named("UserAnalysis.forecasts") {
              call(params.fromPath[String]("fullId", None)) { (fullId) =>
                  UserAnalysis_40.forecasts(fullId)
              }
            }
        
          // @LINE:313
          case controllers_UserAnalysis_forecastsOnMyTurn2026_route(params@_) =>
            named("UserAnalysis.forecastsOnMyTurn") {
              call(params.fromPath[String]("fullId", None), params.fromPath[String]("uci", None)) { (fullId, uci) =>
                  UserAnalysis_40.forecastsOnMyTurn(fullId, uci)
              }
            }
        
          // @LINE:314
          case controllers_Round_resign2027_route(params@_) =>
            named("Round.resign") {
              call(params.fromPath[String]("fullId", None)) { (fullId) =>
                  Round_31.resign(fullId)
              }
            }
        
          // @LINE:322
          case controllers_Game_delete2028_route(params@_) =>
            named("Game.delete") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Game_5.delete(gameId)
              }
            }
        
          // @LINE:354
          case controllers_Tournament_homeLang2029_route(params@_) =>
            named("Tournament.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Tournament_2.homeLang(lang)
              }
            }
        
          // @LINE:380
          case controllers_Swiss_homeLang2030_route(params@_) =>
            named("Swiss.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Swiss_29.homeLang(lang)
              }
            }
        
          // @LINE:397
          case controllers_Simul_homeLang2031_route(params@_) =>
            named("Simul.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Simul_52.homeLang(lang)
              }
            }
        
          // @LINE:442
          case controllers_Analyse_requestAnalysis2032_route(params@_) =>
            named("Analyse.requestAnalysis") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Analyse_25.requestAnalysis(gameId)
              }
            }
        
          // @LINE:497
          case controllers_Auth_loginLang2033_route(params@_) =>
            named("Auth.loginLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Auth_12.loginLang(lang)
              }
            }
        
          // @LINE:502
          case controllers_Auth_signupLang2034_route(params@_) =>
            named("Auth.signupLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Auth_12.signupLang(lang)
              }
            }
        
          // @LINE:617
          case controllers_Coach_homeLang2035_route(params@_) =>
            named("Coach.homeLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Coach_56.homeLang(lang)
              }
            }
        
          // @LINE:797
          case controllers_Main_mobileLang2036_route(params@_) =>
            named("Main.mobileLang") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Main_16.mobileLang(lang)
              }
            }
        
          // @LINE:819
          case controllers_Page_menuBookmark2037_route(params@_) =>
            named("Page.menuBookmark") {
              call(params.fromPath[String]("bookmark", None)) { (bookmark) =>
                  Page_6.menuBookmark(bookmark)
              }
            }
        
          // @LINE:853
          case controllers_User_redirect2038_route(params@_) =>
            named("User.redirect") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  User_20.redirect(username)
              }
            }
        
      },
    
      "ublog" -> {
        
          // @LINE:71
          case controllers_Ublog_create3000_route(params@_) =>
            named("Ublog.create") {
              call { 
                  Ublog_4.create
              }
            }
        
          // @LINE:72
          case controllers_Ublog_discuss3001_route(params@_) =>
            named("Ublog.discuss") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Ublog_4.discuss(id)
              }
            }
        
          // @LINE:73
          case controllers_Ublog_redirect3002_route(params@_) =>
            named("Ublog.redirect") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Ublog_4.redirect(id)
              }
            }
        
          // @LINE:74
          case controllers_Ublog_edit3003_route(params@_) =>
            named("Ublog.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Ublog_4.edit(id)
              }
            }
        
          // @LINE:75
          case controllers_Ublog_update3004_route(params@_) =>
            named("Ublog.update") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Ublog_4.update(id)
              }
            }
        
          // @LINE:76
          case controllers_Ublog_delete3005_route(params@_) =>
            named("Ublog.delete") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Ublog_4.delete(id)
              }
            }
        
          // @LINE:77
          case controllers_Ublog_like3006_route(params@_) =>
            named("Ublog.like") {
              call(params.fromPath[String]("id", None), params.fromQuery[Boolean]("v", None)) { (id, v) =>
                  Ublog_4.like(id, v)
              }
            }
        
          // @LINE:78
          case controllers_Ublog_setTier3007_route(params@_) =>
            named("Ublog.setTier") {
              call(params.fromPath[String]("blogId", None)) { (blogId) =>
                  Ublog_4.setTier(blogId)
              }
            }
        
      },
    
      "challenge" -> {
        
          // @LINE:473
          case controllers_Challenge_all4000_route(params@_) =>
            named("Challenge.all") {
              call { 
                  Challenge_32.all
              }
            }
        
          // @LINE:474
          case controllers_Challenge_show4001_route(params@_) =>
            named("Challenge.show") {
              call(params.fromPath[String]("id", None), params.fromQuery[Option[String]]("color", Some(None))) { (id, color) =>
                  Challenge_32.show(id, color)
              }
            }
        
          // @LINE:475
          case controllers_Challenge_accept4002_route(params@_) =>
            named("Challenge.accept") {
              call(params.fromPath[String]("id", None), params.fromQuery[Option[String]]("color", Some(None))) { (id, color) =>
                  Challenge_32.accept(id, color)
              }
            }
        
          // @LINE:476
          case controllers_Challenge_decline4003_route(params@_) =>
            named("Challenge.decline") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Challenge_32.decline(id)
              }
            }
        
          // @LINE:477
          case controllers_Challenge_cancel4004_route(params@_) =>
            named("Challenge.cancel") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Challenge_32.cancel(id)
              }
            }
        
          // @LINE:478
          case controllers_Challenge_toFriend4005_route(params@_) =>
            named("Challenge.toFriend") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Challenge_32.toFriend(id)
              }
            }
        
          // @LINE:479
          case controllers_Challenge_offerRematchForGame4006_route(params@_) =>
            named("Challenge.offerRematchForGame") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Challenge_32.offerRematchForGame(id)
              }
            }
        
      },
    
      "logout" -> {
        
          // @LINE:498
          case controllers_Auth_logoutGet5000_route(params@_) =>
            named("Auth.logoutGet") {
              call { 
                  Auth_12.logoutGet
              }
            }
        
          // @LINE:499
          case controllers_Auth_logout5001_route(params@_) =>
            named("Auth.logout") {
              call { 
                  Auth_12.logout
              }
            }
        
      },
    
      "irwin" -> {
        
          // @LINE:571
          case controllers_Irwin_dashboard6000_route(params@_) =>
            named("Irwin.dashboard") {
              call { 
                  Irwin_46.dashboard
              }
            }
        
          // @LINE:572
          case controllers_Irwin_saveReport6001_route(params@_) =>
            named("Irwin.saveReport") {
              call { 
                  Irwin_46.saveReport
              }
            }
        
      },
    
      "source" -> {
        
          // @LINE:822
          case controllers_Page_source7000_route(params@_) =>
            named("Page.source") {
              call { 
                  Page_6.source
              }
            }
        
      },
    
      "assets" -> {
        
          // @LINE:847
          case controllers_Main_devAsset8000_route(params@_) =>
            named("Main.devAsset") {
              call(params.fromPath[String]("v", None), Param[String]("path", Right("public")), params.fromPath[String]("file", None)) { (v, path, file) =>
                  Main_16.devAsset(v, path, file)
              }
            }
        
          // @LINE:848
          case controllers_ExternalAssets_at8001_route(params@_) =>
            named("ExternalAssets.at") {
              call(Param[String]("path", Right("public")), params.fromPath[String]("file", None)) { (path, file) =>
                  ExternalAssets_44.at(path, file)
              }
            }
        
      },
    
      "learn" -> {
        
          // @LINE:253
          case controllers_Learn_index9000_route(params@_) =>
            named("Learn.index") {
              call { 
                  Learn_41.index
              }
            }
        
          // @LINE:254
          case controllers_Learn_score9001_route(params@_) =>
            named("Learn.score") {
              call { 
                  Learn_41.score
              }
            }
        
          // @LINE:255
          case controllers_Learn_reset9002_route(params@_) =>
            named("Learn.reset") {
              call { 
                  Learn_41.reset
              }
            }
        
      },
    
      "editor.json" -> {
        
          // @LINE:625
          case controllers_Editor_data10000_route(params@_) =>
            named("Editor.data") {
              call { 
                  Editor_9.data
              }
            }
        
      },
    
      "kaladin" -> {
        
          // @LINE:576
          case controllers_Irwin_kaladin11000_route(params@_) =>
            named("Irwin.kaladin") {
              call { 
                  Irwin_46.kaladin
              }
            }
        
      },
    
      "mod" -> {
        
          // @LINE:521
          case controllers_Mod_alt12000_route(params@_) =>
            named("Mod.alt") {
              call(params.fromPath[String]("username", None), params.fromPath[Boolean]("v", None)) { (username, v) =>
                  Mod_58.alt(username, v)
              }
            }
        
          // @LINE:522
          case controllers_Mod_engine12001_route(params@_) =>
            named("Mod.engine") {
              call(params.fromPath[String]("username", None), params.fromPath[Boolean]("v", None)) { (username, v) =>
                  Mod_58.engine(username, v)
              }
            }
        
          // @LINE:523
          case controllers_Mod_booster12002_route(params@_) =>
            named("Mod.booster") {
              call(params.fromPath[String]("username", None), params.fromPath[Boolean]("v", None)) { (username, v) =>
                  Mod_58.booster(username, v)
              }
            }
        
          // @LINE:524
          case controllers_Mod_troll12003_route(params@_) =>
            named("Mod.troll") {
              call(params.fromPath[String]("username", None), params.fromPath[Boolean]("v", None)) { (username, v) =>
                  Mod_58.troll(username, v)
              }
            }
        
          // @LINE:525
          case controllers_Mod_deletePmsAndChats12004_route(params@_) =>
            named("Mod.deletePmsAndChats") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.deletePmsAndChats(username)
              }
            }
        
          // @LINE:526
          case controllers_Mod_warn12005_route(params@_) =>
            named("Mod.warn") {
              call(params.fromPath[String]("username", None), params.fromQuery[String]("subject", None)) { (username, subject) =>
                  Mod_58.warn(username, subject)
              }
            }
        
          // @LINE:527
          case controllers_Mod_kid12006_route(params@_) =>
            named("Mod.kid") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.kid(username)
              }
            }
        
          // @LINE:528
          case controllers_Mod_disableTwoFactor12007_route(params@_) =>
            named("Mod.disableTwoFactor") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.disableTwoFactor(username)
              }
            }
        
          // @LINE:529
          case controllers_Mod_closeAccount12008_route(params@_) =>
            named("Mod.closeAccount") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.closeAccount(username)
              }
            }
        
          // @LINE:530
          case controllers_Mod_reopenAccount12009_route(params@_) =>
            named("Mod.reopenAccount") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.reopenAccount(username)
              }
            }
        
          // @LINE:531
          case controllers_Mod_setTitle12010_route(params@_) =>
            named("Mod.setTitle") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.setTitle(username)
              }
            }
        
          // @LINE:532
          case controllers_Mod_spontaneousInquiry12011_route(params@_) =>
            named("Mod.spontaneousInquiry") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.spontaneousInquiry(username)
              }
            }
        
          // @LINE:533
          case controllers_Mod_communicationPublic12012_route(params@_) =>
            named("Mod.communicationPublic") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.communicationPublic(username)
              }
            }
        
          // @LINE:534
          case controllers_Mod_communicationPrivate12013_route(params@_) =>
            named("Mod.communicationPrivate") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.communicationPrivate(username)
              }
            }
        
          // @LINE:535
          case controllers_Mod_rankban12014_route(params@_) =>
            named("Mod.rankban") {
              call(params.fromPath[String]("username", None), params.fromPath[Boolean]("v", None)) { (username, v) =>
                  Mod_58.rankban(username, v)
              }
            }
        
          // @LINE:536
          case controllers_Mod_reportban12015_route(params@_) =>
            named("Mod.reportban") {
              call(params.fromPath[String]("username", None), params.fromPath[Boolean]("v", None)) { (username, v) =>
                  Mod_58.reportban(username, v)
              }
            }
        
          // @LINE:537
          case controllers_Mod_impersonate12016_route(params@_) =>
            named("Mod.impersonate") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.impersonate(username)
              }
            }
        
          // @LINE:538
          case controllers_GameMod_index12017_route(params@_) =>
            named("GameMod.index") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  GameMod_10.index(username)
              }
            }
        
          // @LINE:539
          case controllers_GameMod_post12018_route(params@_) =>
            named("GameMod.post") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  GameMod_10.post(username)
              }
            }
        
          // @LINE:540
          case controllers_Mod_table12019_route(params@_) =>
            named("Mod.table") {
              call { 
                  Mod_58.table
              }
            }
        
          // @LINE:541
          case controllers_Mod_log12020_route(params@_) =>
            named("Mod.log") {
              call { 
                  Mod_58.log
              }
            }
        
          // @LINE:542
          case controllers_Mod_refreshUserAssess12021_route(params@_) =>
            named("Mod.refreshUserAssess") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.refreshUserAssess(username)
              }
            }
        
          // @LINE:543
          case controllers_Mod_setEmail12022_route(params@_) =>
            named("Mod.setEmail") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.setEmail(username)
              }
            }
        
          // @LINE:544
          case controllers_Mod_inquiryToZulip12023_route(params@_) =>
            named("Mod.inquiryToZulip") {
              call { 
                  Mod_58.inquiryToZulip
              }
            }
        
          // @LINE:545
          case controllers_Mod_createNameCloseVote12024_route(params@_) =>
            named("Mod.createNameCloseVote") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.createNameCloseVote(username)
              }
            }
        
          // @LINE:546
          case controllers_Mod_askUsertableCheck12025_route(params@_) =>
            named("Mod.askUsertableCheck") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.askUsertableCheck(username)
              }
            }
        
          // @LINE:547
          case controllers_Mod_gamify12026_route(params@_) =>
            named("Mod.gamify") {
              call { 
                  Mod_58.gamify
              }
            }
        
          // @LINE:548
          case controllers_Mod_gamifyPeriod12027_route(params@_) =>
            named("Mod.gamifyPeriod") {
              call(params.fromPath[String]("period", None)) { (period) =>
                  Mod_58.gamifyPeriod(period)
              }
            }
        
          // @LINE:549
          case controllers_Mod_activity12028_route(params@_) =>
            named("Mod.activity") {
              call { 
                  Mod_58.activity
              }
            }
        
          // @LINE:550
          case controllers_Mod_activityOf12029_route(params@_) =>
            named("Mod.activityOf") {
              call(params.fromPath[String]("who", None), params.fromPath[String]("period", None)) { (who, period) =>
                  Mod_58.activityOf(who, period)
              }
            }
        
          // @LINE:551
          case controllers_Mod_queues12030_route(params@_) =>
            named("Mod.queues") {
              call(params.fromPath[String]("period", None)) { (period) =>
                  Mod_58.queues(period)
              }
            }
        
          // @LINE:552
          case controllers_Mod_search12031_route(params@_) =>
            named("Mod.search") {
              call { 
                  Mod_58.search
              }
            }
        
          // @LINE:553
          case controllers_Mod_chatUser12032_route(params@_) =>
            named("Mod.chatUser") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.chatUser(username)
              }
            }
        
          // @LINE:554
          case controllers_Mod_permissions12033_route(params@_) =>
            named("Mod.permissions") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.permissions(username)
              }
            }
        
          // @LINE:555
          case controllers_Mod_savePermissions12034_route(params@_) =>
            named("Mod.savePermissions") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.savePermissions(username)
              }
            }
        
          // @LINE:556
          case controllers_Mod_gdprErase12035_route(params@_) =>
            named("Mod.gdprErase") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Mod_58.gdprErase(username)
              }
            }
        
          // @LINE:557
          case controllers_Mod_publicChat12036_route(params@_) =>
            named("Mod.publicChat") {
              call { 
                  Mod_58.publicChat
              }
            }
        
          // @LINE:558
          case controllers_Mod_publicChatTimeout12037_route(params@_) =>
            named("Mod.publicChatTimeout") {
              call { 
                  Mod_58.publicChatTimeout
              }
            }
        
          // @LINE:559
          case controllers_Mod_emailConfirm12038_route(params@_) =>
            named("Mod.emailConfirm") {
              call { 
                  Mod_58.emailConfirm
              }
            }
        
          // @LINE:560
          case controllers_Mod_chatPanic12039_route(params@_) =>
            named("Mod.chatPanic") {
              call { 
                  Mod_58.chatPanic
              }
            }
        
          // @LINE:561
          case controllers_Mod_chatPanicPost12040_route(params@_) =>
            named("Mod.chatPanicPost") {
              call { 
                  Mod_58.chatPanicPost
              }
            }
        
          // @LINE:562
          case controllers_Mod_print12041_route(params@_) =>
            named("Mod.print") {
              call(params.fromPath[String]("fh", None)) { (fh) =>
                  Mod_58.print(fh)
              }
            }
        
          // @LINE:563
          case controllers_Mod_printBan12042_route(params@_) =>
            named("Mod.printBan") {
              call(params.fromPath[Boolean]("v", None), params.fromPath[String]("fh", None)) { (v, fh) =>
                  Mod_58.printBan(v, fh)
              }
            }
        
          // @LINE:564
          case controllers_Mod_singleIp12043_route(params@_) =>
            named("Mod.singleIp") {
              call(params.fromPath[String]("ip", None)) { (ip) =>
                  Mod_58.singleIp(ip)
              }
            }
        
          // @LINE:565
          case controllers_Mod_singleIpBan12044_route(params@_) =>
            named("Mod.singleIpBan") {
              call(params.fromPath[Boolean]("v", None), params.fromPath[String]("ip", None)) { (v, ip) =>
                  Mod_58.singleIpBan(v, ip)
              }
            }
        
          // @LINE:566
          case controllers_Mod_presets12045_route(params@_) =>
            named("Mod.presets") {
              call(params.fromPath[String]("group", None)) { (group) =>
                  Mod_58.presets(group)
              }
            }
        
          // @LINE:567
          case controllers_Mod_presetsUpdate12046_route(params@_) =>
            named("Mod.presetsUpdate") {
              call(params.fromPath[String]("group", None)) { (group) =>
                  Mod_58.presetsUpdate(group)
              }
            }
        
      },
    
      "paste" -> {
        
          // @LINE:620
          case controllers_Importer_importGame13000_route(params@_) =>
            named("Importer.importGame") {
              call { 
                  Importer_13.importGame
              }
            }
        
      },
    
      "auth" -> {
        
          // @LINE:511
          case controllers_Auth_setFingerPrint14000_route(params@_) =>
            named("Auth.setFingerPrint") {
              call(params.fromPath[String]("fp", None), params.fromPath[Int]("ms", None)) { (fp, ms) =>
                  Auth_12.setFingerPrint(fp, ms)
              }
            }
        
          // @LINE:512
          case controllers_Auth_makeLoginToken14001_route(params@_) =>
            named("Auth.makeLoginToken") {
              call { 
                  Auth_12.makeLoginToken
              }
            }
        
          // @LINE:513
          case controllers_Auth_loginWithToken14002_route(params@_) =>
            named("Auth.loginWithToken") {
              call(params.fromPath[String]("token", None)) { (token) =>
                  Auth_12.loginWithToken(token)
              }
            }
        
          // @LINE:514
          case controllers_Auth_loginWithTokenPost14003_route(params@_) =>
            named("Auth.loginWithTokenPost") {
              call(params.fromPath[String]("token", None), params.fromQuery[Option[String]]("referrer", None)) { (token, referrer) =>
                  Auth_12.loginWithTokenPost(token, referrer)
              }
            }
        
          // @LINE:515
          case controllers_Auth_magicLink14004_route(params@_) =>
            named("Auth.magicLink") {
              call { 
                  Auth_12.magicLink
              }
            }
        
          // @LINE:516
          case controllers_Auth_magicLinkApply14005_route(params@_) =>
            named("Auth.magicLinkApply") {
              call { 
                  Auth_12.magicLinkApply
              }
            }
        
          // @LINE:517
          case controllers_Auth_magicLinkSent14006_route(params@_) =>
            named("Auth.magicLinkSent") {
              call(params.fromPath[String]("email", None)) { (email) =>
                  Auth_12.magicLinkSent(email)
              }
            }
        
          // @LINE:518
          case controllers_Auth_magicLinkLogin14007_route(params@_) =>
            named("Auth.magicLinkLogin") {
              call(params.fromPath[String]("token", None)) { (token) =>
                  Auth_12.magicLinkLogin(token)
              }
            }
        
      },
    
      "inbox" -> {
        
          // @LINE:595
          case controllers_Msg_compatCreate15000_route(params@_) =>
            named("Msg.compatCreate") {
              call { 
                  Msg_36.compatCreate
              }
            }
        
          // @LINE:597
          case controllers_Msg_home15001_route(params@_) =>
            named("Msg.home") {
              call { 
                  Msg_36.home
              }
            }
        
          // @LINE:598
          case controllers_Msg_search15002_route(params@_) =>
            named("Msg.search") {
              call(params.fromQuery[String]("q", None)) { (q) =>
                  Msg_36.search(q)
              }
            }
        
          // @LINE:599
          case controllers_Msg_unreadCount15003_route(params@_) =>
            named("Msg.unreadCount") {
              call { 
                  Msg_36.unreadCount
              }
            }
        
          // @LINE:600
          case controllers_Msg_convo15004_route(params@_) =>
            named("Msg.convo") {
              call(params.fromPath[String]("username", None), params.fromQuery[Option[Long]]("before", Some(None))) { (username, before) =>
                  Msg_36.convo(username, before)
              }
            }
        
          // @LINE:601
          case controllers_Msg_convoDelete15005_route(params@_) =>
            named("Msg.convoDelete") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Msg_36.convoDelete(username)
              }
            }
        
          // @LINE:603
          case controllers_Msg_apiPost15006_route(params@_) =>
            named("Msg.apiPost") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Msg_36.apiPost(username)
              }
            }
        
          // @LINE:604
          case controllers_Msg_convoDelete15007_route(params@_) =>
            named("Msg.convoDelete") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Msg_36.convoDelete(username)
              }
            }
        
      },
    
      "faq" -> {
        
          // @LINE:821
          case controllers_Main_faq16000_route(params@_) =>
            named("Main.faq") {
              call { 
                  Main_16.faq
              }
            }
        
      },
    
      "event" -> {
        
          // @LINE:785
          case controllers_Event_show17000_route(params@_) =>
            named("Event.show") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Event_26.show(id)
              }
            }
        
          // @LINE:786
          case controllers_Event_manager17001_route(params@_) =>
            named("Event.manager") {
              call { 
                  Event_26.manager
              }
            }
        
          // @LINE:787
          case controllers_Event_edit17002_route(params@_) =>
            named("Event.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Event_26.edit(id)
              }
            }
        
          // @LINE:788
          case controllers_Event_update17003_route(params@_) =>
            named("Event.update") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Event_26.update(id)
              }
            }
        
          // @LINE:789
          case controllers_Event_cloneE17004_route(params@_) =>
            named("Event.cloneE") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Event_26.cloneE(id)
              }
            }
        
          // @LINE:790
          case controllers_Event_form17005_route(params@_) =>
            named("Event.form") {
              call { 
                  Event_26.form
              }
            }
        
          // @LINE:791
          case controllers_Event_create17006_route(params@_) =>
            named("Event.create") {
              call { 
                  Event_26.create
              }
            }
        
      },
    
      "verify-title" -> {
        
          // @LINE:801
          case controllers_Main_verifyTitle18000_route(params@_) =>
            named("Main.verifyTitle") {
              call { 
                  Main_16.verifyTitle
              }
            }
        
      },
    
      "streak" -> {
        
          // @LINE:167
          case controllers_Puzzle_streak19000_route(params@_) =>
            named("Puzzle.streak") {
              call { 
                  Puzzle_48.streak
              }
            }
        
      },
    
      "storm" -> {
        
          // @LINE:171
          case controllers_Storm_home20000_route(params@_) =>
            named("Storm.home") {
              call { 
                  Storm_35.home
              }
            }
        
          // @LINE:172
          case controllers_Storm_record20001_route(params@_) =>
            named("Storm.record") {
              call { 
                  Storm_35.record
              }
            }
        
          // @LINE:173
          case controllers_Storm_dashboard20002_route(params@_) =>
            named("Storm.dashboard") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Storm_35.dashboard(page)
              }
            }
        
          // @LINE:174
          case controllers_Storm_dashboardOf20003_route(params@_) =>
            named("Storm.dashboardOf") {
              call(params.fromPath[String]("username", None), params.fromQuery[Int]("page", Some(1))) { (username, page) =>
                  Storm_35.dashboardOf(username, page)
              }
            }
        
      },
    
      "features" -> {
        
          // @LINE:271
          case controllers_Plan_features21000_route(params@_) =>
            named("Plan.features") {
              call { 
                  Plan_42.features
              }
            }
        
      },
    
      "streamer" -> {
        
          // @LINE:286
          case controllers_Streamer_index22000_route(params@_) =>
            named("Streamer.index") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Streamer_24.index(page)
              }
            }
        
          // @LINE:289
          case controllers_Main_movedPermanently22001_route(params@_) =>
            named("Main.movedPermanently") {
              call(Param[String]("to", Right("/api/streamer/live"))) { (to) =>
                  Main_16.movedPermanently(to)
              }
            }
        
          // @LINE:290
          case controllers_Streamer_edit22002_route(params@_) =>
            named("Streamer.edit") {
              call { 
                  Streamer_24.edit
              }
            }
        
          // @LINE:291
          case controllers_Streamer_create22003_route(params@_) =>
            named("Streamer.create") {
              call { 
                  Streamer_24.create
              }
            }
        
          // @LINE:292
          case controllers_Streamer_editApply22004_route(params@_) =>
            named("Streamer.editApply") {
              call { 
                  Streamer_24.editApply
              }
            }
        
          // @LINE:293
          case controllers_Streamer_approvalRequest22005_route(params@_) =>
            named("Streamer.approvalRequest") {
              call { 
                  Streamer_24.approvalRequest
              }
            }
        
          // @LINE:294
          case controllers_Streamer_picture22006_route(params@_) =>
            named("Streamer.picture") {
              call { 
                  Streamer_24.picture
              }
            }
        
          // @LINE:296
          case controllers_Streamer_show22007_route(params@_) =>
            named("Streamer.show") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Streamer_24.show(username)
              }
            }
        
          // @LINE:297
          case controllers_Streamer_redirect22008_route(params@_) =>
            named("Streamer.redirect") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Streamer_24.redirect(username)
              }
            }
        
      },
    
      "page" -> {
        
          // @LINE:825
          case controllers_Page_loneBookmark23000_route(params@_) =>
            named("Page.loneBookmark") {
              call(params.fromPath[String]("bookmark", None)) { (bookmark) =>
                  Page_6.loneBookmark(bookmark)
              }
            }
        
      },
    
      "dgt" -> {
        
          // @LINE:837
          case controllers_DgtCtrl_index24000_route(params@_) =>
            named("DgtCtrl.index") {
              call { 
                  DgtCtrl_34.index
              }
            }
        
          // @LINE:838
          case controllers_DgtCtrl_play24001_route(params@_) =>
            named("DgtCtrl.play") {
              call { 
                  DgtCtrl_34.play
              }
            }
        
          // @LINE:839
          case controllers_DgtCtrl_config24002_route(params@_) =>
            named("DgtCtrl.config") {
              call { 
                  DgtCtrl_34.config
              }
            }
        
          // @LINE:840
          case controllers_DgtCtrl_generateToken24003_route(params@_) =>
            named("DgtCtrl.generateToken") {
              call { 
                  DgtCtrl_34.generateToken
              }
            }
        
      },
    
      "lag" -> {
        
          // @LINE:798
          case controllers_Main_lag25000_route(params@_) =>
            named("Main.lag") {
              call { 
                  Main_16.lag
              }
            }
        
      },
    
      "stat" -> {
        
          // @LINE:634
          case controllers_User_ratingDistribution26000_route(params@_) =>
            named("User.ratingDistribution") {
              call(params.fromPath[String]("perf", None), params.fromQuery[Option[String]]("username", Some(None))) { (perf, username) =>
                  User_20.ratingDistribution(perf, username)
              }
            }
        
      },
    
      "push" -> {
        
          // @LINE:815
          case controllers_Push_webSubscribe27000_route(params@_) =>
            named("Push.webSubscribe") {
              call { 
                  Push_23.webSubscribe
              }
            }
        
      },
    
      "rel" -> {
        
          // @LINE:44
          case controllers_Relation_follow28000_route(params@_) =>
            named("Relation.follow") {
              call(params.fromPath[String]("userId", None)) { (userId) =>
                  Relation_62.follow(userId)
              }
            }
        
          // @LINE:45
          case controllers_Relation_unfollow28001_route(params@_) =>
            named("Relation.unfollow") {
              call(params.fromPath[String]("userId", None)) { (userId) =>
                  Relation_62.unfollow(userId)
              }
            }
        
          // @LINE:49
          case controllers_Relation_block28002_route(params@_) =>
            named("Relation.block") {
              call(params.fromPath[String]("userId", None)) { (userId) =>
                  Relation_62.block(userId)
              }
            }
        
          // @LINE:50
          case controllers_Relation_unblock28003_route(params@_) =>
            named("Relation.unblock") {
              call(params.fromPath[String]("userId", None)) { (userId) =>
                  Relation_62.unblock(userId)
              }
            }
        
          // @LINE:53
          case controllers_Relation_blocks28004_route(params@_) =>
            named("Relation.blocks") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Relation_62.blocks(page)
              }
            }
        
      },
    
      "InstantChess.com" -> {
        
          // @LINE:802
          case controllers_Main_instantChess29000_route(params@_) =>
            named("Main.instantChess") {
              call { 
                  Main_16.instantChess
              }
            }
        
      },
    
      "qa" -> {
        
          // @LINE:823
          case controllers_Main_legacyQaQuestion30000_route(params@_) =>
            named("Main.legacyQaQuestion") {
              call(params.fromPath[Int]("id", None), params.fromPath[String]("slug", None)) { (id, slug) =>
                  Main_16.legacyQaQuestion(id, slug)
              }
            }
        
      },
    
      "captcha" -> {
        
          // @LINE:794
          case controllers_Main_captchaCheck31000_route(params@_) =>
            named("Main.captchaCheck") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Main_16.captchaCheck(id)
              }
            }
        
      },
    
      "insights" -> {
        
          // @LINE:56
          case controllers_Insight_refresh32000_route(params@_) =>
            named("Insight.refresh") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Insight_0.refresh(username)
              }
            }
        
          // @LINE:57
          case controllers_Insight_json32001_route(params@_) =>
            named("Insight.json") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Insight_0.json(username)
              }
            }
        
          // @LINE:58
          case controllers_Insight_index32002_route(params@_) =>
            named("Insight.index") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Insight_0.index(username)
              }
            }
        
          // @LINE:59
          case controllers_Insight_path32003_route(params@_) =>
            named("Insight.path") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("metric", None), params.fromPath[String]("dimension", None), Param[String]("filters", Right(""))) { (username, metric, dimension, filters) =>
                  Insight_0.path(username, metric, dimension, filters)
              }
            }
        
          // @LINE:60
          case controllers_Insight_path32004_route(params@_) =>
            named("Insight.path") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("metric", None), params.fromPath[String]("dimension", None), params.fromPath[String]("filters", None)) { (username, metric, dimension, filters) =>
                  Insight_0.path(username, metric, dimension, filters)
              }
            }
        
      },
    
      "training" -> {
        
          // @LINE:131
          case controllers_Coordinate_home33000_route(params@_) =>
            named("Coordinate.home") {
              call { 
                  Coordinate_3.home
              }
            }
        
          // @LINE:132
          case controllers_Coordinate_score33001_route(params@_) =>
            named("Coordinate.score") {
              call { 
                  Coordinate_3.score
              }
            }
        
          // @LINE:136
          case controllers_Puzzle_home33002_route(params@_) =>
            named("Puzzle.home") {
              call { 
                  Puzzle_48.home
              }
            }
        
          // @LINE:137
          case controllers_Puzzle_daily33003_route(params@_) =>
            named("Puzzle.daily") {
              call { 
                  Puzzle_48.daily
              }
            }
        
          // @LINE:138
          case controllers_Puzzle_frame33004_route(params@_) =>
            named("Puzzle.frame") {
              call { 
                  Puzzle_48.frame
              }
            }
        
          // @LINE:139
          case controllers_Puzzle_help33005_route(params@_) =>
            named("Puzzle.help") {
              call { 
                  Puzzle_48.help
              }
            }
        
          // @LINE:140
          case controllers_Export_puzzleThumbnail33006_route(params@_) =>
            named("Export.puzzleThumbnail") {
              call(params.fromPath[String]("id", None), params.fromQuery[Option[String]]("theme", None), params.fromQuery[Option[String]]("piece", None)) { (id, theme, piece) =>
                  Export_19.puzzleThumbnail(id, theme, piece)
              }
            }
        
          // @LINE:141
          case controllers_Puzzle_themes33007_route(params@_) =>
            named("Puzzle.themes") {
              call { 
                  Puzzle_48.themes
              }
            }
        
          // @LINE:142
          case controllers_Puzzle_openings33008_route(params@_) =>
            named("Puzzle.openings") {
              call(params.fromQuery[String]("order", Some("popular"))) { (order) =>
                  Puzzle_48.openings(order)
              }
            }
        
          // @LINE:143
          case controllers_Puzzle_ofPlayer33009_route(params@_) =>
            named("Puzzle.ofPlayer") {
              call(params.fromQuery[Option[String]]("name", Some(None)), params.fromQuery[Int]("page", Some(1))) { (name, page) =>
                  Puzzle_48.ofPlayer(name, page)
              }
            }
        
          // @LINE:144
          case controllers_Puzzle_dashboard33010_route(params@_) =>
            named("Puzzle.dashboard") {
              call(params.fromPath[Int]("days", None), Param[String]("path", Right("home")), params.fromQuery[Option[String]]("u", None)) { (days, path, u) =>
                  Puzzle_48.dashboard(days, path, u)
              }
            }
        
          // @LINE:145
          case controllers_Puzzle_dashboard33011_route(params@_) =>
            named("Puzzle.dashboard") {
              call(params.fromPath[Int]("days", None), params.fromPath[String]("path", None), params.fromQuery[Option[String]]("u", None)) { (days, path, u) =>
                  Puzzle_48.dashboard(days, path, u)
              }
            }
        
          // @LINE:146
          case controllers_Puzzle_replay33012_route(params@_) =>
            named("Puzzle.replay") {
              call(params.fromPath[Int]("days", None), params.fromPath[String]("theme", None)) { (days, theme) =>
                  Puzzle_48.replay(days, theme)
              }
            }
        
          // @LINE:147
          case controllers_Puzzle_history33013_route(params@_) =>
            named("Puzzle.history") {
              call(params.fromQuery[Int]("page", Some(1)), params.fromQuery[Option[String]]("u", None)) { (page, u) =>
                  Puzzle_48.history(page, u)
              }
            }
        
          // @LINE:148
          case controllers_Puzzle_mobileHistory33014_route(params@_) =>
            named("Puzzle.mobileHistory") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Puzzle_48.mobileHistory(page)
              }
            }
        
          // @LINE:149
          case controllers_Puzzle_mobileBcBatchSelect33015_route(params@_) =>
            named("Puzzle.mobileBcBatchSelect") {
              call { 
                  Puzzle_48.mobileBcBatchSelect
              }
            }
        
          // @LINE:150
          case controllers_Puzzle_mobileBcBatchSolve33016_route(params@_) =>
            named("Puzzle.mobileBcBatchSolve") {
              call { 
                  Puzzle_48.mobileBcBatchSolve
              }
            }
        
          // @LINE:151
          case controllers_Puzzle_mobileBcNew33017_route(params@_) =>
            named("Puzzle.mobileBcNew") {
              call { 
                  Puzzle_48.mobileBcNew
              }
            }
        
          // @LINE:152
          case controllers_Puzzle_mobileBcLoad33018_route(params@_) =>
            named("Puzzle.mobileBcLoad") {
              call(params.fromPath[Long]("numericalId", None)) { (numericalId) =>
                  Puzzle_48.mobileBcLoad(numericalId)
              }
            }
        
          // @LINE:153
          case controllers_Puzzle_mobileBcVote33019_route(params@_) =>
            named("Puzzle.mobileBcVote") {
              call(params.fromPath[Long]("numericalId", None)) { (numericalId) =>
                  Puzzle_48.mobileBcVote(numericalId)
              }
            }
        
          // @LINE:154
          case controllers_Puzzle_show33020_route(params@_) =>
            named("Puzzle.show") {
              call(params.fromPath[String]("angleOrId", None)) { (angleOrId) =>
                  Puzzle_48.show(angleOrId)
              }
            }
        
          // @LINE:155
          case controllers_Puzzle_angleAndColor33021_route(params@_) =>
            named("Puzzle.angleAndColor") {
              call(params.fromPath[String]("angle", None), params.fromPath[String]("color", None)) { (angle, color) =>
                  Puzzle_48.angleAndColor(angle, color)
              }
            }
        
          // @LINE:156
          case controllers_Puzzle_showWithAngle33022_route(params@_) =>
            named("Puzzle.showWithAngle") {
              call(params.fromPath[String]("angle", None), params.fromPath[String]("id", None)) { (angle, id) =>
                  Puzzle_48.showWithAngle(angle, id)
              }
            }
        
          // @LINE:157
          case controllers_Puzzle_mobileBcRound33023_route(params@_) =>
            named("Puzzle.mobileBcRound") {
              call(params.fromPath[Long]("numericalId", None)) { (numericalId) =>
                  Puzzle_48.mobileBcRound(numericalId)
              }
            }
        
          // @LINE:158
          case controllers_Puzzle_vote33024_route(params@_) =>
            named("Puzzle.vote") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Puzzle_48.vote(id)
              }
            }
        
          // @LINE:159
          case controllers_Puzzle_voteTheme33025_route(params@_) =>
            named("Puzzle.voteTheme") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("theme", None)) { (id, theme) =>
                  Puzzle_48.voteTheme(id, theme)
              }
            }
        
          // @LINE:160
          case controllers_Puzzle_complete33026_route(params@_) =>
            named("Puzzle.complete") {
              call(params.fromPath[String]("theme", None), params.fromPath[String]("id", None)) { (theme, id) =>
                  Puzzle_48.complete(theme, id)
              }
            }
        
          // @LINE:161
          case controllers_Puzzle_setDifficulty33027_route(params@_) =>
            named("Puzzle.setDifficulty") {
              call(params.fromPath[String]("theme", None)) { (theme) =>
                  Puzzle_48.setDifficulty(theme)
              }
            }
        
      },
    
      "daily-puzzle-slack" -> {
        
          // @LINE:803
          case controllers_Main_dailyPuzzleSlackApp34000_route(params@_) =>
            named("Main.dailyPuzzleSlackApp") {
              call { 
                  Main_16.dailyPuzzleSlackApp
              }
            }
        
      },
    
      "simul" -> {
        
          // @LINE:383
          case controllers_Simul_home35000_route(params@_) =>
            named("Simul.home") {
              call { 
                  Simul_52.home
              }
            }
        
          // @LINE:384
          case controllers_Simul_form35001_route(params@_) =>
            named("Simul.form") {
              call { 
                  Simul_52.form
              }
            }
        
          // @LINE:385
          case controllers_Simul_create35002_route(params@_) =>
            named("Simul.create") {
              call { 
                  Simul_52.create
              }
            }
        
          // @LINE:386
          case controllers_Simul_homeReload35003_route(params@_) =>
            named("Simul.homeReload") {
              call { 
                  Simul_52.homeReload
              }
            }
        
          // @LINE:387
          case controllers_Simul_show35004_route(params@_) =>
            named("Simul.show") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Simul_52.show(id)
              }
            }
        
          // @LINE:388
          case controllers_Simul_edit35005_route(params@_) =>
            named("Simul.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Simul_52.edit(id)
              }
            }
        
          // @LINE:389
          case controllers_Simul_update35006_route(params@_) =>
            named("Simul.update") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Simul_52.update(id)
              }
            }
        
          // @LINE:390
          case controllers_Simul_hostPing35007_route(params@_) =>
            named("Simul.hostPing") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Simul_52.hostPing(id)
              }
            }
        
          // @LINE:391
          case controllers_Simul_accept35008_route(params@_) =>
            named("Simul.accept") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("user", None)) { (id, user) =>
                  Simul_52.accept(id, user)
              }
            }
        
          // @LINE:392
          case controllers_Simul_reject35009_route(params@_) =>
            named("Simul.reject") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("user", None)) { (id, user) =>
                  Simul_52.reject(id, user)
              }
            }
        
          // @LINE:393
          case controllers_Simul_start35010_route(params@_) =>
            named("Simul.start") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Simul_52.start(id)
              }
            }
        
          // @LINE:394
          case controllers_Simul_abort35011_route(params@_) =>
            named("Simul.abort") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Simul_52.abort(id)
              }
            }
        
          // @LINE:395
          case controllers_Simul_join35012_route(params@_) =>
            named("Simul.join") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("variant", None)) { (id, variant) =>
                  Simul_52.join(id, variant)
              }
            }
        
          // @LINE:396
          case controllers_Simul_withdraw35013_route(params@_) =>
            named("Simul.withdraw") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Simul_52.withdraw(id)
              }
            }
        
      },
    
      "variant" -> {
        
          // @LINE:828
          case controllers_Page_variantHome36000_route(params@_) =>
            named("Page.variantHome") {
              call { 
                  Page_6.variantHome
              }
            }
        
          // @LINE:829
          case controllers_Page_variant36001_route(params@_) =>
            named("Page.variant") {
              call(params.fromPath[String]("key", None)) { (key) =>
                  Page_6.variant(key)
              }
            }
        
      },
    
      "tv" -> {
        
          // @LINE:8
          case controllers_Tv_index37000_route(params@_) =>
            named("Tv.index") {
              call { 
                  Tv_17.index
              }
            }
        
          // @LINE:31
          case controllers_Tv_frame37001_route(params@_) =>
            named("Tv.frame") {
              call { 
                  Tv_17.frame
              }
            }
        
          // @LINE:32
          case controllers_Tv_feed37002_route(params@_) =>
            named("Tv.feed") {
              call { 
                  Tv_17.feed
              }
            }
        
          // @LINE:33
          case controllers_Main_movedPermanently37003_route(params@_) =>
            named("Main.movedPermanently") {
              call(Param[String]("to", Right("/api/tv/channels"))) { (to) =>
                  Main_16.movedPermanently(to)
              }
            }
        
          // @LINE:34
          case controllers_Tv_onChannel37004_route(params@_) =>
            named("Tv.onChannel") {
              call(params.fromPath[String]("chanKey", None)) { (chanKey) =>
                  Tv_17.onChannel(chanKey)
              }
            }
        
          // @LINE:35
          case controllers_Tv_sides37005_route(params@_) =>
            named("Tv.sides") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("color", None)) { (gameId, color) =>
                  Tv_17.sides(gameId, color)
              }
            }
        
      },
    
      "appeal" -> {
        
          // @LINE:629
          case prefixed_appeal_Routes_0_38000(handler) => handler
        
      },
    
      "tournament" -> {
        
          // @LINE:329
          case controllers_Tournament_home39000_route(params@_) =>
            named("Tournament.home") {
              call { 
                  Tournament_2.home
              }
            }
        
          // @LINE:330
          case controllers_Tournament_featured39001_route(params@_) =>
            named("Tournament.featured") {
              call { 
                  Tournament_2.featured
              }
            }
        
          // @LINE:331
          case controllers_Tournament_form39002_route(params@_) =>
            named("Tournament.form") {
              call { 
                  Tournament_2.form
              }
            }
        
          // @LINE:332
          case controllers_Tournament_create39003_route(params@_) =>
            named("Tournament.create") {
              call { 
                  Tournament_2.create
              }
            }
        
          // @LINE:333
          case controllers_Tournament_teamBattleForm39004_route(params@_) =>
            named("Tournament.teamBattleForm") {
              call(params.fromPath[String]("teamId", None)) { (teamId) =>
                  Tournament_2.teamBattleForm(teamId)
              }
            }
        
          // @LINE:334
          case controllers_Tournament_teamBattleEdit39005_route(params@_) =>
            named("Tournament.teamBattleEdit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.teamBattleEdit(id)
              }
            }
        
          // @LINE:335
          case controllers_Tournament_teamBattleUpdate39006_route(params@_) =>
            named("Tournament.teamBattleUpdate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.teamBattleUpdate(id)
              }
            }
        
          // @LINE:336
          case controllers_Tournament_calendar39007_route(params@_) =>
            named("Tournament.calendar") {
              call { 
                  Tournament_2.calendar
              }
            }
        
          // @LINE:337
          case controllers_Tournament_history39008_route(params@_) =>
            named("Tournament.history") {
              call(Param[String]("freq", Right("unique")), params.fromQuery[Int]("page", Some(1))) { (freq, page) =>
                  Tournament_2.history(freq, page)
              }
            }
        
          // @LINE:338
          case controllers_Tournament_history39009_route(params@_) =>
            named("Tournament.history") {
              call(params.fromPath[String]("freq", None), params.fromQuery[Int]("page", Some(1))) { (freq, page) =>
                  Tournament_2.history(freq, page)
              }
            }
        
          // @LINE:339
          case controllers_Tournament_show39010_route(params@_) =>
            named("Tournament.show") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.show(id)
              }
            }
        
          // @LINE:340
          case controllers_Tournament_standing39011_route(params@_) =>
            named("Tournament.standing") {
              call(params.fromPath[String]("id", None), params.fromPath[Int]("page", None)) { (id, page) =>
                  Tournament_2.standing(id, page)
              }
            }
        
          // @LINE:341
          case controllers_Tournament_pageOf39012_route(params@_) =>
            named("Tournament.pageOf") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("userId", None)) { (id, userId) =>
                  Tournament_2.pageOf(id, userId)
              }
            }
        
          // @LINE:342
          case controllers_Tournament_join39013_route(params@_) =>
            named("Tournament.join") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.join(id)
              }
            }
        
          // @LINE:343
          case controllers_Tournament_pause39014_route(params@_) =>
            named("Tournament.pause") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.pause(id)
              }
            }
        
          // @LINE:344
          case controllers_Tournament_player39015_route(params@_) =>
            named("Tournament.player") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("user", None)) { (id, user) =>
                  Tournament_2.player(id, user)
              }
            }
        
          // @LINE:345
          case controllers_Tournament_teamInfo39016_route(params@_) =>
            named("Tournament.teamInfo") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("team", None)) { (id, team) =>
                  Tournament_2.teamInfo(id, team)
              }
            }
        
          // @LINE:346
          case controllers_Tournament_terminate39017_route(params@_) =>
            named("Tournament.terminate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.terminate(id)
              }
            }
        
          // @LINE:347
          case controllers_Tournament_edit39018_route(params@_) =>
            named("Tournament.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.edit(id)
              }
            }
        
          // @LINE:348
          case controllers_Tournament_update39019_route(params@_) =>
            named("Tournament.update") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.update(id)
              }
            }
        
          // @LINE:349
          case controllers_Tournament_battleTeams39020_route(params@_) =>
            named("Tournament.battleTeams") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.battleTeams(id)
              }
            }
        
          // @LINE:350
          case controllers_Tournament_help39021_route(params@_) =>
            named("Tournament.help") {
              call(params.fromQuery[Option[String]]("system", Some(None))) { (system) =>
                  Tournament_2.help(system)
              }
            }
        
          // @LINE:351
          case controllers_Tournament_leaderboard39022_route(params@_) =>
            named("Tournament.leaderboard") {
              call { 
                  Tournament_2.leaderboard
              }
            }
        
          // @LINE:352
          case controllers_Tournament_shields39023_route(params@_) =>
            named("Tournament.shields") {
              call { 
                  Tournament_2.shields
              }
            }
        
          // @LINE:353
          case controllers_Tournament_categShields39024_route(params@_) =>
            named("Tournament.categShields") {
              call(params.fromPath[String]("categ", None)) { (categ) =>
                  Tournament_2.categShields(categ)
              }
            }
        
          // @LINE:357
          case controllers_TournamentCrud_index39025_route(params@_) =>
            named("TournamentCrud.index") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  TournamentCrud_27.index(page)
              }
            }
        
          // @LINE:358
          case controllers_TournamentCrud_cloneT39026_route(params@_) =>
            named("TournamentCrud.cloneT") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  TournamentCrud_27.cloneT(id)
              }
            }
        
          // @LINE:359
          case controllers_TournamentCrud_edit39027_route(params@_) =>
            named("TournamentCrud.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  TournamentCrud_27.edit(id)
              }
            }
        
          // @LINE:360
          case controllers_TournamentCrud_update39028_route(params@_) =>
            named("TournamentCrud.update") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  TournamentCrud_27.update(id)
              }
            }
        
          // @LINE:361
          case controllers_TournamentCrud_form39029_route(params@_) =>
            named("TournamentCrud.form") {
              call { 
                  TournamentCrud_27.form
              }
            }
        
          // @LINE:362
          case controllers_TournamentCrud_create39030_route(params@_) =>
            named("TournamentCrud.create") {
              call { 
                  TournamentCrud_27.create
              }
            }
        
      },
    
      "embed" -> {
        
          // @LINE:316
          case controllers_Analyse_embed40000_route(params@_) =>
            named("Analyse.embed") {
              call(params.fromPath[String]("gameId", None), Param[String]("color", Right("white"))) { (gameId, color) =>
                  Analyse_25.embed(gameId, color)
              }
            }
        
          // @LINE:317
          case controllers_Analyse_embed40001_route(params@_) =>
            named("Analyse.embed") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("color", None)) { (gameId, color) =>
                  Analyse_25.embed(gameId, color)
              }
            }
        
          // @LINE:319
          case controllers_Analyse_embedReplayGame40002_route(params@_) =>
            named("Analyse.embedReplayGame") {
              call(params.fromPath[String]("gameId", None), Param[String]("color", Right("white"))) { (gameId, color) =>
                  Analyse_25.embedReplayGame(gameId, color)
              }
            }
        
          // @LINE:320
          case controllers_Analyse_embedReplayGame40003_route(params@_) =>
            named("Analyse.embedReplayGame") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("color", None)) { (gameId, color) =>
                  Analyse_25.embedReplayGame(gameId, color)
              }
            }
        
      },
    
      "contact" -> {
        
          // @LINE:737
          case controllers_Account_emailConfirmHelp41000_route(params@_) =>
            named("Account.emailConfirmHelp") {
              call { 
                  Account_8.emailConfirmHelp
              }
            }
        
          // @LINE:820
          case controllers_Main_contact41001_route(params@_) =>
            named("Main.contact") {
              call { 
                  Main_16.contact
              }
            }
        
      },
    
      "robots.txt" -> {
        
          // @LINE:851
          case controllers_Main_robots42000_route(params@_) =>
            named("Main.robots") {
              call { 
                  Main_16.robots
              }
            }
        
      },
    
      "swiss" -> {
        
          // @LINE:365
          case controllers_Swiss_home43000_route(params@_) =>
            named("Swiss.home") {
              call { 
                  Swiss_29.home
              }
            }
        
          // @LINE:366
          case controllers_Swiss_form43001_route(params@_) =>
            named("Swiss.form") {
              call(params.fromPath[String]("teamId", None)) { (teamId) =>
                  Swiss_29.form(teamId)
              }
            }
        
          // @LINE:367
          case controllers_Swiss_create43002_route(params@_) =>
            named("Swiss.create") {
              call(params.fromPath[String]("teamId", None)) { (teamId) =>
                  Swiss_29.create(teamId)
              }
            }
        
          // @LINE:368
          case controllers_Swiss_show43003_route(params@_) =>
            named("Swiss.show") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.show(id)
              }
            }
        
          // @LINE:369
          case controllers_Swiss_round43004_route(params@_) =>
            named("Swiss.round") {
              call(params.fromPath[String]("id", None), params.fromPath[Int]("round", None)) { (id, round) =>
                  Swiss_29.round(id, round)
              }
            }
        
          // @LINE:370
          case controllers_Swiss_exportTrf43005_route(params@_) =>
            named("Swiss.exportTrf") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.exportTrf(id)
              }
            }
        
          // @LINE:371
          case controllers_Swiss_join43006_route(params@_) =>
            named("Swiss.join") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.join(id)
              }
            }
        
          // @LINE:372
          case controllers_Swiss_withdraw43007_route(params@_) =>
            named("Swiss.withdraw") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.withdraw(id)
              }
            }
        
          // @LINE:373
          case controllers_Swiss_edit43008_route(params@_) =>
            named("Swiss.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.edit(id)
              }
            }
        
          // @LINE:374
          case controllers_Swiss_update43009_route(params@_) =>
            named("Swiss.update") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.update(id)
              }
            }
        
          // @LINE:375
          case controllers_Swiss_terminate43010_route(params@_) =>
            named("Swiss.terminate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.terminate(id)
              }
            }
        
          // @LINE:376
          case controllers_Swiss_standing43011_route(params@_) =>
            named("Swiss.standing") {
              call(params.fromPath[String]("id", None), params.fromPath[Int]("page", None)) { (id, page) =>
                  Swiss_29.standing(id, page)
              }
            }
        
          // @LINE:377
          case controllers_Swiss_pageOf43012_route(params@_) =>
            named("Swiss.pageOf") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("user", None)) { (id, user) =>
                  Swiss_29.pageOf(id, user)
              }
            }
        
          // @LINE:378
          case controllers_Swiss_player43013_route(params@_) =>
            named("Swiss.player") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("user", None)) { (id, user) =>
                  Swiss_29.player(id, user)
              }
            }
        
          // @LINE:379
          case controllers_Swiss_scheduleNextRound43014_route(params@_) =>
            named("Swiss.scheduleNextRound") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.scheduleNextRound(id)
              }
            }
        
      },
    
      "patron" -> {
        
          // @LINE:259
          case controllers_Plan_index44000_route(params@_) =>
            named("Plan.index") {
              call { 
                  Plan_42.index
              }
            }
        
          // @LINE:260
          case controllers_Plan_thanks44001_route(params@_) =>
            named("Plan.thanks") {
              call { 
                  Plan_42.thanks
              }
            }
        
          // @LINE:261
          case controllers_Plan_list44002_route(params@_) =>
            named("Plan.list") {
              call { 
                  Plan_42.list
              }
            }
        
          // @LINE:262
          case controllers_Plan_switch44003_route(params@_) =>
            named("Plan.switch") {
              call { 
                  Plan_42.switch
              }
            }
        
          // @LINE:263
          case controllers_Plan_cancel44004_route(params@_) =>
            named("Plan.cancel") {
              call { 
                  Plan_42.cancel
              }
            }
        
          // @LINE:264
          case controllers_Plan_webhook44005_route(params@_) =>
            named("Plan.webhook") {
              call { 
                  Plan_42.webhook
              }
            }
        
          // @LINE:265
          case controllers_Plan_stripeCheckout44006_route(params@_) =>
            named("Plan.stripeCheckout") {
              call { 
                  Plan_42.stripeCheckout
              }
            }
        
          // @LINE:266
          case controllers_Plan_updatePayment44007_route(params@_) =>
            named("Plan.updatePayment") {
              call { 
                  Plan_42.updatePayment
              }
            }
        
          // @LINE:267
          case controllers_Plan_updatePaymentCallback44008_route(params@_) =>
            named("Plan.updatePaymentCallback") {
              call { 
                  Plan_42.updatePaymentCallback
              }
            }
        
          // @LINE:268
          case controllers_Plan_payPalIpn44009_route(params@_) =>
            named("Plan.payPalIpn") {
              call { 
                  Plan_42.payPalIpn
              }
            }
        
          // @LINE:269
          case controllers_Plan_payPalCheckout44010_route(params@_) =>
            named("Plan.payPalCheckout") {
              call { 
                  Plan_42.payPalCheckout
              }
            }
        
          // @LINE:270
          case controllers_Plan_payPalCapture44011_route(params@_) =>
            named("Plan.payPalCapture") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Plan_42.payPalCapture(id)
              }
            }
        
      },
    
      "dasher" -> {
        
          // @LINE:102
          case controllers_Dasher_get45000_route(params@_) =>
            named("Dasher.get") {
              call { 
                  Dasher_21.get
              }
            }
        
      },
    
      "@" -> {
        
          // @LINE:51
          case controllers_Relation_following46000_route(params@_) =>
            named("Relation.following") {
              call(params.fromPath[String]("username", None), params.fromQuery[Int]("page", Some(1))) { (username, page) =>
                  Relation_62.following(username, page)
              }
            }
        
          // @LINE:52
          case controllers_Relation_followers46001_route(params@_) =>
            named("Relation.followers") {
              call(params.fromPath[String]("username", None), params.fromQuery[Int]("page", Some(1))) { (username, page) =>
                  Relation_62.followers(username, page)
              }
            }
        
          // @LINE:63
          case controllers_UserTournament_path46002_route(params@_) =>
            named("UserTournament.path") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("path", None), params.fromQuery[Int]("page", Some(1))) { (username, path, page) =>
                  UserTournament_47.path(username, path, page)
              }
            }
        
          // @LINE:66
          case controllers_Ublog_index46003_route(params@_) =>
            named("Ublog.index") {
              call(params.fromPath[String]("username", None), params.fromQuery[Int]("page", Some(1))) { (username, page) =>
                  Ublog_4.index(username, page)
              }
            }
        
          // @LINE:67
          case controllers_Ublog_post46004_route(params@_) =>
            named("Ublog.post") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("slug", None), params.fromPath[String]("id", None)) { (username, slug, id) =>
                  Ublog_4.post(username, slug, id)
              }
            }
        
          // @LINE:68
          case controllers_Ublog_drafts46005_route(params@_) =>
            named("Ublog.drafts") {
              call(params.fromPath[String]("username", None), params.fromQuery[Int]("page", Some(1))) { (username, page) =>
                  Ublog_4.drafts(username, page)
              }
            }
        
          // @LINE:69
          case controllers_Ublog_form46006_route(params@_) =>
            named("Ublog.form") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Ublog_4.form(username)
              }
            }
        
          // @LINE:70
          case controllers_Ublog_userAtom46007_route(params@_) =>
            named("Ublog.userAtom") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Ublog_4.userAtom(username)
              }
            }
        
          // @LINE:83
          case controllers_User_writeNote46008_route(params@_) =>
            named("User.writeNote") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  User_20.writeNote(username)
              }
            }
        
          // @LINE:85
          case controllers_User_showMini46009_route(params@_) =>
            named("User.showMini") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  User_20.showMini(username)
              }
            }
        
          // @LINE:86
          case controllers_User_tv46010_route(params@_) =>
            named("User.tv") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  User_20.tv(username)
              }
            }
        
          // @LINE:87
          case controllers_User_perfStat46011_route(params@_) =>
            named("User.perfStat") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("perfKey", None)) { (username, perfKey) =>
                  User_20.perfStat(username, perfKey)
              }
            }
        
          // @LINE:88
          case controllers_User_gamesAll46012_route(params@_) =>
            named("User.gamesAll") {
              call(params.fromPath[String]("username", None), params.fromQuery[Int]("page", Some(1))) { (username, page) =>
                  User_20.gamesAll(username, page)
              }
            }
        
          // @LINE:89
          case controllers_User_download46013_route(params@_) =>
            named("User.download") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  User_20.download(username)
              }
            }
        
          // @LINE:90
          case controllers_User_games46014_route(params@_) =>
            named("User.games") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("filterName", None), params.fromQuery[Int]("page", Some(1))) { (username, filterName, page) =>
                  User_20.games(username, filterName, page)
              }
            }
        
          // @LINE:91
          case controllers_User_show46015_route(params@_) =>
            named("User.show") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  User_20.show(username)
              }
            }
        
      },
    
      "jslog" -> {
        
          // @LINE:845
          case controllers_Main_jslog47000_route(params@_) =>
            named("Main.jslog") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Main_16.jslog(id)
              }
            }
        
      },
    
      "export" -> {
        
          // @LINE:450
          case controllers_Export_fenThumbnail48000_route(params@_) =>
            named("Export.fenThumbnail") {
              call(params.fromQuery[String]("fen", None), params.fromQuery[String]("color", Some("white")), params.fromQuery[Option[String]]("lastMove", None), params.fromQuery[Option[String]]("variant", None), params.fromQuery[Option[String]]("theme", None), params.fromQuery[Option[String]]("piece", None)) { (fen, color, lastMove, variant, theme, piece) =>
                  Export_19.fenThumbnail(fen, color, lastMove, variant, theme, piece)
              }
            }
        
      },
    
      "manifest.json" -> {
        
          // @LINE:850
          case controllers_Main_manifest49000_route(params@_) =>
            named("Main.manifest") {
              call { 
                  Main_16.manifest
              }
            }
        
      },
    
      "help" -> {
        
          // @LINE:832
          case controllers_Page_help50000_route(params@_) =>
            named("Page.help") {
              call { 
                  Page_6.help
              }
            }
        
          // @LINE:833
          case controllers_Page_master50001_route(params@_) =>
            named("Page.master") {
              call { 
                  Page_6.master
              }
            }
        
          // @LINE:834
          case controllers_Main_keyboardMoveHelp50002_route(params@_) =>
            named("Main.keyboardMoveHelp") {
              call { 
                  Main_16.keyboardMoveHelp
              }
            }
        
      },
    
      "editor" -> {
        
          // @LINE:626
          case controllers_Editor_load51000_route(params@_) =>
            named("Editor.load") {
              call(params.fromPath[String]("urlFen", None)) { (urlFen) =>
                  Editor_9.load(urlFen)
              }
            }
        
          // @LINE:627
          case controllers_Editor_index51001_route(params@_) =>
            named("Editor.index") {
              call { 
                  Editor_9.index
              }
            }
        
      },
    
      "coach" -> {
        
          // @LINE:607
          case controllers_Coach_all52000_route(params@_) =>
            named("Coach.all") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Coach_56.all(page)
              }
            }
        
          // @LINE:608
          case controllers_Coach_edit52001_route(params@_) =>
            named("Coach.edit") {
              call { 
                  Coach_56.edit
              }
            }
        
          // @LINE:609
          case controllers_Coach_editApply52002_route(params@_) =>
            named("Coach.editApply") {
              call { 
                  Coach_56.editApply
              }
            }
        
          // @LINE:610
          case controllers_Coach_picture52003_route(params@_) =>
            named("Coach.picture") {
              call { 
                  Coach_56.picture
              }
            }
        
          // @LINE:612
          case controllers_Coach_approveReview52004_route(params@_) =>
            named("Coach.approveReview") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Coach_56.approveReview(id)
              }
            }
        
          // @LINE:613
          case controllers_Coach_modReview52005_route(params@_) =>
            named("Coach.modReview") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Coach_56.modReview(id)
              }
            }
        
          // @LINE:614
          case controllers_Coach_show52006_route(params@_) =>
            named("Coach.show") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Coach_56.show(username)
              }
            }
        
          // @LINE:615
          case controllers_Coach_review52007_route(params@_) =>
            named("Coach.review") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Coach_56.review(username)
              }
            }
        
          // @LINE:616
          case controllers_Coach_search52008_route(params@_) =>
            named("Coach.search") {
              call(params.fromPath[String]("lang", None), params.fromPath[String]("order", None), params.fromPath[String]("country", None), params.fromQuery[Int]("page", Some(1))) { (lang, order, country, page) =>
                  Coach_56.search(lang, order, country, page)
              }
            }
        
      },
    
      "blog" -> {
        
          // @LINE:105
          case controllers_Blog_index53000_route(params@_) =>
            named("Blog.index") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Blog_37.index(page)
              }
            }
        
          // @LINE:106
          case controllers_Blog_all53001_route(params@_) =>
            named("Blog.all") {
              call { 
                  Blog_37.all
              }
            }
        
          // @LINE:107
          case controllers_Blog_year53002_route(params@_) =>
            named("Blog.year") {
              call(params.fromPath[Int]("year", None)) { (year) =>
                  Blog_37.year(year)
              }
            }
        
          // @LINE:108
          case controllers_Blog_discuss53003_route(params@_) =>
            named("Blog.discuss") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Blog_37.discuss(id)
              }
            }
        
          // @LINE:109
          case controllers_Ublog_topics53004_route(params@_) =>
            named("Ublog.topics") {
              call { 
                  Ublog_4.topics
              }
            }
        
          // @LINE:110
          case controllers_Ublog_topic53005_route(params@_) =>
            named("Ublog.topic") {
              call(params.fromPath[String]("topic", None), params.fromQuery[Int]("page", Some(1))) { (topic, page) =>
                  Ublog_4.topic(topic, page)
              }
            }
        
          // @LINE:113
          case controllers_Ublog_friends53006_route(params@_) =>
            named("Ublog.friends") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Ublog_4.friends(page)
              }
            }
        
          // @LINE:114
          case controllers_Ublog_liked53007_route(params@_) =>
            named("Ublog.liked") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Ublog_4.liked(page)
              }
            }
        
          // @LINE:115
          case controllers_Ublog_communityAll53008_route(params@_) =>
            named("Ublog.communityAll") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Ublog_4.communityAll(page)
              }
            }
        
          // @LINE:117
          case controllers_Ublog_communityAtom53009_route(params@_) =>
            named("Ublog.communityAtom") {
              call(Param[String]("lang", Right("all"))) { (lang) =>
                  Ublog_4.communityAtom(lang)
              }
            }
        
          // @LINE:118
          case controllers_Ublog_communityAtom53010_route(params@_) =>
            named("Ublog.communityAtom") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Ublog_4.communityAtom(lang)
              }
            }
        
          // @LINE:119
          case controllers_Ublog_communityLangBC53011_route(params@_) =>
            named("Ublog.communityLangBC") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Ublog_4.communityLangBC(lang)
              }
            }
        
          // @LINE:120
          case controllers_Blog_show53012_route(params@_) =>
            named("Blog.show") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("slug", None), params.fromQuery[Option[String]]("ref", Some(None))) { (id, slug, ref) =>
                  Blog_37.show(id, slug, ref)
              }
            }
        
          // @LINE:121
          case controllers_Blog_preview53013_route(params@_) =>
            named("Blog.preview") {
              call(params.fromQuery[String]("token", None)) { (token) =>
                  Blog_37.preview(token)
              }
            }
        
      },
    
      "import" -> {
        
          // @LINE:621
          case controllers_Importer_sendGame54000_route(params@_) =>
            named("Importer.sendGame") {
              call { 
                  Importer_13.sendGame
              }
            }
        
          // @LINE:622
          case controllers_Importer_masterGame54001_route(params@_) =>
            named("Importer.masterGame") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("color", None)) { (id, color) =>
                  Importer_13.masterGame(id, color)
              }
            }
        
      },
    
      "analysis" -> {
        
          // @LINE:188
          case controllers_UserAnalysis_help55000_route(params@_) =>
            named("UserAnalysis.help") {
              call { 
                  UserAnalysis_40.help
              }
            }
        
          // @LINE:189
          case controllers_UserAnalysis_pgn55001_route(params@_) =>
            named("UserAnalysis.pgn") {
              call(params.fromPath[String]("pgn", None)) { (pgn) =>
                  UserAnalysis_40.pgn(pgn)
              }
            }
        
          // @LINE:190
          case controllers_UserAnalysis_parseArg55002_route(params@_) =>
            named("UserAnalysis.parseArg") {
              call(params.fromPath[String]("something", None)) { (something) =>
                  UserAnalysis_40.parseArg(something)
              }
            }
        
          // @LINE:191
          case controllers_UserAnalysis_index55003_route(params@_) =>
            named("UserAnalysis.index") {
              call { 
                  UserAnalysis_40.index
              }
            }
        
      },
    
      "player" -> {
        
          // @LINE:92
          case controllers_User_myself56000_route(params@_) =>
            named("User.myself") {
              call { 
                  User_20.myself
              }
            }
        
          // @LINE:93
          case controllers_User_opponents56001_route(params@_) =>
            named("User.opponents") {
              call { 
                  User_20.opponents
              }
            }
        
          // @LINE:94
          case controllers_User_list56002_route(params@_) =>
            named("User.list") {
              call { 
                  User_20.list
              }
            }
        
          // @LINE:95
          case controllers_User_topNb56003_route(params@_) =>
            named("User.topNb") {
              call(params.fromPath[Int]("nb", None), params.fromPath[String]("perfKey", None)) { (nb, perfKey) =>
                  User_20.topNb(nb, perfKey)
              }
            }
        
          // @LINE:97
          case controllers_User_topWeek56004_route(params@_) =>
            named("User.topWeek") {
              call { 
                  User_20.topWeek
              }
            }
        
          // @LINE:98
          case controllers_User_online56005_route(params@_) =>
            named("User.online") {
              call { 
                  User_20.online
              }
            }
        
          // @LINE:99
          case controllers_User_autocomplete56006_route(params@_) =>
            named("User.autocomplete") {
              call { 
                  User_20.autocomplete
              }
            }
        
          // @LINE:723
          case controllers_PlayApi_botOnline56007_route(params@_) =>
            named("PlayApi.botOnline") {
              call { 
                  PlayApi_11.botOnline
              }
            }
        
      },
    
      "pref" -> {
        
          // @LINE:460
          case controllers_Pref_set57000_route(params@_) =>
            named("Pref.set") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  Pref_1.set(name)
              }
            }
        
      },
    
      "dev" -> {
        
          // @LINE:806
          case controllers_Dev_cli58000_route(params@_) =>
            named("Dev.cli") {
              call { 
                  Dev_33.cli
              }
            }
        
          // @LINE:807
          case controllers_Dev_cliPost58001_route(params@_) =>
            named("Dev.cliPost") {
              call { 
                  Dev_33.cliPost
              }
            }
        
          // @LINE:809
          case controllers_Dev_settings58002_route(params@_) =>
            named("Dev.settings") {
              call { 
                  Dev_33.settings
              }
            }
        
          // @LINE:810
          case controllers_Dev_settingsPost58003_route(params@_) =>
            named("Dev.settingsPost") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Dev_33.settingsPost(id)
              }
            }
        
      },
    
      "broadcast" -> {
        
          // @LINE:231
          case controllers_RelayTour_index59000_route(params@_) =>
            named("RelayTour.index") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  RelayTour_38.index(page)
              }
            }
        
          // @LINE:232
          case controllers_RelayTour_form59001_route(params@_) =>
            named("RelayTour.form") {
              call { 
                  RelayTour_38.form
              }
            }
        
          // @LINE:233
          case controllers_RelayTour_create59002_route(params@_) =>
            named("RelayTour.create") {
              call { 
                  RelayTour_38.create
              }
            }
        
          // @LINE:234
          case controllers_RelayTour_calendar59003_route(params@_) =>
            named("RelayTour.calendar") {
              call { 
                  RelayTour_38.calendar
              }
            }
        
          // @LINE:235
          case controllers_RelayTour_help59004_route(params@_) =>
            named("RelayTour.help") {
              call { 
                  RelayTour_38.help
              }
            }
        
          // @LINE:236
          case controllers_RelayTour_redirectOrApiTour59005_route(params@_) =>
            named("RelayTour.redirectOrApiTour") {
              call(params.fromPath[String]("rs", None), params.fromPath[String]("anyId", None)) { (rs, anyId) =>
                  RelayTour_38.redirectOrApiTour(rs, anyId)
              }
            }
        
          // @LINE:238
          case controllers_RelayTour_edit59006_route(params@_) =>
            named("RelayTour.edit") {
              call(params.fromPath[String]("tourId", None)) { (tourId) =>
                  RelayTour_38.edit(tourId)
              }
            }
        
          // @LINE:239
          case controllers_RelayTour_update59007_route(params@_) =>
            named("RelayTour.update") {
              call(params.fromPath[String]("tourId", None)) { (tourId) =>
                  RelayTour_38.update(tourId)
              }
            }
        
          // @LINE:240
          case controllers_RelayRound_form59008_route(params@_) =>
            named("RelayRound.form") {
              call(params.fromPath[String]("tourId", None)) { (tourId) =>
                  RelayRound_54.form(tourId)
              }
            }
        
          // @LINE:241
          case controllers_RelayRound_create59009_route(params@_) =>
            named("RelayRound.create") {
              call(params.fromPath[String]("tourId", None)) { (tourId) =>
                  RelayRound_54.create(tourId)
              }
            }
        
          // @LINE:242
          case controllers_RelayRound_show59010_route(params@_) =>
            named("RelayRound.show") {
              call(params.fromPath[String]("ts", None), params.fromPath[String]("rs", None), params.fromPath[String]("roundId", None)) { (ts, rs, roundId) =>
                  RelayRound_54.show(ts, rs, roundId)
              }
            }
        
          // @LINE:243
          case controllers_RelayRound_chapter59011_route(params@_) =>
            named("RelayRound.chapter") {
              call(params.fromPath[String]("ts", None), params.fromPath[String]("rs", None), params.fromPath[String]("roundId", None), params.fromPath[String]("chapterId", None)) { (ts, rs, roundId, chapterId) =>
                  RelayRound_54.chapter(ts, rs, roundId, chapterId)
              }
            }
        
          // @LINE:244
          case controllers_RelayRound_edit59012_route(params@_) =>
            named("RelayRound.edit") {
              call(params.fromPath[String]("roundId", None)) { (roundId) =>
                  RelayRound_54.edit(roundId)
              }
            }
        
          // @LINE:245
          case controllers_RelayRound_update59013_route(params@_) =>
            named("RelayRound.update") {
              call(params.fromPath[String]("roundId", None)) { (roundId) =>
                  RelayRound_54.update(roundId)
              }
            }
        
          // @LINE:246
          case controllers_RelayRound_reset59014_route(params@_) =>
            named("RelayRound.reset") {
              call(params.fromPath[String]("roundId", None)) { (roundId) =>
                  RelayRound_54.reset(roundId)
              }
            }
        
          // @LINE:247
          case controllers_RelayRound_push59015_route(params@_) =>
            named("RelayRound.push") {
              call(params.fromPath[String]("roundId", None)) { (roundId) =>
                  RelayRound_54.push(roundId)
              }
            }
        
          // @LINE:248
          case controllers_RelayRound_pgn59016_route(params@_) =>
            named("RelayRound.pgn") {
              call(params.fromPath[String]("ts", None), params.fromPath[String]("rs", None), params.fromPath[String]("roundId", None)) { (ts, rs, roundId) =>
                  RelayRound_54.pgn(ts, rs, roundId)
              }
            }
        
      },
    
      "note" -> {
        
          // @LINE:84
          case controllers_User_deleteNote60000_route(params@_) =>
            named("User.deleteNote") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  User_20.deleteNote(id)
              }
            }
        
      },
    
      "opening" -> {
        
          // @LINE:123
          case controllers_Opening_index61000_route(params@_) =>
            named("Opening.index") {
              call(params.fromQuery[Option[String]]("q", Some(None))) { (q) =>
                  Opening_49.index(q)
              }
            }
        
          // @LINE:124
          case controllers_Opening_config61001_route(params@_) =>
            named("Opening.config") {
              call(params.fromPath[String]("key", None)) { (key) =>
                  Opening_49.config(key)
              }
            }
        
          // @LINE:125
          case controllers_Opening_wikiWrite61002_route(params@_) =>
            named("Opening.wikiWrite") {
              call(params.fromPath[String]("key", None), params.fromPath[String]("moves", None)) { (key, moves) =>
                  Opening_49.wikiWrite(key, moves)
              }
            }
        
          // @LINE:126
          case controllers_Opening_tree61003_route(params@_) =>
            named("Opening.tree") {
              call { 
                  Opening_49.tree
              }
            }
        
          // @LINE:127
          case controllers_Opening_byKeyAndMoves61004_route(params@_) =>
            named("Opening.byKeyAndMoves") {
              call(params.fromPath[String]("key", None), Param[String]("moves", Right(""))) { (key, moves) =>
                  Opening_49.byKeyAndMoves(key, moves)
              }
            }
        
          // @LINE:128
          case controllers_Opening_byKeyAndMoves61005_route(params@_) =>
            named("Opening.byKeyAndMoves") {
              call(params.fromPath[String]("key", None), params.fromPath[String]("moves", None)) { (key, moves) =>
                  Opening_49.byKeyAndMoves(key, moves)
              }
            }
        
      },
    
      "video" -> {
        
          // @LINE:486
          case controllers_Video_index62000_route(params@_) =>
            named("Video.index") {
              call { 
                  Video_28.index
              }
            }
        
          // @LINE:487
          case controllers_Video_tags62001_route(params@_) =>
            named("Video.tags") {
              call { 
                  Video_28.tags
              }
            }
        
          // @LINE:488
          case controllers_Video_author62002_route(params@_) =>
            named("Video.author") {
              call(params.fromPath[String]("author", None)) { (author) =>
                  Video_28.author(author)
              }
            }
        
          // @LINE:489
          case controllers_Video_show62003_route(params@_) =>
            named("Video.show") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Video_28.show(id)
              }
            }
        
      },
    
      "blog.atom" -> {
        
          // @LINE:111
          case controllers_Blog_atom63000_route(params@_) =>
            named("Blog.atom") {
              call { 
                  Blog_37.atom
              }
            }
        
      },
    
      "forum" -> {
        
          // @LINE:579
          case controllers_ForumCateg_index64000_route(params@_) =>
            named("ForumCateg.index") {
              call { 
                  ForumCateg_30.index
              }
            }
        
          // @LINE:580
          case controllers_ForumPost_search64001_route(params@_) =>
            named("ForumPost.search") {
              call(params.fromQuery[String]("text", Some("")), params.fromQuery[Int]("page", Some(1))) { (text, page) =>
                  ForumPost_53.search(text, page)
              }
            }
        
          // @LINE:581
          case controllers_ForumCateg_show64002_route(params@_) =>
            named("ForumCateg.show") {
              call(params.fromPath[String]("slug", None), params.fromQuery[Int]("page", Some(1))) { (slug, page) =>
                  ForumCateg_30.show(slug, page)
              }
            }
        
          // @LINE:582
          case controllers_ForumTopic_form64003_route(params@_) =>
            named("ForumTopic.form") {
              call(params.fromPath[String]("categSlug", None)) { (categSlug) =>
                  ForumTopic_18.form(categSlug)
              }
            }
        
          // @LINE:583
          case controllers_ForumTopic_create64004_route(params@_) =>
            named("ForumTopic.create") {
              call(params.fromPath[String]("categSlug", None)) { (categSlug) =>
                  ForumTopic_18.create(categSlug)
              }
            }
        
          // @LINE:584
          case controllers_ForumTopic_participants64005_route(params@_) =>
            named("ForumTopic.participants") {
              call(params.fromPath[String]("topicId", None)) { (topicId) =>
                  ForumTopic_18.participants(topicId)
              }
            }
        
          // @LINE:585
          case controllers_ForumTopic_show64006_route(params@_) =>
            named("ForumTopic.show") {
              call(params.fromPath[String]("categSlug", None), params.fromPath[String]("slug", None), params.fromQuery[Int]("page", Some(1))) { (categSlug, slug, page) =>
                  ForumTopic_18.show(categSlug, slug, page)
              }
            }
        
          // @LINE:586
          case controllers_ForumTopic_close64007_route(params@_) =>
            named("ForumTopic.close") {
              call(params.fromPath[String]("categSlug", None), params.fromPath[String]("slug", None)) { (categSlug, slug) =>
                  ForumTopic_18.close(categSlug, slug)
              }
            }
        
          // @LINE:587
          case controllers_ForumTopic_sticky64008_route(params@_) =>
            named("ForumTopic.sticky") {
              call(params.fromPath[String]("categSlug", None), params.fromPath[String]("slug", None)) { (categSlug, slug) =>
                  ForumTopic_18.sticky(categSlug, slug)
              }
            }
        
          // @LINE:588
          case controllers_ForumPost_create64009_route(params@_) =>
            named("ForumPost.create") {
              call(params.fromPath[String]("categSlug", None), params.fromPath[String]("slug", None), params.fromQuery[Int]("page", Some(1))) { (categSlug, slug, page) =>
                  ForumPost_53.create(categSlug, slug, page)
              }
            }
        
          // @LINE:589
          case controllers_ForumPost_delete64010_route(params@_) =>
            named("ForumPost.delete") {
              call(params.fromPath[String]("categSlug", None), params.fromPath[String]("id", None)) { (categSlug, id) =>
                  ForumPost_53.delete(categSlug, id)
              }
            }
        
          // @LINE:590
          case controllers_ForumPost_react64011_route(params@_) =>
            named("ForumPost.react") {
              call(params.fromPath[String]("categSlug", None), params.fromPath[String]("id", None), params.fromPath[String]("reaction", None), params.fromPath[Boolean]("v", None)) { (categSlug, id, reaction, v) =>
                  ForumPost_53.react(categSlug, id, reaction, v)
              }
            }
        
          // @LINE:591
          case controllers_ForumPost_edit64012_route(params@_) =>
            named("ForumPost.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  ForumPost_53.edit(id)
              }
            }
        
          // @LINE:592
          case controllers_ForumPost_redirect64013_route(params@_) =>
            named("ForumPost.redirect") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  ForumPost_53.redirect(id)
              }
            }
        
      },
    
      "toggle-blind-mode" -> {
        
          // @LINE:843
          case controllers_Main_toggleBlindMode65000_route(params@_) =>
            named("Main.toggleBlindMode") {
              call { 
                  Main_16.toggleBlindMode
              }
            }
        
      },
    
      "upload" -> {
        
          // @LINE:79
          case controllers_Ublog_image66000_route(params@_) =>
            named("Ublog.image") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Ublog_4.image(id)
              }
            }
        
          // @LINE:295
          case controllers_Streamer_pictureApply66001_route(params@_) =>
            named("Streamer.pictureApply") {
              call { 
                  Streamer_24.pictureApply
              }
            }
        
          // @LINE:611
          case controllers_Coach_pictureApply66002_route(params@_) =>
            named("Coach.pictureApply") {
              call { 
                  Coach_56.pictureApply
              }
            }
        
      },
    
      "team" -> {
        
          // @LINE:400
          case controllers_Team_home67000_route(params@_) =>
            named("Team.home") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Team_59.home(page)
              }
            }
        
          // @LINE:401
          case controllers_Team_form67001_route(params@_) =>
            named("Team.form") {
              call { 
                  Team_59.form
              }
            }
        
          // @LINE:402
          case controllers_Team_create67002_route(params@_) =>
            named("Team.create") {
              call { 
                  Team_59.create
              }
            }
        
          // @LINE:403
          case controllers_Team_mine67003_route(params@_) =>
            named("Team.mine") {
              call { 
                  Team_59.mine
              }
            }
        
          // @LINE:404
          case controllers_Team_leader67004_route(params@_) =>
            named("Team.leader") {
              call { 
                  Team_59.leader
              }
            }
        
          // @LINE:405
          case controllers_Team_all67005_route(params@_) =>
            named("Team.all") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Team_59.all(page)
              }
            }
        
          // @LINE:406
          case controllers_Team_requests67006_route(params@_) =>
            named("Team.requests") {
              call { 
                  Team_59.requests
              }
            }
        
          // @LINE:407
          case controllers_Team_search67007_route(params@_) =>
            named("Team.search") {
              call(params.fromQuery[String]("text", Some("")), params.fromQuery[Int]("page", Some(1))) { (text, page) =>
                  Team_59.search(text, page)
              }
            }
        
          // @LINE:408
          case controllers_Team_autocomplete67008_route(params@_) =>
            named("Team.autocomplete") {
              call { 
                  Team_59.autocomplete
              }
            }
        
          // @LINE:409
          case controllers_Team_show67009_route(params@_) =>
            named("Team.show") {
              call(params.fromPath[String]("id", None), params.fromQuery[Int]("page", Some(1)), params.fromQuery[Boolean]("mod", Some(false))) { (id, page, mod) =>
                  Team_59.show(id, page, mod)
              }
            }
        
          // @LINE:410
          case controllers_Team_join67010_route(params@_) =>
            named("Team.join") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.join(id)
              }
            }
        
          // @LINE:411
          case controllers_Team_quit67011_route(params@_) =>
            named("Team.quit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.quit(id)
              }
            }
        
          // @LINE:412
          case controllers_Team_requestForm67012_route(params@_) =>
            named("Team.requestForm") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.requestForm(id)
              }
            }
        
          // @LINE:413
          case controllers_Team_requestCreate67013_route(params@_) =>
            named("Team.requestCreate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.requestCreate(id)
              }
            }
        
          // @LINE:414
          case controllers_Team_requestProcess67014_route(params@_) =>
            named("Team.requestProcess") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.requestProcess(id)
              }
            }
        
          // @LINE:415
          case controllers_Team_declinedRequests67015_route(params@_) =>
            named("Team.declinedRequests") {
              call(params.fromPath[String]("id", None), params.fromQuery[Int]("page", Some(1))) { (id, page) =>
                  Team_59.declinedRequests(id, page)
              }
            }
        
          // @LINE:416
          case controllers_Team_edit67016_route(params@_) =>
            named("Team.edit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.edit(id)
              }
            }
        
          // @LINE:417
          case controllers_Team_update67017_route(params@_) =>
            named("Team.update") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.update(id)
              }
            }
        
          // @LINE:418
          case controllers_Team_kickForm67018_route(params@_) =>
            named("Team.kickForm") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.kickForm(id)
              }
            }
        
          // @LINE:419
          case controllers_Team_kick67019_route(params@_) =>
            named("Team.kick") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.kick(id)
              }
            }
        
          // @LINE:420
          case controllers_Team_kickUser67020_route(params@_) =>
            named("Team.kickUser") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("user", None)) { (id, user) =>
                  Team_59.kickUser(id, user)
              }
            }
        
          // @LINE:421
          case controllers_Team_leadersForm67021_route(params@_) =>
            named("Team.leadersForm") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.leadersForm(id)
              }
            }
        
          // @LINE:422
          case controllers_Team_leaders67022_route(params@_) =>
            named("Team.leaders") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.leaders(id)
              }
            }
        
          // @LINE:423
          case controllers_Team_members67023_route(params@_) =>
            named("Team.members") {
              call(params.fromPath[String]("id", None), params.fromQuery[Int]("page", Some(1))) { (id, page) =>
                  Team_59.members(id, page)
              }
            }
        
          // @LINE:424
          case controllers_Team_close67024_route(params@_) =>
            named("Team.close") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.close(id)
              }
            }
        
          // @LINE:425
          case controllers_Team_disable67025_route(params@_) =>
            named("Team.disable") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.disable(id)
              }
            }
        
          // @LINE:426
          case controllers_Team_tournaments67026_route(params@_) =>
            named("Team.tournaments") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.tournaments(id)
              }
            }
        
          // @LINE:427
          case controllers_Team_pmAll67027_route(params@_) =>
            named("Team.pmAll") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.pmAll(id)
              }
            }
        
          // @LINE:428
          case controllers_Team_pmAllSubmit67028_route(params@_) =>
            named("Team.pmAllSubmit") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.pmAllSubmit(id)
              }
            }
        
          // @LINE:429
          case controllers_Team_subscribe67029_route(params@_) =>
            named("Team.subscribe") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.subscribe(id)
              }
            }
        
      },
    
      "lobby" -> {
        
          // @LINE:5
          case controllers_Lobby_seeks68000_route(params@_) =>
            named("Lobby.seeks") {
              call { 
                  Lobby_55.seeks
              }
            }
        
      },
    
      "timeline" -> {
        
          // @LINE:15
          case controllers_Timeline_home69000_route(params@_) =>
            named("Timeline.home") {
              call { 
                  Timeline_14.home
              }
            }
        
          // @LINE:16
          case controllers_Timeline_unsub69001_route(params@_) =>
            named("Timeline.unsub") {
              call(params.fromPath[String]("channel", None)) { (channel) =>
                  Timeline_14.unsub(channel)
              }
            }
        
      },
    
      "report" -> {
        
          // @LINE:630
          case prefixed_report_Routes_1_70000(handler) => handler
        
      },
    
      "developers" -> {
        
          // @LINE:795
          case controllers_Main_webmasters71000_route(params@_) =>
            named("Main.webmasters") {
              call { 
                  Main_16.webmasters
              }
            }
        
      },
    
      "class" -> {
        
          // @LINE:631
          case prefixed_clas_Routes_2_72000(handler) => handler
        
      },
    
      "round" -> {
        
          // @LINE:326
          case controllers_Round_help73000_route(params@_) =>
            named("Round.help") {
              call { 
                  Round_31.help
              }
            }
        
      },
    
      "account" -> {
        
          // @LINE:12
          case controllers_Account_info74000_route(params@_) =>
            named("Account.info") {
              call { 
                  Account_8.info
              }
            }
        
          // @LINE:461
          case controllers_Pref_form74001_route(params@_) =>
            named("Pref.form") {
              call(params.fromPath[String]("categ", None)) { (categ) =>
                  Pref_1.form(categ)
              }
            }
        
          // @LINE:462
          case controllers_Pref_formApply74002_route(params@_) =>
            named("Pref.formApply") {
              call { 
                  Pref_1.formApply
              }
            }
        
          // @LINE:733
          case controllers_Account_passwd74003_route(params@_) =>
            named("Account.passwd") {
              call { 
                  Account_8.passwd
              }
            }
        
          // @LINE:734
          case controllers_Account_passwdApply74004_route(params@_) =>
            named("Account.passwdApply") {
              call { 
                  Account_8.passwdApply
              }
            }
        
          // @LINE:735
          case controllers_Account_email74005_route(params@_) =>
            named("Account.email") {
              call { 
                  Account_8.email
              }
            }
        
          // @LINE:736
          case controllers_Account_emailApply74006_route(params@_) =>
            named("Account.emailApply") {
              call { 
                  Account_8.emailApply
              }
            }
        
          // @LINE:738
          case controllers_Account_emailConfirm74007_route(params@_) =>
            named("Account.emailConfirm") {
              call(params.fromPath[String]("token", None)) { (token) =>
                  Account_8.emailConfirm(token)
              }
            }
        
          // @LINE:739
          case controllers_Account_close74008_route(params@_) =>
            named("Account.close") {
              call { 
                  Account_8.close
              }
            }
        
          // @LINE:740
          case controllers_Account_closeConfirm74009_route(params@_) =>
            named("Account.closeConfirm") {
              call { 
                  Account_8.closeConfirm
              }
            }
        
          // @LINE:741
          case controllers_Account_profile74010_route(params@_) =>
            named("Account.profile") {
              call { 
                  Account_8.profile
              }
            }
        
          // @LINE:742
          case controllers_Account_profileApply74011_route(params@_) =>
            named("Account.profileApply") {
              call { 
                  Account_8.profileApply
              }
            }
        
          // @LINE:743
          case controllers_Account_username74012_route(params@_) =>
            named("Account.username") {
              call { 
                  Account_8.username
              }
            }
        
          // @LINE:744
          case controllers_Account_usernameApply74013_route(params@_) =>
            named("Account.usernameApply") {
              call { 
                  Account_8.usernameApply
              }
            }
        
          // @LINE:745
          case controllers_Account_kid74014_route(params@_) =>
            named("Account.kid") {
              call { 
                  Account_8.kid
              }
            }
        
          // @LINE:746
          case controllers_Account_kidPost74015_route(params@_) =>
            named("Account.kidPost") {
              call { 
                  Account_8.kidPost
              }
            }
        
          // @LINE:747
          case controllers_Account_twoFactor74016_route(params@_) =>
            named("Account.twoFactor") {
              call { 
                  Account_8.twoFactor
              }
            }
        
          // @LINE:748
          case controllers_Account_setupTwoFactor74017_route(params@_) =>
            named("Account.setupTwoFactor") {
              call { 
                  Account_8.setupTwoFactor
              }
            }
        
          // @LINE:749
          case controllers_Account_disableTwoFactor74018_route(params@_) =>
            named("Account.disableTwoFactor") {
              call { 
                  Account_8.disableTwoFactor
              }
            }
        
          // @LINE:750
          case controllers_Account_reopen74019_route(params@_) =>
            named("Account.reopen") {
              call { 
                  Account_8.reopen
              }
            }
        
          // @LINE:751
          case controllers_Account_reopenApply74020_route(params@_) =>
            named("Account.reopenApply") {
              call { 
                  Account_8.reopenApply
              }
            }
        
          // @LINE:752
          case controllers_Account_reopenSent74021_route(params@_) =>
            named("Account.reopenSent") {
              call(params.fromPath[String]("email", None)) { (email) =>
                  Account_8.reopenSent(email)
              }
            }
        
          // @LINE:753
          case controllers_Account_reopenLogin74022_route(params@_) =>
            named("Account.reopenLogin") {
              call(params.fromPath[String]("token", None)) { (token) =>
                  Account_8.reopenLogin(token)
              }
            }
        
          // @LINE:754
          case controllers_Account_data74023_route(params@_) =>
            named("Account.data") {
              call { 
                  Account_8.data
              }
            }
        
          // @LINE:756
          case controllers_Account_security74024_route(params@_) =>
            named("Account.security") {
              call { 
                  Account_8.security
              }
            }
        
          // @LINE:757
          case controllers_Account_signout74025_route(params@_) =>
            named("Account.signout") {
              call(params.fromPath[String]("sessionId", None)) { (sessionId) =>
                  Account_8.signout(sessionId)
              }
            }
        
          // @LINE:758
          case controllers_Account_nowPlaying74026_route(params@_) =>
            named("Account.nowPlaying") {
              call { 
                  Account_8.nowPlaying
              }
            }
        
          // @LINE:777
          case controllers_OAuthToken_index74027_route(params@_) =>
            named("OAuthToken.index") {
              call { 
                  OAuthToken_51.index
              }
            }
        
          // @LINE:778
          case controllers_OAuthToken_create74028_route(params@_) =>
            named("OAuthToken.create") {
              call { 
                  OAuthToken_51.create
              }
            }
        
          // @LINE:779
          case controllers_OAuthToken_createApply74029_route(params@_) =>
            named("OAuthToken.createApply") {
              call { 
                  OAuthToken_51.createApply
              }
            }
        
          // @LINE:780
          case controllers_OAuthToken_delete74030_route(params@_) =>
            named("OAuthToken.delete") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  OAuthToken_51.delete(id)
              }
            }
        
      },
    
      "api" -> {
        
          // @LINE:23
          case controllers_Game_exportByIds75000_route(params@_) =>
            named("Game.exportByIds") {
              call { 
                  Game_5.exportByIds
              }
            }
        
          // @LINE:39
          case controllers_Tv_channels75001_route(params@_) =>
            named("Tv.channels") {
              call { 
                  Tv_17.channels
              }
            }
        
          // @LINE:40
          case controllers_Tv_feed75002_route(params@_) =>
            named("Tv.feed") {
              call { 
                  Tv_17.feed
              }
            }
        
          // @LINE:41
          case controllers_Tv_apiGamesChannel75003_route(params@_) =>
            named("Tv.apiGamesChannel") {
              call(params.fromPath[String]("chanKey", None)) { (chanKey) =>
                  Tv_17.apiGamesChannel(chanKey)
              }
            }
        
          // @LINE:46
          case controllers_Relation_apiFollowing75004_route(params@_) =>
            named("Relation.apiFollowing") {
              call { 
                  Relation_62.apiFollowing
              }
            }
        
          // @LINE:47
          case controllers_Relation_apiFollow75005_route(params@_) =>
            named("Relation.apiFollow") {
              call(params.fromPath[String]("userId", None)) { (userId) =>
                  Relation_62.apiFollow(userId)
              }
            }
        
          // @LINE:48
          case controllers_Relation_apiUnfollow75006_route(params@_) =>
            named("Relation.apiUnfollow") {
              call(params.fromPath[String]("userId", None)) { (userId) =>
                  Relation_62.apiUnfollow(userId)
              }
            }
        
          // @LINE:82
          case controllers_User_mod75007_route(params@_) =>
            named("User.mod") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  User_20.mod(username)
              }
            }
        
          // @LINE:96
          case controllers_User_topNbApi75008_route(params@_) =>
            named("User.topNbApi") {
              call(params.fromPath[Int]("nb", None), params.fromPath[String]("perfKey", None)) { (nb, perfKey) =>
                  User_20.topNbApi(nb, perfKey)
              }
            }
        
          // @LINE:100
          case controllers_User_apiList75009_route(params@_) =>
            named("User.apiList") {
              call { 
                  User_20.apiList
              }
            }
        
          // @LINE:175
          case controllers_Storm_apiDashboardOf75010_route(params@_) =>
            named("Storm.apiDashboardOf") {
              call(params.fromPath[String]("username", None), params.fromQuery[Int]("days", Some(30))) { (username, days) =>
                  Storm_35.apiDashboardOf(username, days)
              }
            }
        
          // @LINE:181
          case controllers_Racer_apiCreate75011_route(params@_) =>
            named("Racer.apiCreate") {
              call { 
                  Racer_45.apiCreate
              }
            }
        
          // @LINE:228
          case controllers_Study_apiPgn75012_route(params@_) =>
            named("Study.apiPgn") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.apiPgn(id)
              }
            }
        
          // @LINE:237
          case controllers_RelayTour_pgn75013_route(params@_) =>
            named("RelayTour.pgn") {
              call(params.fromPath[String]("tourId", None)) { (tourId) =>
                  RelayTour_38.pgn(tourId)
              }
            }
        
          // @LINE:249
          case controllers_RelayRound_apiPgn75014_route(params@_) =>
            named("RelayRound.apiPgn") {
              call(params.fromPath[String]("roundId", None)) { (roundId) =>
                  RelayRound_54.apiPgn(roundId)
              }
            }
        
          // @LINE:250
          case controllers_RelayRound_stream75015_route(params@_) =>
            named("RelayRound.stream") {
              call(params.fromPath[String]("roundId", None)) { (roundId) =>
                  RelayRound_54.stream(roundId)
              }
            }
        
          // @LINE:287
          case controllers_Streamer_featured75016_route(params@_) =>
            named("Streamer.featured") {
              call { 
                  Streamer_24.featured
              }
            }
        
          // @LINE:288
          case controllers_Streamer_live75017_route(params@_) =>
            named("Streamer.live") {
              call { 
                  Streamer_24.live
              }
            }
        
          // @LINE:431
          case controllers_Team_apiAll75018_route(params@_) =>
            named("Team.apiAll") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Team_59.apiAll(page)
              }
            }
        
          // @LINE:432
          case controllers_Team_apiSearch75019_route(params@_) =>
            named("Team.apiSearch") {
              call(params.fromQuery[String]("text", Some("")), params.fromQuery[Int]("page", Some(1))) { (text, page) =>
                  Team_59.apiSearch(text, page)
              }
            }
        
          // @LINE:433
          case controllers_Team_apiTeamsOf75020_route(params@_) =>
            named("Team.apiTeamsOf") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Team_59.apiTeamsOf(username)
              }
            }
        
          // @LINE:434
          case controllers_Team_apiShow75021_route(params@_) =>
            named("Team.apiShow") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.apiShow(id)
              }
            }
        
          // @LINE:435
          case controllers_Team_users75022_route(params@_) =>
            named("Team.users") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.users(id)
              }
            }
        
          // @LINE:436
          case controllers_Tournament_byTeam75023_route(params@_) =>
            named("Tournament.byTeam") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.byTeam(id)
              }
            }
        
          // @LINE:437
          case controllers_Swiss_byTeam75024_route(params@_) =>
            named("Swiss.byTeam") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.byTeam(id)
              }
            }
        
          // @LINE:438
          case controllers_Team_apiRequests75025_route(params@_) =>
            named("Team.apiRequests") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Team_59.apiRequests(id)
              }
            }
        
          // @LINE:439
          case controllers_Team_apiRequestProcess75026_route(params@_) =>
            named("Team.apiRequestProcess") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("userId", None), params.fromPath[String]("decision", None)) { (id, userId, decision) =>
                  Team_59.apiRequestProcess(id, userId, decision)
              }
            }
        
          // @LINE:568
          case controllers_Mod_eventStream75027_route(params@_) =>
            named("Mod.eventStream") {
              call { 
                  Mod_58.eventStream
              }
            }
        
          // @LINE:573
          case controllers_Irwin_eventStream75028_route(params@_) =>
            named("Irwin.eventStream") {
              call { 
                  Irwin_46.eventStream
              }
            }
        
          // @LINE:637
          case controllers_Api_index75029_route(params@_) =>
            named("Api.index") {
              call { 
                  Api_63.index
              }
            }
        
          // @LINE:638
          case controllers_Api_usersByIds75030_route(params@_) =>
            named("Api.usersByIds") {
              call { 
                  Api_63.usersByIds
              }
            }
        
          // @LINE:639
          case controllers_Puzzle_activity75031_route(params@_) =>
            named("Puzzle.activity") {
              call { 
                  Puzzle_48.activity
              }
            }
        
          // @LINE:640
          case controllers_Puzzle_apiDaily75032_route(params@_) =>
            named("Puzzle.apiDaily") {
              call { 
                  Puzzle_48.apiDaily
              }
            }
        
          // @LINE:641
          case controllers_Puzzle_activity75033_route(params@_) =>
            named("Puzzle.activity") {
              call { 
                  Puzzle_48.activity
              }
            }
        
          // @LINE:642
          case controllers_Puzzle_apiDashboard75034_route(params@_) =>
            named("Puzzle.apiDashboard") {
              call(params.fromPath[Int]("days", None)) { (days) =>
                  Puzzle_48.apiDashboard(days)
              }
            }
        
          // @LINE:643
          case controllers_Puzzle_apiShow75035_route(params@_) =>
            named("Puzzle.apiShow") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Puzzle_48.apiShow(id)
              }
            }
        
          // @LINE:644
          case controllers_Api_tournamentsByOwner75036_route(params@_) =>
            named("Api.tournamentsByOwner") {
              call(params.fromPath[String]("name", None), params.fromQuery[List[Int]]("status", None)) { (name, status) =>
                  Api_63.tournamentsByOwner(name, status)
              }
            }
        
          // @LINE:645
          case controllers_Api_user75037_route(params@_) =>
            named("Api.user") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  Api_63.user(name)
              }
            }
        
          // @LINE:646
          case controllers_Api_activity75038_route(params@_) =>
            named("Api.activity") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  Api_63.activity(name)
              }
            }
        
          // @LINE:647
          case controllers_User_apiReadNote75039_route(params@_) =>
            named("User.apiReadNote") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  User_20.apiReadNote(name)
              }
            }
        
          // @LINE:648
          case controllers_User_apiWriteNote75040_route(params@_) =>
            named("User.apiWriteNote") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  User_20.apiWriteNote(name)
              }
            }
        
          // @LINE:649
          case controllers_User_ratingHistory75041_route(params@_) =>
            named("User.ratingHistory") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  User_20.ratingHistory(name)
              }
            }
        
          // @LINE:650
          case controllers_User_tvExport75042_route(params@_) =>
            named("User.tvExport") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  User_20.tvExport(name)
              }
            }
        
          // @LINE:651
          case controllers_Api_perfStat75043_route(params@_) =>
            named("Api.perfStat") {
              call(params.fromPath[String]("name", None), params.fromPath[String]("perfKey", None)) { (name, perfKey) =>
                  Api_63.perfStat(name, perfKey)
              }
            }
        
          // @LINE:652
          case controllers_Mod_apiUserLog75044_route(params@_) =>
            named("Mod.apiUserLog") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  Mod_58.apiUserLog(name)
              }
            }
        
          // @LINE:653
          case controllers_Api_game75045_route(params@_) =>
            named("Api.game") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Api_63.game(id)
              }
            }
        
          // @LINE:654
          case controllers_Api_currentTournaments75046_route(params@_) =>
            named("Api.currentTournaments") {
              call { 
                  Api_63.currentTournaments
              }
            }
        
          // @LINE:655
          case controllers_Api_tournament75047_route(params@_) =>
            named("Api.tournament") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Api_63.tournament(id)
              }
            }
        
          // @LINE:656
          case controllers_Api_tournamentGames75048_route(params@_) =>
            named("Api.tournamentGames") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Api_63.tournamentGames(id)
              }
            }
        
          // @LINE:657
          case controllers_Api_tournamentResults75049_route(params@_) =>
            named("Api.tournamentResults") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Api_63.tournamentResults(id)
              }
            }
        
          // @LINE:658
          case controllers_Api_tournamentTeams75050_route(params@_) =>
            named("Api.tournamentTeams") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Api_63.tournamentTeams(id)
              }
            }
        
          // @LINE:659
          case controllers_Tournament_apiCreate75051_route(params@_) =>
            named("Tournament.apiCreate") {
              call { 
                  Tournament_2.apiCreate
              }
            }
        
          // @LINE:660
          case controllers_Tournament_apiUpdate75052_route(params@_) =>
            named("Tournament.apiUpdate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.apiUpdate(id)
              }
            }
        
          // @LINE:661
          case controllers_Tournament_apiJoin75053_route(params@_) =>
            named("Tournament.apiJoin") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.apiJoin(id)
              }
            }
        
          // @LINE:662
          case controllers_Tournament_apiWithdraw75054_route(params@_) =>
            named("Tournament.apiWithdraw") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.apiWithdraw(id)
              }
            }
        
          // @LINE:663
          case controllers_Tournament_apiTerminate75055_route(params@_) =>
            named("Tournament.apiTerminate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.apiTerminate(id)
              }
            }
        
          // @LINE:664
          case controllers_Tournament_apiTeamBattleUpdate75056_route(params@_) =>
            named("Tournament.apiTeamBattleUpdate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Tournament_2.apiTeamBattleUpdate(id)
              }
            }
        
          // @LINE:665
          case controllers_Swiss_apiCreate75057_route(params@_) =>
            named("Swiss.apiCreate") {
              call(params.fromPath[String]("teamId", None)) { (teamId) =>
                  Swiss_29.apiCreate(teamId)
              }
            }
        
          // @LINE:666
          case controllers_Swiss_apiUpdate75058_route(params@_) =>
            named("Swiss.apiUpdate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.apiUpdate(id)
              }
            }
        
          // @LINE:667
          case controllers_Swiss_apiJoin75059_route(params@_) =>
            named("Swiss.apiJoin") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.apiJoin(id)
              }
            }
        
          // @LINE:668
          case controllers_Swiss_apiTerminate75060_route(params@_) =>
            named("Swiss.apiTerminate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.apiTerminate(id)
              }
            }
        
          // @LINE:669
          case controllers_Swiss_apiShow75061_route(params@_) =>
            named("Swiss.apiShow") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Swiss_29.apiShow(id)
              }
            }
        
          // @LINE:670
          case controllers_Api_swissGames75062_route(params@_) =>
            named("Api.swissGames") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Api_63.swissGames(id)
              }
            }
        
          // @LINE:671
          case controllers_Api_swissResults75063_route(params@_) =>
            named("Api.swissResults") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Api_63.swissResults(id)
              }
            }
        
          // @LINE:672
          case controllers_Simul_apiList75064_route(params@_) =>
            named("Simul.apiList") {
              call { 
                  Simul_52.apiList
              }
            }
        
          // @LINE:673
          case controllers_Api_status75065_route(params@_) =>
            named("Api.status") {
              call { 
                  Api_63.status
              }
            }
        
          // @LINE:674
          case controllers_Api_usersStatus75066_route(params@_) =>
            named("Api.usersStatus") {
              call { 
                  Api_63.usersStatus
              }
            }
        
          // @LINE:675
          case controllers_Api_crosstable75067_route(params@_) =>
            named("Api.crosstable") {
              call(params.fromPath[String]("u1", None), params.fromPath[String]("u2", None)) { (u1, u2) =>
                  Api_63.crosstable(u1, u2)
              }
            }
        
          // @LINE:676
          case controllers_Api_gamesByUsersStream75068_route(params@_) =>
            named("Api.gamesByUsersStream") {
              call { 
                  Api_63.gamesByUsersStream
              }
            }
        
          // @LINE:677
          case controllers_Api_gamesByIdsStream75069_route(params@_) =>
            named("Api.gamesByIdsStream") {
              call(params.fromPath[String]("streamId", None)) { (streamId) =>
                  Api_63.gamesByIdsStream(streamId)
              }
            }
        
          // @LINE:678
          case controllers_Api_gamesByIdsStreamAddIds75070_route(params@_) =>
            named("Api.gamesByIdsStreamAddIds") {
              call(params.fromPath[String]("streamId", None)) { (streamId) =>
                  Api_63.gamesByIdsStreamAddIds(streamId)
              }
            }
        
          // @LINE:679
          case controllers_Api_eventStream75071_route(params@_) =>
            named("Api.eventStream") {
              call { 
                  Api_63.eventStream
              }
            }
        
          // @LINE:680
          case controllers_Api_moveStream75072_route(params@_) =>
            named("Api.moveStream") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Api_63.moveStream(id)
              }
            }
        
          // @LINE:681
          case controllers_Account_apiMe75073_route(params@_) =>
            named("Account.apiMe") {
              call { 
                  Account_8.apiMe
              }
            }
        
          // @LINE:682
          case controllers_Account_apiNowPlaying75074_route(params@_) =>
            named("Account.apiNowPlaying") {
              call { 
                  Account_8.apiNowPlaying
              }
            }
        
          // @LINE:683
          case controllers_Account_apiEmail75075_route(params@_) =>
            named("Account.apiEmail") {
              call { 
                  Account_8.apiEmail
              }
            }
        
          // @LINE:684
          case controllers_Account_apiKid75076_route(params@_) =>
            named("Account.apiKid") {
              call { 
                  Account_8.apiKid
              }
            }
        
          // @LINE:685
          case controllers_Account_apiKidPost75077_route(params@_) =>
            named("Account.apiKidPost") {
              call { 
                  Account_8.apiKidPost
              }
            }
        
          // @LINE:686
          case controllers_Pref_apiGet75078_route(params@_) =>
            named("Pref.apiGet") {
              call { 
                  Pref_1.apiGet
              }
            }
        
          // @LINE:687
          case controllers_Challenge_apiList75079_route(params@_) =>
            named("Challenge.apiList") {
              call { 
                  Challenge_32.apiList
              }
            }
        
          // @LINE:688
          case controllers_Setup_apiAi75080_route(params@_) =>
            named("Setup.apiAi") {
              call { 
                  Setup_50.apiAi
              }
            }
        
          // @LINE:689
          case controllers_Challenge_openCreate75081_route(params@_) =>
            named("Challenge.openCreate") {
              call { 
                  Challenge_32.openCreate
              }
            }
        
          // @LINE:690
          case controllers_Challenge_apiCreate75082_route(params@_) =>
            named("Challenge.apiCreate") {
              call(params.fromPath[String]("user", None)) { (user) =>
                  Challenge_32.apiCreate(user)
              }
            }
        
          // @LINE:691
          case controllers_Challenge_apiAccept75083_route(params@_) =>
            named("Challenge.apiAccept") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Challenge_32.apiAccept(id)
              }
            }
        
          // @LINE:692
          case controllers_Challenge_apiDecline75084_route(params@_) =>
            named("Challenge.apiDecline") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Challenge_32.apiDecline(id)
              }
            }
        
          // @LINE:693
          case controllers_Challenge_apiCancel75085_route(params@_) =>
            named("Challenge.apiCancel") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Challenge_32.apiCancel(id)
              }
            }
        
          // @LINE:694
          case controllers_Challenge_apiStartClocks75086_route(params@_) =>
            named("Challenge.apiStartClocks") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Challenge_32.apiStartClocks(id)
              }
            }
        
          // @LINE:695
          case controllers_Round_apiAddTime75087_route(params@_) =>
            named("Round.apiAddTime") {
              call(params.fromPath[String]("id", None), params.fromPath[Int]("seconds", None)) { (id, seconds) =>
                  Round_31.apiAddTime(id, seconds)
              }
            }
        
          // @LINE:696
          case controllers_Api_cloudEval75088_route(params@_) =>
            named("Api.cloudEval") {
              call { 
                  Api_63.cloudEval
              }
            }
        
          // @LINE:697
          case controllers_RelayTour_apiIndex75089_route(params@_) =>
            named("RelayTour.apiIndex") {
              call { 
                  RelayTour_38.apiIndex
              }
            }
        
          // @LINE:698
          case controllers_Importer_apiSendGame75090_route(params@_) =>
            named("Importer.apiSendGame") {
              call { 
                  Importer_13.apiSendGame
              }
            }
        
          // @LINE:699
          case controllers_BulkPairing_list75091_route(params@_) =>
            named("BulkPairing.list") {
              call { 
                  BulkPairing_22.list
              }
            }
        
          // @LINE:700
          case controllers_BulkPairing_create75092_route(params@_) =>
            named("BulkPairing.create") {
              call { 
                  BulkPairing_22.create
              }
            }
        
          // @LINE:701
          case controllers_BulkPairing_delete75093_route(params@_) =>
            named("BulkPairing.delete") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  BulkPairing_22.delete(id)
              }
            }
        
          // @LINE:702
          case controllers_BulkPairing_startClocks75094_route(params@_) =>
            named("BulkPairing.startClocks") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  BulkPairing_22.startClocks(id)
              }
            }
        
          // @LINE:704
          case controllers_Game_apiExportByUser75095_route(params@_) =>
            named("Game.apiExportByUser") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Game_5.apiExportByUser(username)
              }
            }
        
          // @LINE:705
          case controllers_Game_apiExportByUserImportedGames75096_route(params@_) =>
            named("Game.apiExportByUserImportedGames") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Game_5.apiExportByUserImportedGames(username)
              }
            }
        
          // @LINE:708
          case controllers_Analyse_externalEngineList75097_route(params@_) =>
            named("Analyse.externalEngineList") {
              call { 
                  Analyse_25.externalEngineList
              }
            }
        
          // @LINE:709
          case controllers_Analyse_externalEngineCreate75098_route(params@_) =>
            named("Analyse.externalEngineCreate") {
              call { 
                  Analyse_25.externalEngineCreate
              }
            }
        
          // @LINE:710
          case controllers_Analyse_externalEngineShow75099_route(params@_) =>
            named("Analyse.externalEngineShow") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Analyse_25.externalEngineShow(id)
              }
            }
        
          // @LINE:711
          case controllers_Analyse_externalEngineUpdate75100_route(params@_) =>
            named("Analyse.externalEngineUpdate") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Analyse_25.externalEngineUpdate(id)
              }
            }
        
          // @LINE:712
          case controllers_Analyse_externalEngineDelete75101_route(params@_) =>
            named("Analyse.externalEngineDelete") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Analyse_25.externalEngineDelete(id)
              }
            }
        
          // @LINE:715
          case controllers_Api_userGames75102_route(params@_) =>
            named("Api.userGames") {
              call(params.fromPath[String]("name", None)) { (name) =>
                  Api_63.userGames(name)
              }
            }
        
          // @LINE:718
          case controllers_PlayApi_botGameStream75103_route(params@_) =>
            named("PlayApi.botGameStream") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  PlayApi_11.botGameStream(id)
              }
            }
        
          // @LINE:719
          case controllers_PlayApi_botMove75104_route(params@_) =>
            named("PlayApi.botMove") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("uci", None), params.fromQuery[Option[Boolean]]("offeringDraw", Some(None))) { (id, uci, offeringDraw) =>
                  PlayApi_11.botMove(id, uci, offeringDraw)
              }
            }
        
          // @LINE:720
          case controllers_PlayApi_botOnlineApi75105_route(params@_) =>
            named("PlayApi.botOnlineApi") {
              call { 
                  PlayApi_11.botOnlineApi
              }
            }
        
          // @LINE:721
          case controllers_PlayApi_botCommand75106_route(params@_) =>
            named("PlayApi.botCommand") {
              call(params.fromPath[String]("cmd", None)) { (cmd) =>
                  PlayApi_11.botCommand(cmd)
              }
            }
        
          // @LINE:722
          case controllers_PlayApi_botCommandGet75107_route(params@_) =>
            named("PlayApi.botCommandGet") {
              call(params.fromPath[String]("cmd", None)) { (cmd) =>
                  PlayApi_11.botCommandGet(cmd)
              }
            }
        
          // @LINE:726
          case controllers_PlayApi_boardGameStream75108_route(params@_) =>
            named("PlayApi.boardGameStream") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  PlayApi_11.boardGameStream(id)
              }
            }
        
          // @LINE:727
          case controllers_PlayApi_boardMove75109_route(params@_) =>
            named("PlayApi.boardMove") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("uci", None), params.fromQuery[Option[Boolean]]("offeringDraw", Some(None))) { (id, uci, offeringDraw) =>
                  PlayApi_11.boardMove(id, uci, offeringDraw)
              }
            }
        
          // @LINE:728
          case controllers_Setup_boardApiHook75110_route(params@_) =>
            named("Setup.boardApiHook") {
              call { 
                  Setup_50.boardApiHook
              }
            }
        
          // @LINE:729
          case controllers_PlayApi_boardCommandPost75111_route(params@_) =>
            named("PlayApi.boardCommandPost") {
              call(params.fromPath[String]("cmd", None)) { (cmd) =>
                  PlayApi_11.boardCommandPost(cmd)
              }
            }
        
          // @LINE:730
          case controllers_PlayApi_boardCommandGet75112_route(params@_) =>
            named("PlayApi.boardCommandGet") {
              call(params.fromPath[String]("cmd", None)) { (cmd) =>
                  PlayApi_11.boardCommandGet(cmd)
              }
            }
        
          // @LINE:775
          case controllers_OAuth_tokenApply75113_route(params@_) =>
            named("OAuth.tokenApply") {
              call { 
                  OAuth_57.tokenApply
              }
            }
        
          // @LINE:776
          case controllers_OAuth_tokenRevoke75114_route(params@_) =>
            named("OAuth.tokenRevoke") {
              call { 
                  OAuth_57.tokenRevoke
              }
            }
        
          // @LINE:781
          case controllers_OAuth_challengeTokens75115_route(params@_) =>
            named("OAuth.challengeTokens") {
              call { 
                  OAuth_57.challengeTokens
              }
            }
        
          // @LINE:782
          case controllers_OAuth_testTokens75116_route(params@_) =>
            named("OAuth.testTokens") {
              call { 
                  OAuth_57.testTokens
              }
            }
        
      },
    
      "get-fishnet" -> {
        
          // @LINE:799
          case controllers_Main_getFishnet76000_route(params@_) =>
            named("Main.getFishnet") {
              call { 
                  Main_16.getFishnet
              }
            }
        
      },
    
      "signup" -> {
        
          // @LINE:500
          case controllers_Auth_signup77000_route(params@_) =>
            named("Auth.signup") {
              call { 
                  Auth_12.signup
              }
            }
        
          // @LINE:501
          case controllers_Auth_signupPost77001_route(params@_) =>
            named("Auth.signupPost") {
              call { 
                  Auth_12.signupPost
              }
            }
        
          // @LINE:503
          case controllers_Auth_checkYourEmail77002_route(params@_) =>
            named("Auth.checkYourEmail") {
              call { 
                  Auth_12.checkYourEmail
              }
            }
        
          // @LINE:504
          case controllers_Auth_fixEmail77003_route(params@_) =>
            named("Auth.fixEmail") {
              call { 
                  Auth_12.fixEmail
              }
            }
        
          // @LINE:505
          case controllers_Auth_signupConfirmEmail77004_route(params@_) =>
            named("Auth.signupConfirmEmail") {
              call(params.fromPath[String]("token", None)) { (token) =>
                  Auth_12.signupConfirmEmail(token)
              }
            }
        
      },
    
      "cli" -> {
        
          // @LINE:808
          case controllers_Dev_command78000_route(params@_) =>
            named("Dev.command") {
              call { 
                  Dev_33.command
              }
            }
        
      },
    
      "login" -> {
        
          // @LINE:495
          case controllers_Auth_login79000_route(params@_) =>
            named("Auth.login") {
              call { 
                  Auth_12.login
              }
            }
        
          // @LINE:496
          case controllers_Auth_authenticate79001_route(params@_) =>
            named("Auth.authenticate") {
              call { 
                  Auth_12.authenticate
              }
            }
        
      },
    
      "terms-of-service" -> {
        
          // @LINE:818
          case controllers_Page_tos80000_route(params@_) =>
            named("Page.tos") {
              call { 
                  Page_6.tos
              }
            }
        
      },
    
      "translation" -> {
        
          // @LINE:492
          case controllers_I18n_select81000_route(params@_) =>
            named("I18n.select") {
              call { 
                  I18n_15.select
              }
            }
        
      },
    
      "bookmark" -> {
        
          // @LINE:27
          case controllers_Game_bookmark82000_route(params@_) =>
            named("Game.bookmark") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Game_5.bookmark(gameId)
              }
            }
        
      },
    
      "game" -> {
        
          // @LINE:444
          case controllers_Game_exportOne83000_route(params@_) =>
            named("Game.exportOne") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Game_5.exportOne(gameId)
              }
            }
        
          // @LINE:445
          case controllers_Game_exportOne83001_route(params@_) =>
            named("Game.exportOne") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Game_5.exportOne(gameId)
              }
            }
        
          // @LINE:446
          case controllers_Export_legacyGameThumbnail83002_route(params@_) =>
            named("Export.legacyGameThumbnail") {
              call(params.fromPath[String]("gameId", None), params.fromQuery[Option[String]]("theme", None), params.fromQuery[Option[String]]("piece", None)) { (gameId, theme, piece) =>
                  Export_19.legacyGameThumbnail(gameId, theme, piece)
              }
            }
        
          // @LINE:447
          case controllers_Export_gameThumbnail83003_route(params@_) =>
            named("Export.gameThumbnail") {
              call(params.fromPath[String]("gameId", None), params.fromQuery[Option[String]]("theme", None), params.fromQuery[Option[String]]("piece", None)) { (gameId, theme, piece) =>
                  Export_19.gameThumbnail(gameId, theme, piece)
              }
            }
        
          // @LINE:448
          case controllers_Export_gif83004_route(params@_) =>
            named("Export.gif") {
              call(params.fromPath[String]("gameId", None), Param[String]("color", Right("white")), params.fromQuery[Option[String]]("theme", None), params.fromQuery[Option[String]]("piece", None)) { (gameId, color, theme, piece) =>
                  Export_19.gif(gameId, color, theme, piece)
              }
            }
        
          // @LINE:449
          case controllers_Export_gif83005_route(params@_) =>
            named("Export.gif") {
              call(params.fromPath[String]("gameId", None), params.fromPath[String]("color", None), params.fromQuery[Option[String]]("theme", None), params.fromQuery[Option[String]]("piece", None)) { (gameId, color, theme, piece) =>
                  Export_19.gif(gameId, color, theme, piece)
              }
            }
        
      },
    
      "mobile" -> {
        
          // @LINE:796
          case controllers_Main_mobile84000_route(params@_) =>
            named("Main.mobile") {
              call { 
                  Main_16.mobile
              }
            }
        
          // @LINE:813
          case controllers_Push_mobileRegister84001_route(params@_) =>
            named("Push.mobileRegister") {
              call(params.fromPath[String]("platform", None), params.fromPath[String]("deviceId", None)) { (platform, deviceId) =>
                  Push_23.mobileRegister(platform, deviceId)
              }
            }
        
          // @LINE:814
          case controllers_Push_mobileUnregister84002_route(params@_) =>
            named("Push.mobileUnregister") {
              call { 
                  Push_23.mobileUnregister
              }
            }
        
      },
    
      "how-to-cheat" -> {
        
          // @LINE:824
          case controllers_Page_loneBookmark85000_route(params@_) =>
            named("Page.loneBookmark") {
              call(Param[String]("bookmark", Right("how-to-cheat"))) { (bookmark) =>
                  Page_6.loneBookmark(bookmark)
              }
            }
        
      },
    
      "racer" -> {
        
          // @LINE:179
          case controllers_Racer_home86000_route(params@_) =>
            named("Racer.home") {
              call { 
                  Racer_45.home
              }
            }
        
          // @LINE:180
          case controllers_Racer_create86001_route(params@_) =>
            named("Racer.create") {
              call { 
                  Racer_45.create
              }
            }
        
          // @LINE:182
          case controllers_Racer_show86002_route(params@_) =>
            named("Racer.show") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Racer_45.show(id)
              }
            }
        
          // @LINE:183
          case controllers_Racer_rematch86003_route(params@_) =>
            named("Racer.rematch") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Racer_45.rematch(id)
              }
            }
        
          // @LINE:184
          case controllers_Racer_lobby86004_route(params@_) =>
            named("Racer.lobby") {
              call { 
                  Racer_45.lobby
              }
            }
        
      },
    
      "fishnet" -> {
        
          // @LINE:453
          case controllers_Fishnet_acquire87000_route(params@_) =>
            named("Fishnet.acquire") {
              call(params.fromQuery[Boolean]("slow", Some(false))) { (slow) =>
                  Fishnet_61.acquire(slow)
              }
            }
        
          // @LINE:454
          case controllers_Fishnet_analysis87001_route(params@_) =>
            named("Fishnet.analysis") {
              call(params.fromPath[String]("workId", None), params.fromQuery[Boolean]("slow", Some(false)), params.fromQuery[Boolean]("stop", Some(false))) { (workId, slow, stop) =>
                  Fishnet_61.analysis(workId, slow, stop)
              }
            }
        
          // @LINE:455
          case controllers_Fishnet_abort87002_route(params@_) =>
            named("Fishnet.abort") {
              call(params.fromPath[String]("workId", None)) { (workId) =>
                  Fishnet_61.abort(workId)
              }
            }
        
          // @LINE:456
          case controllers_Fishnet_keyExists87003_route(params@_) =>
            named("Fishnet.keyExists") {
              call(params.fromPath[String]("key", None)) { (key) =>
                  Fishnet_61.keyExists(key)
              }
            }
        
          // @LINE:457
          case controllers_Fishnet_status87004_route(params@_) =>
            named("Fishnet.status") {
              call { 
                  Fishnet_61.status
              }
            }
        
      },
    
      "games" -> {
        
          // @LINE:19
          case controllers_Search_index88000_route(params@_) =>
            named("Search.index") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Search_43.index(page)
              }
            }
        
          // @LINE:22
          case controllers_Game_exportByIds88001_route(params@_) =>
            named("Game.exportByIds") {
              call { 
                  Game_5.exportByIds
              }
            }
        
          // @LINE:24
          case controllers_Game_exportByUser88002_route(params@_) =>
            named("Game.exportByUser") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Game_5.exportByUser(username)
              }
            }
        
          // @LINE:36
          case controllers_Tv_games88003_route(params@_) =>
            named("Tv.games") {
              call { 
                  Tv_17.games
              }
            }
        
          // @LINE:37
          case controllers_Tv_gamesChannel88004_route(params@_) =>
            named("Tv.gamesChannel") {
              call(params.fromPath[String]("chanKey", None)) { (chanKey) =>
                  Tv_17.gamesChannel(chanKey)
              }
            }
        
          // @LINE:38
          case controllers_Tv_gameChannelReplacement88005_route(params@_) =>
            named("Tv.gameChannelReplacement") {
              call(params.fromPath[String]("chanKey", None), params.fromPath[String]("gameId", None), params.fromQuery[List[String]]("exclude", None)) { (chanKey, gameId, exclude) =>
                  Tv_17.gameChannelReplacement(chanKey, gameId, exclude)
              }
            }
        
      },
    
      "tutor" -> {
        
          // @LINE:760
          case controllers_Tutor_home89000_route(params@_) =>
            named("Tutor.home") {
              call { 
                  Tutor_7.home()
              }
            }
        
          // @LINE:761
          case controllers_Tutor_user89001_route(params@_) =>
            named("Tutor.user") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Tutor_7.user(username)
              }
            }
        
          // @LINE:762
          case controllers_Tutor_refresh89002_route(params@_) =>
            named("Tutor.refresh") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Tutor_7.refresh(username)
              }
            }
        
          // @LINE:763
          case controllers_Tutor_perf89003_route(params@_) =>
            named("Tutor.perf") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("perf", None)) { (username, perf) =>
                  Tutor_7.perf(username, perf)
              }
            }
        
          // @LINE:764
          case controllers_Tutor_openings89004_route(params@_) =>
            named("Tutor.openings") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("perf", None)) { (username, perf) =>
                  Tutor_7.openings(username, perf)
              }
            }
        
          // @LINE:765
          case controllers_Tutor_opening89005_route(params@_) =>
            named("Tutor.opening") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("perf", None), params.fromPath[String]("color", None), params.fromPath[String]("opening", None)) { (username, perf, color, opening) =>
                  Tutor_7.opening(username, perf, color, opening)
              }
            }
        
          // @LINE:766
          case controllers_Tutor_phases89006_route(params@_) =>
            named("Tutor.phases") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("perf", None)) { (username, perf) =>
                  Tutor_7.phases(username, perf)
              }
            }
        
          // @LINE:767
          case controllers_Tutor_time89007_route(params@_) =>
            named("Tutor.time") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("perf", None)) { (username, perf) =>
                  Tutor_7.time(username, perf)
              }
            }
        
      },
    
      "study" -> {
        
          // @LINE:194
          case controllers_Study_allDefault90000_route(params@_) =>
            named("Study.allDefault") {
              call(params.fromQuery[Int]("page", Some(1))) { (page) =>
                  Study_60.allDefault(page)
              }
            }
        
          // @LINE:195
          case controllers_Study_staffPicks90001_route(params@_) =>
            named("Study.staffPicks") {
              call { 
                  Study_60.staffPicks
              }
            }
        
          // @LINE:196
          case controllers_Study_all90002_route(params@_) =>
            named("Study.all") {
              call(params.fromPath[String]("order", None), params.fromQuery[Int]("page", Some(1))) { (order, page) =>
                  Study_60.all(order, page)
              }
            }
        
          // @LINE:197
          case controllers_Study_mine90003_route(params@_) =>
            named("Study.mine") {
              call(params.fromPath[String]("order", None), params.fromQuery[Int]("page", Some(1))) { (order, page) =>
                  Study_60.mine(order, page)
              }
            }
        
          // @LINE:198
          case controllers_Study_mineMember90004_route(params@_) =>
            named("Study.mineMember") {
              call(params.fromPath[String]("order", None), params.fromQuery[Int]("page", Some(1))) { (order, page) =>
                  Study_60.mineMember(order, page)
              }
            }
        
          // @LINE:199
          case controllers_Study_minePublic90005_route(params@_) =>
            named("Study.minePublic") {
              call(params.fromPath[String]("order", None), params.fromQuery[Int]("page", Some(1))) { (order, page) =>
                  Study_60.minePublic(order, page)
              }
            }
        
          // @LINE:200
          case controllers_Study_minePrivate90006_route(params@_) =>
            named("Study.minePrivate") {
              call(params.fromPath[String]("order", None), params.fromQuery[Int]("page", Some(1))) { (order, page) =>
                  Study_60.minePrivate(order, page)
              }
            }
        
          // @LINE:201
          case controllers_Study_mineLikes90007_route(params@_) =>
            named("Study.mineLikes") {
              call(params.fromPath[String]("order", None), params.fromQuery[Int]("page", Some(1))) { (order, page) =>
                  Study_60.mineLikes(order, page)
              }
            }
        
          // @LINE:202
          case controllers_Study_byOwnerDefault90008_route(params@_) =>
            named("Study.byOwnerDefault") {
              call(params.fromPath[String]("username", None), params.fromQuery[Int]("page", Some(1))) { (username, page) =>
                  Study_60.byOwnerDefault(username, page)
              }
            }
        
          // @LINE:203
          case controllers_Study_exportPgn90009_route(params@_) =>
            named("Study.exportPgn") {
              call(params.fromPath[String]("username", None)) { (username) =>
                  Study_60.exportPgn(username)
              }
            }
        
          // @LINE:204
          case controllers_Study_byOwner90010_route(params@_) =>
            named("Study.byOwner") {
              call(params.fromPath[String]("username", None), params.fromPath[String]("order", None), params.fromQuery[Int]("page", Some(1))) { (username, order, page) =>
                  Study_60.byOwner(username, order, page)
              }
            }
        
          // @LINE:205
          case controllers_Study_search90011_route(params@_) =>
            named("Study.search") {
              call(params.fromQuery[String]("q", Some("")), params.fromQuery[Int]("page", Some(1))) { (q, page) =>
                  Study_60.search(q, page)
              }
            }
        
          // @LINE:206
          case controllers_Study_show90012_route(params@_) =>
            named("Study.show") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.show(id)
              }
            }
        
          // @LINE:207
          case controllers_Study_create90013_route(params@_) =>
            named("Study.create") {
              call { 
                  Study_60.create
              }
            }
        
          // @LINE:208
          case controllers_Study_createAs90014_route(params@_) =>
            named("Study.createAs") {
              call { 
                  Study_60.createAs
              }
            }
        
          // @LINE:209
          case controllers_Study_pgn90015_route(params@_) =>
            named("Study.pgn") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.pgn(id)
              }
            }
        
          // @LINE:210
          case controllers_Study_chapterPgn90016_route(params@_) =>
            named("Study.chapterPgn") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("chapterId", None)) { (id, chapterId) =>
                  Study_60.chapterPgn(id, chapterId)
              }
            }
        
          // @LINE:211
          case controllers_Study_chapterGif90017_route(params@_) =>
            named("Study.chapterGif") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("chapterId", None), params.fromQuery[Option[String]]("theme", None), params.fromQuery[Option[String]]("piece", None)) { (id, chapterId, theme, piece) =>
                  Study_60.chapterGif(id, chapterId, theme, piece)
              }
            }
        
          // @LINE:212
          case controllers_Study_delete90018_route(params@_) =>
            named("Study.delete") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.delete(id)
              }
            }
        
          // @LINE:213
          case controllers_Study_cloneStudy90019_route(params@_) =>
            named("Study.cloneStudy") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.cloneStudy(id)
              }
            }
        
          // @LINE:214
          case controllers_Study_cloneApply90020_route(params@_) =>
            named("Study.cloneApply") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.cloneApply(id)
              }
            }
        
          // @LINE:215
          case controllers_Study_chapter90021_route(params@_) =>
            named("Study.chapter") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("chapterId", None)) { (id, chapterId) =>
                  Study_60.chapter(id, chapterId)
              }
            }
        
          // @LINE:216
          case controllers_Study_chapterMeta90022_route(params@_) =>
            named("Study.chapterMeta") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("chapterId", None)) { (id, chapterId) =>
                  Study_60.chapterMeta(id, chapterId)
              }
            }
        
          // @LINE:217
          case controllers_Study_embed90023_route(params@_) =>
            named("Study.embed") {
              call(params.fromPath[String]("id", None), params.fromPath[String]("chapterId", None)) { (id, chapterId) =>
                  Study_60.embed(id, chapterId)
              }
            }
        
          // @LINE:218
          case controllers_Study_clearChat90024_route(params@_) =>
            named("Study.clearChat") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.clearChat(id)
              }
            }
        
          // @LINE:219
          case controllers_Study_importPgn90025_route(params@_) =>
            named("Study.importPgn") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.importPgn(id)
              }
            }
        
          // @LINE:220
          case controllers_Study_multiBoard90026_route(params@_) =>
            named("Study.multiBoard") {
              call(params.fromPath[String]("id", None), params.fromQuery[Int]("page", Some(1))) { (id, page) =>
                  Study_60.multiBoard(id, page)
              }
            }
        
          // @LINE:221
          case controllers_Study_admin90027_route(params@_) =>
            named("Study.admin") {
              call(params.fromPath[String]("id", None)) { (id) =>
                  Study_60.admin(id)
              }
            }
        
          // @LINE:222
          case controllers_Study_topics90028_route(params@_) =>
            named("Study.topics") {
              call { 
                  Study_60.topics
              }
            }
        
          // @LINE:223
          case controllers_Study_setTopics90029_route(params@_) =>
            named("Study.setTopics") {
              call { 
                  Study_60.setTopics
              }
            }
        
          // @LINE:224
          case controllers_Study_byTopic90030_route(params@_) =>
            named("Study.byTopic") {
              call(params.fromPath[String]("topic", None), params.fromPath[String]("order", None), params.fromQuery[Int]("page", Some(1))) { (topic, order, page) =>
                  Study_60.byTopic(topic, order, page)
              }
            }
        
          // @LINE:225
          case controllers_Study_topicAutocomplete90031_route(params@_) =>
            named("Study.topicAutocomplete") {
              call { 
                  Study_60.topicAutocomplete
              }
            }
        
          // @LINE:226
          case controllers_Study_glyphs90032_route(params@_) =>
            named("Study.glyphs") {
              call(params.fromPath[String]("lang", None)) { (lang) =>
                  Study_60.glyphs(lang)
              }
            }
        
      },
    
      "practice" -> {
        
          // @LINE:274
          case controllers_Practice_index91000_route(params@_) =>
            named("Practice.index") {
              call { 
                  Practice_39.index
              }
            }
        
          // @LINE:275
          case controllers_Practice_chapter91001_route(params@_) =>
            named("Practice.chapter") {
              call(params.fromPath[String]("studyId", None), params.fromPath[String]("chapterId", None)) { (studyId, chapterId) =>
                  Practice_39.chapter(studyId, chapterId)
              }
            }
        
          // @LINE:276
          case controllers_Practice_config91002_route(params@_) =>
            named("Practice.config") {
              call { 
                  Practice_39.config
              }
            }
        
          // @LINE:277
          case controllers_Practice_configSave91003_route(params@_) =>
            named("Practice.configSave") {
              call { 
                  Practice_39.configSave
              }
            }
        
          // @LINE:278
          case controllers_Practice_reset91004_route(params@_) =>
            named("Practice.reset") {
              call { 
                  Practice_39.reset
              }
            }
        
          // @LINE:279
          case controllers_Practice_showSection91005_route(params@_) =>
            named("Practice.showSection") {
              call(params.fromPath[String]("sectionId", None)) { (sectionId) =>
                  Practice_39.showSection(sectionId)
              }
            }
        
          // @LINE:280
          case controllers_Practice_showStudySlug91006_route(params@_) =>
            named("Practice.showStudySlug") {
              call(params.fromPath[String]("sectionId", None), params.fromPath[String]("studySlug", None)) { (sectionId, studySlug) =>
                  Practice_39.showStudySlug(sectionId, studySlug)
              }
            }
        
          // @LINE:281
          case controllers_Practice_show91007_route(params@_) =>
            named("Practice.show") {
              call(params.fromPath[String]("sectionId", None), params.fromPath[String]("studySlug", None), params.fromPath[String]("studyId", None)) { (sectionId, studySlug, studyId) =>
                  Practice_39.show(sectionId, studySlug, studyId)
              }
            }
        
          // @LINE:282
          case controllers_Practice_showChapter91008_route(params@_) =>
            named("Practice.showChapter") {
              call(params.fromPath[String]("sectionId", None), params.fromPath[String]("studySlug", None), params.fromPath[String]("studyId", None), params.fromPath[String]("chapterId", None)) { (sectionId, studySlug, studyId, chapterId) =>
                  Practice_39.showChapter(sectionId, studySlug, studyId, chapterId)
              }
            }
        
          // @LINE:283
          case controllers_Practice_complete91009_route(params@_) =>
            named("Practice.complete") {
              call(params.fromPath[String]("chapterId", None), params.fromPath[Int]("moves", None)) { (chapterId, moves) =>
                  Practice_39.complete(chapterId, moves)
              }
            }
        
      },
    
      "setup" -> {
        
          // @LINE:465
          case controllers_Setup_ai92000_route(params@_) =>
            named("Setup.ai") {
              call { 
                  Setup_50.ai
              }
            }
        
          // @LINE:466
          case controllers_Setup_friend92001_route(params@_) =>
            named("Setup.friend") {
              call(params.fromQuery[Option[String]]("user", Some(None))) { (user) =>
                  Setup_50.friend(user)
              }
            }
        
          // @LINE:467
          case controllers_Setup_like92002_route(params@_) =>
            named("Setup.like") {
              call(params.fromPath[String]("sri", None), params.fromPath[String]("gameId", None)) { (sri, gameId) =>
                  Setup_50.like(sri, gameId)
              }
            }
        
          // @LINE:468
          case controllers_Setup_hook92003_route(params@_) =>
            named("Setup.hook") {
              call(params.fromPath[String]("sri", None)) { (sri) =>
                  Setup_50.hook(sri)
              }
            }
        
          // @LINE:469
          case controllers_Setup_filterForm92004_route(params@_) =>
            named("Setup.filterForm") {
              call { 
                  Setup_50.filterForm
              }
            }
        
          // @LINE:470
          case controllers_Setup_validateFen92005_route(params@_) =>
            named("Setup.validateFen") {
              call { 
                  Setup_50.validateFen
              }
            }
        
      },
    
      "oauth" -> {
        
          // @LINE:770
          case controllers_OAuth_authorize93000_route(params@_) =>
            named("OAuth.authorize") {
              call { 
                  OAuth_57.authorize
              }
            }
        
          // @LINE:771
          case controllers_OAuth_legacyTokenApply93001_route(params@_) =>
            named("OAuth.legacyTokenApply") {
              call { 
                  OAuth_57.legacyTokenApply
              }
            }
        
          // @LINE:772
          case controllers_OAuth_legacyAuthorize93002_route(params@_) =>
            named("OAuth.legacyAuthorize") {
              call { 
                  OAuth_57.legacyAuthorize
              }
            }
        
          // @LINE:773
          case controllers_OAuth_authorizeApply93003_route(params@_) =>
            named("OAuth.authorizeApply") {
              call { 
                  OAuth_57.authorizeApply
              }
            }
        
          // @LINE:774
          case controllers_OAuth_revokeClient93004_route(params@_) =>
            named("OAuth.revokeClient") {
              call { 
                  OAuth_57.revokeClient
              }
            }
        
      },
    
      "password" -> {
        
          // @LINE:506
          case controllers_Auth_passwordReset94000_route(params@_) =>
            named("Auth.passwordReset") {
              call { 
                  Auth_12.passwordReset
              }
            }
        
          // @LINE:507
          case controllers_Auth_passwordResetApply94001_route(params@_) =>
            named("Auth.passwordResetApply") {
              call { 
                  Auth_12.passwordResetApply
              }
            }
        
          // @LINE:508
          case controllers_Auth_passwordResetSent94002_route(params@_) =>
            named("Auth.passwordResetSent") {
              call(params.fromPath[String]("email", None)) { (email) =>
                  Auth_12.passwordResetSent(email)
              }
            }
        
          // @LINE:509
          case controllers_Auth_passwordResetConfirm94003_route(params@_) =>
            named("Auth.passwordResetConfirm") {
              call(params.fromPath[String]("token", None)) { (token) =>
                  Auth_12.passwordResetConfirm(token)
              }
            }
        
          // @LINE:510
          case controllers_Auth_passwordResetConfirmApply94004_route(params@_) =>
            named("Auth.passwordResetConfirmApply") {
              call(params.fromPath[String]("token", None)) { (token) =>
                  Auth_12.passwordResetConfirmApply(token)
              }
            }
        
      },
    
      "costs" -> {
        
          // @LINE:800
          case controllers_Main_costs95000_route(params@_) =>
            named("Main.costs") {
              call { 
                  Main_16.costs
              }
            }
        
      },
    
      "round-next" -> {
        
          // @LINE:324
          case controllers_Round_next96000_route(params@_) =>
            named("Round.next") {
              call(params.fromPath[String]("gameId", None)) { (gameId) =>
                  Round_31.next(gameId)
              }
            }
        
      },
    
      "whats-next" -> {
        
          // @LINE:325
          case controllers_Round_whatsNext97000_route(params@_) =>
            named("Round.whatsNext") {
              call(params.fromPath[String]("fullId", None)) { (fullId) =>
                  Round_31.whatsNext(fullId)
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
