# docker/

Infrastructure locale d'EmberSight.

```bash
# Depuis la racine du dépôt
docker compose -f docker/docker-compose.yml up -d
docker compose -f docker/docker-compose.yml logs kafka-init     # voir les topics créés
docker compose -f docker/docker-compose.yml down                # arrêter
docker compose -f docker/docker-compose.yml down -v             # arrêter et effacer les données
```

Ports : Zookeeper 2181, Kafka 9092 (depuis votre machine), kafka:29092 (entre conteneurs).
