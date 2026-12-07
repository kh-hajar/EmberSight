package embersight.streaming

/** TODO (Phase 4) :
  *  1. readStream depuis Kafka (topics fire-hotspots et weather)
  *  2. Joindre feux et météo par zoneId (fenêtres glissantes + watermark)
  *  3. Calculer le score via RiskScorer
  *  4. Écrire : HDFS (Parquet + checkpoint), HBase, PostgreSQL (foreachBatch)
  *  5. Publier les alertes dans le topic risk-alerts
  */
object StreamingJob {
  def main(args: Array[String]): Unit = println("StreamingJob : à implémenter (Phase 4)")
}
