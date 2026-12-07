package embersight.producers

/** TODO (Phase 2) :
  *  1. Lire FIRMS_MAP_KEY et AREA_BBOX depuis l'environnement
  *  2. Appeler l'API FIRMS (CSV) : /api/area/csv/{MAP_KEY}/VIIRS_SNPP_NRT/{bbox}/1
  *  3. Transformer chaque ligne en FireEvent (calculer zoneId)
  *  4. Publier en JSON dans le topic "fire-hotspots"
  */
object FirmsProducer {
  def main(args: Array[String]): Unit = {
    println("FirmsProducer : à implémenter (Phase 2)")
  }
}
