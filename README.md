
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

  **Q20.** Meryam a récupéré l’image `niamalaa/hello-server:1.0` depuis Docker Hub
avec `docker pull`. Elle a obtenu la même salutation (`Bonjour`), avec un nom
de machine différent. Chez elle, `7347958d6689` correspond à l’identifiant
court de son conteneur affiché par `docker ps`. Chez moi, le test par défaut
avait affiché `2d4b3f9bb0d3`.

**Q21 — Sans volume.** Après la suppression et la recréation du conteneur,
le deuxième `curl.exe` renvoie `404 Not Found`. Le fichier `bonjour.txt`
avait été copié dans le système de fichiers du premier conteneur. Il a
donc disparu avec lui.

**Q22 — Avec un volume nommé.** Après la recréation du conteneur, le deuxième
`curl.exe` renvoie `200 OK` et affiche `Bonjour depuis Niama`. Le volume
`pages` a conservé le fichier `bonjour.txt`. Le nouveau conteneur a monté
ce même volume et a retrouvé le fichier sans refaire `docker cp`.
La commande `docker volume ls` affiche le volume `pages`.


Q23. La modification de bonjour.txt est visible immédiatement, sans docker cp. Le bind mount permet à Nginx de lire directement le dossier de mon PC. Un volume nommé est géré par Docker. J’utiliserais un volume nommé pour les données d’une base et un bind mount pour modifier du code source depuis mon éditeur.

Q24. Le service fr correspond à docker run -d -p 8081:8080 niamalaa/hello-server:1.0. Le service ar correspond à docker run -d -p 8082:8080 -e GREETING=Salam niamalaa/hello-server:1.0. Docker Compose a créé le réseau devoir-docker_default.

Q25. Le service ar répond Salam depuis la machine 06d85cc29fad !. Docker Compose permet à fr de joindre ar par son nom sur le réseau devoir-docker_default. La requête utilise le port interne 8080. Le port publié 8082 n’a pas servi.

Q26. Après docker compose down puis docker compose up -d, les anciennes lignes du journal sont toujours présentes. Les nouvelles affichent le nom de machine 2cdf1a5be26f au lieu de a607d227da84, ce qui montre que le conteneur fr a été recréé. Le volume devoir-docker_journal a conservé le fichier /data/log.txt. Avec docker compose down -v, ce volume et son journal seraient supprimés. Au prochain démarrage, un nouveau journal serait créé.

partie 7

| v3 | ENTRYPOINT + CMD | 295 MB (DISK USAGE) | 7 | root (par défaut) | Aucun |

v4 vide