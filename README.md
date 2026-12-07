# EmberSight

Plateforme Big Data d'estimation du risque d'incendie de forêt, en batch et en temps réel.

Les satellites de la NASA (FIRMS) détectent les feux déjà déclarés. EmberSight analyse l'historique
des feux et la météo (Open-Meteo) pour estimer, zone par zone, le risque d'incendie des prochaines
24 à 72 heures. Le projet ne prétend pas prédire le départ exact d'un feu : il identifie les zones dangereuses.

Projet du module Big Data / Data Engineering (binôme).

## Architecture

```
Sources (FIRMS + Open-Meteo)
   ├─ Batch :  Airflow → HDFS → Spark batch (RDD, DataFrame, SQL) → MLlib → Hive/Impala
   └─ Temps réel : Producers Scala → Kafka (+ Zookeeper) → Spark Streaming → HDFS / HBase / PostgreSQL
                                                                                  ↓
                                                                               Grafana
```

Détails : [docs/architecture.md](docs/architecture.md)

## Technologies
Hadoop HDFS, Apache Spark (RDD, DataFrame, Spark SQL, Structured Streaming, MLlib) en Scala,
Apache Kafka, Zookeeper, Hive / Impala, HBase, Airflow, PostgreSQL, Grafana, Docker Compose.

## Structure du dépôt

| Dossier | Contenu |
|---|---|
| `docker/` | docker-compose et configuration de l'infrastructure |
| `producers/` | Producers Kafka en Scala (FIRMS, météo, rejeu pour la démo) |
| `spark-batch/` | Jobs Spark batch en Scala (nettoyage, variables, entraînement ML) |
| `spark-streaming/` | Job Spark Structured Streaming en Scala (score de risque en direct) |
| `sql/` | Tables externes Hive/Impala et requêtes analytiques |
| `airflow/` | DAGs d'orchestration |
| `grafana/` | Dashboards et provisioning |
| `data/` | Données locales (ignorées par Git, voir `.gitignore`) |
| `docs/` | Documentation, schémas, brouillon du rapport |

## Prérequis
- Docker Desktop (ou Docker Engine + Compose v2)
- JDK 11 ou 17 et sbt (pour compiler le Scala)
- Git
- Une clé NASA FIRMS gratuite : https://firms.modaps.eosdis.nasa.gov/api/map_key/
- Au moins 8 Go de RAM libres conseillés pour la pile complète

## Démarrage rapide

```bash
# 1. Cloner et se placer sur dev
git clone <URL_DU_DEPOT>
cd embersight
git checkout dev

# 2. Configurer les variables d'environnement
cp .env.example .env
# puis ouvrir .env et renseigner FIRMS_MAP_KEY

# 3. Lancer l'infrastructure
docker compose -f docker/docker-compose.yml up -d

# 4. Vérifier que les topics Kafka existent
docker compose -f docker/docker-compose.yml logs kafka-init
```

Test rapide de Kafka :

```bash
# Terminal 1 : écouter
docker exec -it ew-kafka kafka-console-consumer --bootstrap-server kafka:29092 --topic fire-hotspots --from-beginning
# Terminal 2 : envoyer un message
docker exec -it ew-kafka kafka-console-producer --bootstrap-server kafka:29092 --topic fire-hotspots
> {"test": "hello"}
```

Compiler un module Scala (exemple) :

```bash
cd producers && sbt compile
```

## Avancement

- [ ] Phase 0 : cadrage et dépôt
- [ ] Phase 1 : infrastructure Docker
- [ ] Phase 2 : ingestion (Kafka + producers)
- [ ] Phase 3 : batch Spark + Hive/Impala + Airflow
- [ ] Phase 4 : streaming Spark (MVP)
- [ ] Phase 5 : modèle ML
- [ ] Phase 6 : dashboard Grafana
- [ ] Phase 7 : qualité et tests
- [ ] Phase 8 : rapport, PPTX, démo

## Travailler en équipe
Voir [docs/GIT_WORKFLOW.md](docs/GIT_WORKFLOW.md). En résumé : une branche `feature/...` par tâche,
Pull Request vers `dev`, `main` réservée aux versions stables.


## Sources de données
- NASA FIRMS : https://firms.modaps.eosdis.nasa.gov
- Open-Meteo : https://open-meteo.com
