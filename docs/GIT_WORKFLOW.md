# Workflow Git

## Branches
- main : version stable, rendue au prof. On n'y pousse que depuis dev, quand tout marche.
- dev : branche d'intégration. Tout le travail y converge.
- feature/<phase>-<sujet> : une branche par tâche, créée depuis dev.
  Exemples : feature/p2-firms-producer, feature/p3-batch-features, feature/p4-streaming-job

## Au quotidien
```bash
git checkout dev && git pull
git checkout -b feature/p2-firms-producer
# ... travailler ...
git add . && git commit -m "feat(producers): lecture de l'API FIRMS"
git push -u origin feature/p2-firms-producer
# Ouvrir une Pull Request vers dev sur GitHub, l'autre personne relit et fusionne.
```

## Messages de commit
`type(zone): description courte`
Types : feat (nouveauté), fix (correction), docs, chore (config), refactor, test.
Zones : producers, batch, streaming, sql, airflow, grafana, docker, docs.

## Règles
1. Jamais de commit direct sur main.
2. Faire un `git pull` avant de commencer à travailler.
3. Jamais de clé API, mot de passe ni gros fichier de données dans Git.
4. Une PR petite et claire vaut mieux qu'une PR énorme.
