# Rebel Alliance Mission Planner · Starter

Point de départ du TP du module M1. L'énoncé est fourni à part (TP jour 1, 2 et 3).

## Technologies

- Java 25
- Spring Boot 4.2
- Maven (wrapper fourni)

## Lancer

Depuis IntelliJ IDEA (classe `RebelAllianceMissionPlannerApplication`), ou en ligne de commande :

```bash
mvnw.cmd spring-boot:run
mvnw.cmd clean test
```

L'API écoute sur `http://localhost:8080`.

**Swagger UI** (documentation interactive, générée automatiquement par `springdoc-openapi`) : <http://localhost:8080/swagger-ui.html>. La description OpenAPI brute est sur <http://localhost:8080/v3/api-docs>.

## API

### Routes

| Verbe | Route | Rôle | Réponse |
|---|---|---|---|
| `GET` | `/vaisseaux` | Lister les vaisseaux | `200` + liste |
| `GET` | `/vaisseaux/{id}` | Voir un vaisseau | `200` |
| `GET` | `/planetes` | Lister les planètes | `200` + liste |
| `GET` | `/planetes/{id}` | Voir une planète | `200` |
| `GET` | `/personnages` | Lister les personnages | `200` + liste |
| `GET` | `/personnages/{id}` | Voir un personnage | `200` |
| `POST` | `/missions` | Créer une mission | `201` + en-tête `Location` |
| `GET` | `/missions` | Lister les missions | `200` + liste |
| `GET` | `/missions/{id}` | Voir une mission (avec les noms) | `200`, ou `404` si elle n'existe pas |

> Pour l'instant, une mission invalide (élément introuvable, équipage trop nombreux, vaisseau déjà engagé, nom ou équipage vide) répond **500** : la traduction des erreurs en codes HTTP arrive dans la partie B.

**Identifiants du catalogue** (ceux de SWAPI) :
- planètes : 1 Tatooine, 2 Alderaan, 3 Yavin IV, 4 Hoth ;
- vaisseaux : 9 Death Star, 10 Millennium Falcon, 12 X-wing, 17 Rebel transport ;
- personnages : 1, 5, 9, 13, 14, 18, 19, 25, 31.

### Format des réponses

Une liste est toujours renvoyée dans un objet, avec son total :

```json
{ "total": 4, "elements": [ { "id": 1, "nom": "Tatooine" }, ... ] }
```

Un élément du catalogue :

```json
{ "id": 10, "nom": "Millennium Falcon" }
```

Une mission :

```json
{
  "id": 1,
  "nom": "Evacuation de Hoth",
  "planete": { "id": 4, "nom": "Hoth" },
  "vaisseau": { "id": 10, "nom": "Millennium Falcon" },
  "equipage": [ { "id": 13, "nom": "Chewbacca" }, { "id": 14, "nom": "Han Solo" } ]
}
```

### Exemples `curl`

Consulter le catalogue :

```bash
curl http://localhost:8080/vaisseaux
curl http://localhost:8080/vaisseaux/10
curl http://localhost:8080/planetes
curl http://localhost:8080/planetes/4
curl http://localhost:8080/personnages
curl http://localhost:8080/personnages/14
```

Créer une mission (`-i` affiche le code `201` et l'en-tête `Location`) :

```bash
curl -i -X POST http://localhost:8080/missions \
  -H "Content-Type: application/json" \
  -d '{"nom": "Evacuation de Hoth", "planeteId": 4, "vaisseauId": 10, "personnageIds": [13, 14]}'
```

Lister les missions, puis en voir une :

```bash
curl http://localhost:8080/missions
curl http://localhost:8080/missions/1
```

## Stockage des missions

Réglé dans `src/main/resources/application.yml` :

| Propriété | Rôle | Valeurs |
|---|---|---|
| `missions.stockage` | Où sont gardées les missions | `fichier` (conservées au redémarrage) ou `memoire` (perdues au redémarrage) |
| `missions.fichier` | Chemin du fichier JSON, relatif au dossier de lancement | `data/missions.json` par défaut |

Si le fichier n'existe pas, la liste des missions est vide ; le fichier et son dossier sont créés à la première écriture. Le dossier `data/` n'est pas versionné.

### Format du fichier

Un tableau JSON de missions. Seuls les identifiants du catalogue sont enregistrés, les noms sont relus dans le catalogue :

```json
[
  {
    "id": 1,
    "nom": "Evacuation de Hoth",
    "status": "PLANIFIEE",
    "planeteId": 4,
    "vaisseauId": 10,
    "personnageIds": [13, 14]
  }
]
```

`status` vaut `PLANIFIEE` ou `TERMINEE`.

## Ce que le starter fournit

Le **catalogue écrit en dur** du jour 1, réparti selon les couches vues en cours :

| Type (`model`) | Contrat (`repository`) | Implémentation en dur (`repository`) |
|---|---|---|
| `Vaisseau` (id, nom, capacité de passagers) | `VaisseauRepository` | `VaisseauRepositoryInMemory` |
| `Planete` (id, nom) | `PlaneteRepository` | `PlaneteRepositoryInMemory` |
| `Personnage` (id, nom) | `PersonnageRepository` | `PersonnageRepositoryInMemory` |

Les identifiants sont ceux de [SWAPI](https://swapi.dev). Les implémentations sont des beans Spring (`@Repository`) : il suffit de demander le contrat dans un constructeur.

> Les noms des classes, des attributs, des méthodes et des packages **ne sont pas imposés** : renommez, déplacez, complétez librement.

Tout le reste (missions, règles métier, API, persistance, client SWAPI) est à écrire.
