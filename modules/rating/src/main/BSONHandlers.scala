package lila.rating

import lila.db.dsl._
import lila.common.Iso

object BSONHandlers {

  implicit val perfTypeIdIso: lila.common.Iso.IntIso[lila.rating.PerfType] = Iso.int[PerfType](
    from = id => PerfType.byId get id err s"Invalid perf type id $id",
    to = pt => pt.id
  )

  implicit val perfTypeKeyIso: lila.common.Iso.StringIso[lila.rating.PerfType] = Iso.string[PerfType](
    from = key => PerfType(key) err s"Invalid perf type key $key",
    to = pt => pt.key
  )

  implicit val perfTypeIdHandler: reactivemongo.api.bson.BSONHandler[lila.rating.PerfType]  = intIsoHandler(perfTypeIdIso)
  implicit val perfTypeKeyHandler: reactivemongo.api.bson.BSONHandler[lila.rating.PerfType] = stringIsoHandler(perfTypeKeyIso)
}
