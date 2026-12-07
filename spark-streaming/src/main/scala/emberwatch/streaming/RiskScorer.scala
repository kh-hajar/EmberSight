package embersight.streaming

/** Logique métier pure (facile à tester) : calcul du score de risque.
  * Version 1 (règles) : vent fort + humidité basse + température élevée + feu proche.
  * Version 2 (Phase 5) : remplacer / compléter par le modèle MLlib.
  */
object RiskScorer {
  def levelOf(score: Double): String =
    if (score >= 80) "extreme"
    else if (score >= 60) "eleve"
    else if (score >= 30) "moyen"
    else "faible"

  // TODO (Phase 4) : def score(temp: Double, humidity: Double, wind: Double, nearbyFires: Int): Double
}
