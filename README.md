
# Devoir Docker - Hello Server

## Description

Application web Java 21 conteneurisee avec Docker.
Ce projet permet d'experimenter les principales
instructions du Dockerfile et les pratiques DevOps.

## Technologies

- Java 21
- Maven
- Docker
- Docker Compose
- Git et GitHub

## Versions des images

| Version | Description | Taille |
|---------|-------------|--------|
| mono | Construction mono-etape | 558 MB |
| v1 | Multi-stage et optimisation du cache | 214 MB |
| v2 | ARG, ENV et EXPOSE | 214 MB |
| v3 | ENTRYPOINT et CMD | 214 MB |
| v4 | USER et HEALTHCHECK | A completer |

## Construction de l'image v3

```bash
docker build -t hello-server:v3 .
```

## Lancement du conteneur

```bash
docker run -d --name hello -p 8081:8080 hello-server:v3
```

Application accessible sur http://localhost:8081

## Repartition du travail

### Personne 1

- Partie 1 : Application Java
- Partie 2 : Construction et optimisation des images
- Partie 3 : ARG, ENV et EXPOSE
- Partie 4 : CMD et ENTRYPOINT
- Questions Q1 a Q16
- Tableau de bilan des versions mono a v3

### Niama

- Partie 5 : Securite et surveillance
- Partie 6 : Publication sur Docker Hub
- Partie 7 : Finalisation du bilan
- Partie 8 : Volumes et Docker Compose
- Questions Q17 a Q26

## Tests de l’image hello-server:v3 — Niama

Image construite avec `docker build -t hello-server:v3 .`.

| Test | Résultat observé |
|---|---|
| `GREETING=Bonjour` sur le port 8083 | La réponse commence par `Bonjour`. |
| `GREETING=Salam` sur le port 8084 | La réponse commence par `Salam`. |
| Sans fournir `GREETING` sur le port 8085 | La réponse : `Bonjour depuis la machine 2d4b3f9bb0d3 !`. |
| Publication automatique avec `-P` | `docker port` indique le port `32768` sur mon PC. |
| Vérification avec `docker inspect` | Les conteneurs ont respectivement `GREETING=Bonjour` et `GREETING=Salam`. |

Image publiée sur Docker Hub : `niamalaa/hello-server:v3`

L’image v3 a été testée avec GREETING=Bonjour, GREETING=Salam et sans valeur fournie au démarrage, avec Bonjour comme message par défaut. Elle a aussi été publiée sur Docker Hub.

Le serveur lancé avec Docker Compose répond avec Salam sur le port 8087. Après avoir recréé le conteneur, le fichier /data/preuve.txt contient toujours test-volume

## Partie 8 — Docker Compose et volumes

- Le serveur lancé avec Docker Compose répond `Salam` sur le port `8087`.
- Après `docker compose down` puis `docker compose up -d`, le fichier
  `/data/preuve.txt` contient toujours `test-volume`. Le volume nommé
  `hello-data` a conservé le fichier entre les deux conteneurs.