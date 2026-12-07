package embersight.models

/** Un point de chaleur détecté par satellite (NASA FIRMS). */
case class FireEvent(
  detectedAt: String,   // ISO-8601, ex : 2025-08-14T12:30:00Z
  latitude: Double,
  longitude: Double,
  frp: Double,          // puissance radiative du feu (MW)
  confidence: String,
  zoneId: String        // cellule de grille, ex : "z_3512_-0612"
)

/** Une mesure ou prévision météo pour une zone. */
case class WeatherReading(
  observedAt: String,
  zoneId: String,
  temperatureC: Double,
  humidityPct: Double,
  windSpeedKmh: Double,
  windDirDeg: Double,
  precipitationMm: Double
)

/** Score de risque calculé par Spark Streaming. */
case class ZoneRisk(
  zoneId: String,
  latitude: Double,
  longitude: Double,
  riskScore: Double,    // 0 à 100
  riskLevel: String,    // faible | moyen | eleve | extreme
  updatedAt: String
)
