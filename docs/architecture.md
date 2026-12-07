# Architecture d'EmberSight

> Coller ici le schéma d'architecture (export image dans docs/images/).

## Deux chaînes
- Batch (historique) : Airflow -> HDFS (brut) -> Spark batch (RDD, DataFrame, SQL) -> MLlib -> Hive/Impala
- Streaming (temps réel) : Producers Scala -> Kafka (+ Zookeeper) -> Spark Streaming -> score de risque -> HDFS, HBase, PostgreSQL
- Affichage : Grafana (carte de risque, compteurs, alertes)

## Topics Kafka
| Topic | Contenu | Producteur | Consommateur |
|---|---|---|---|
| fire-hotspots | FireEvent (JSON) | FirmsProducer / ReplayProducer | Spark Streaming |
| weather | WeatherReading (JSON) | WeatherProducer / ReplayProducer | Spark Streaming |
| risk-alerts | ZoneRisk (score élevé) | Spark Streaming | Consumer d'alertes |

## Choix techniques (à compléter au fil du projet)
- Zone d'étude :
- Taille de grille :
- Variables du modèle :
- Pourquoi PostgreSQL pour Grafana : Grafana n'a pas de connecteur natif HBase / Impala.
