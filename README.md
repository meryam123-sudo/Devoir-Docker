
# Devoir Docker - Hello Server

## Description

Application web Java 21 conteneurisée avec Docker.
Ce projet permet d'expérimenter les principales instructions
du Dockerfile et les pratiques DevOps.

## Technologies

- Java 21
- Maven
- Docker
- Docker Compose
- Git et GitHub

## Répartition du travail

### Meryam — Personne 1

- Partie 1 : Application Java
- Partie 2 : Construction et optimisation des images
- Partie 3 : ARG, ENV et EXPOSE
- Partie 4 : CMD et ENTRYPOINT
- Questions Q1 à Q16
- Tableau de bilan des versions mono à v3
- Test croisé de l'image Docker Hub
- Fusion et validation finale du projet

### Niama — Personne 2

- Partie 6 : Publication sur Docker Hub
- Partie 7 : Finalisation du bilan
- Partie 8 : Volumes et Docker Compose
- Questions Q20 à Q26
- Tests complémentaires de l'image v3

La partie 5 étant optionnelle, elle n'a pas été réalisée.

## Construction de l'image v3

```bash
docker build -t hello-server:v3 .
```

## Lancement du conteneur

```bash
docker run -d --name hello -p 8081:8080 hello-server:v3
```

Application accessible sur http://localhost:8081

---

## Partie 1 — Application Java

**Q1.** Le nom de machine affiché est `DESKTOP-Q8ID574`,
correspondant à l'ordinateur de Meryam.

**Q2.** Le serveur reste actif pour recevoir les requêtes HTTP.
Le conteneur reste donc en cours d'exécution tant que le serveur
fonctionne.

**Q3.** Le serveur lit la variable d'environnement `GREETING`.
Si elle n'est pas définie, il utilise `Bonjour`.

---

## Partie 2 — Construction des images

**Q4.** Le nom affiché est `414973869c0b`. Il correspond à
l'identifiant court du conteneur affiché par `docker ps`.

**Q5.** Le conteneur reste actif, contrairement à HelloWorld
qui se termine après avoir affiché son message.

**Q6.** L'image mono fait 558 MB. Elle contient également
Maven, le JDK, le code source et les dépendances de construction.

**Q7.** L'image mono fait 558 MB contre 214 MB pour v1,
soit une réduction d'environ 61,6 %. Le build multi-étapes
conserve uniquement les éléments nécessaires à l'exécution.

**Q8.** Maven et le code source ne sont pas présents dans
l'image v1. Le dossier `/app` contient uniquement `app.jar`.

**Q9.** Le JRE permet d'exécuter Java, mais ne contient pas
les outils nécessaires à la compilation du projet.

**Q10.** Les étapes `COPY pom.xml` et
`RUN mvn -q -B dependency:go-offline` sont mises en cache.
Les étapes liées au code source modifié et à sa compilation
doivent être reconstruites.

### Comparaison des temps de construction

| Construction | Durée |
|---|---|
| Avant optimisation | 30,59 secondes |
| Après optimisation | 15,15 secondes |
| Gain de temps | Environ 50,5 % |

L'optimisation consiste à placer les éléments qui changent
rarement, comme le fichier pom.xml, avant le code source
qui change plus fréquemment.

**Q11.** La couche `dependency:go-offline` est reconstruite
lorsque le fichier pom.xml ou une couche précédente est
modifié, ou lorsque le cache est invalidé.

---

## Partie 3 — ENV, EXPOSE et ARG

**Q12.** ENV définit une valeur par défaut qui peut être
remplacée au lancement avec l'option `-e`.

**Q13.** EXPOSE ne publie pas directement le port.
Avec `-P`, Docker associe automatiquement le port déclaré
à un port disponible sur la machine hôte.
Le port obtenu pendant notre test est 32768.

**Q14.** APP_VERSION n'apparaît pas dans les variables
d'environnement du conteneur, contrairement à GREETING.

| Caractéristique | ARG | ENV |
|---|---|---|
| Disponible pendant le build | Oui | Oui |
| Disponible pendant l'exécution | Non, par défaut | Oui |
| Modifiable avec | --build-arg | -e |

La reconstruction avec `APP_VERSION=1.1` permet de modifier
le label de version de l'image.

### Tests des variables d'environnement

| Conteneur | Port | GREETING | Résultat |
|---|---|---|---|
| fr | 8081 | Bonjour | Bonjour depuis la machine |
| ar | 8082 | Salam | Salam depuis la machine |
| auto | 32768 | Bonjour | Bonjour depuis la machine |

---

## Partie 4 — CMD et ENTRYPOINT

Le Dockerfile utilise les instructions suivantes :

```dockerfile
ENTRYPOINT ["java"]
CMD ["-jar", "app.jar"]
```

### Résultats des tests

| Commande | Commande exécutée | Résultat |
|---|---|---|
| `docker run --rm hello-server:v3` | `java -jar app.jar` | Serveur démarré |
| `docker run --rm hello-server:v3 -version` | `java -version` | Version Java affichée |
| `docker run --rm hello-server:v3 env` | `java env` | Erreur ClassNotFoundException |
| `docker run --rm -it --entrypoint sh hello-server:v3` | `sh` | Ouverture du shell |

**Q15.** ENTRYPOINT impose java comme exécutable.
L'argument env remplace CMD, ce qui produit `java env`
au lieu d'exécuter directement `env`.

**Q16.** ENTRYPOINT est préférable lorsqu'une image doit
toujours lancer un programme précis tout en acceptant
des arguments personnalisés.

### Tests complémentaires de l'image hello-server:v3 — Niama

Image construite avec :

```bash
docker build -t hello-server:v3 .
```

| Test | Résultat observé |
|---|---|
| GREETING=Bonjour sur le port 8083 | La réponse commence par Bonjour |
| GREETING=Salam sur le port 8084 | La réponse commence par Salam |
| Sans fournir GREETING sur le port 8085 | Bonjour depuis la machine 2d4b3f9bb0d3 ! |
| Publication automatique avec -P | docker port indique le port 32768 |
| Vérification avec docker inspect | Les conteneurs possèdent respectivement GREETING=Bonjour et GREETING=Salam |

L'image v3 a été testée avec GREETING=Bonjour,
GREETING=Salam et sans valeur fournie au démarrage,
avec Bonjour comme message par défaut.

---

## Partie 5 — Sécurité et surveillance

Cette partie étant optionnelle, nous avons choisi de ne pas
la réaliser.

Les questions Q17 à Q19 ne sont donc pas traitées.
La version v4 n'a pas été construite.

---

## Partie 6 — Publication sur Docker Hub

L'image v3 a été publiée sur Docker Hub.

Image finale à utiliser :

`niamalaa/hello-server:1.0`

Lien Docker Hub :

https://hub.docker.com/r/niamalaa/hello-server

### Récupération de l'image

```bash
docker pull niamalaa/hello-server:1.0
```

### Test croisé

```bash
docker run -d --name hello-test-croise -p 8090:8080 niamalaa/hello-server:1.0
```

```bash
curl.exe http://localhost:8090
```

**Q20.** Meryam a récupéré l'image
`niamalaa/hello-server:1.0` depuis Docker Hub avec
`docker pull`.

Elle a obtenu la même salutation Bonjour, avec un nom
de machine différent.

- Conteneur de Meryam : `7347958d6689`
- Conteneur de Niama : `2d4b3f9bb0d3`

Le nom de machine correspond à l'identifiant court
du conteneur.

Ce test montre que la même image Docker peut être
exécutée sur plusieurs machines avec le même comportement.

---

## Partie 7 — Bilan des images

### Tableau comparatif des versions

| Version | Description | Taille | Couches | Utilisateur | Healthcheck |
|---|---|---|---|---|---|
| mono | Construction mono-étape | 558 MB | 12 | root | Aucun |
| v1 | Multi-stage et optimisation du cache | 214 MB | 7 | root | Aucun |
| v2 | ARG, ENV et EXPOSE | 214 MB | 7 | root | Aucun |
| v3 | ENTRYPOINT et CMD | 214 MB | 7 | root | Aucun |
| v4 | | | | | |

Les tailles indiquées correspondent aux mesures réalisées
avec docker images sur le PC de Meryam.

Sur le PC de Niama, Docker affiche également une valeur
DISK USAGE de 295 MB pour l'image v3. Cette mesure est
distincte de la taille de 214 MB retenue dans notre
tableau comparatif.

La version v4 reste vide car la partie 5 est optionnelle
et n'a pas été réalisée.

### Bilan des instructions Dockerfile

| Instruction | Rôle |
|---|---|
| FROM ... AS | Définir et nommer une étape de construction |
| COPY --from | Copier un fichier depuis une autre étape |
| ENV | Définir une variable d'environnement |
| ARG | Définir un argument de construction |
| EXPOSE | Déclarer le port utilisé par l'application |
| ENTRYPOINT | Définir l'exécutable principal du conteneur |
| USER | |
| HEALTHCHECK | |

Les lignes USER et HEALTHCHECK restent vides puisque
la partie 5 n'a pas été réalisée.

---

## Partie 8 — Docker Compose et volumes

### 8.1 — Gestion des volumes

**Q21 — Sans volume.**

Après la suppression et la recréation du conteneur,
le deuxième `curl.exe` renvoie `404 Not Found`.

Le fichier `bonjour.txt` avait été copié dans le système
de fichiers du premier conteneur. Il a donc disparu
avec lui.

**Q22 — Avec un volume nommé.**

Après la recréation du conteneur, le deuxième
`curl.exe` renvoie `200 OK` et affiche
`Bonjour depuis Niama`.

Le volume `pages` a conservé le fichier `bonjour.txt`.
Le nouveau conteneur a monté ce même volume et a
retrouvé le fichier sans refaire `docker cp`.

La commande `docker volume ls` affiche le volume `pages`.

**Q23 — Bind mount.**

La modification de bonjour.txt est visible immédiatement,
sans utiliser docker cp.

Le bind mount permet à Nginx de lire directement le
dossier du PC. Un volume nommé est géré par Docker.

Nous utiliserions un volume nommé pour les données
d'une base de données et un bind mount pour modifier
du code source depuis un éditeur.

### Test complémentaire de persistance — Niama

Lors d'un premier test avec Docker Compose, le serveur
répondait Salam sur le port 8087.

Après `docker compose down` puis `docker compose up -d`,
le fichier `/data/preuve.txt` contenait toujours
`test-volume`.

Le volume nommé `hello-data` avait conservé le fichier
entre les deux conteneurs.

### 8.2 — Docker Compose

Le fichier compose.yaml final contient trois services :

- fr : serveur Java avec la salutation Bonjour.
- ar : serveur Java avec la salutation Salam.
- client : service Alpine qui interroge fr toutes les
  cinq secondes et enregistre les réponses dans un journal.

### Démarrage des services

```bash
docker compose up -d
```

### Vérification des services

```bash
docker compose ps
```

### Tests HTTP

```bash
curl.exe http://localhost:8081
curl.exe http://localhost:8082
```

**Q24.** Le service fr correspond à la commande :

```bash
docker run -d -p 8081:8080 niamalaa/hello-server:1.0
```

Le service ar correspond à la commande :

```bash
docker run -d -p 8082:8080 -e GREETING=Salam niamalaa/hello-server:1.0
```

Docker Compose crée automatiquement un réseau permettant
aux services de communiquer entre eux.

- Réseau sur le PC de Niama : `devoir-docker_default`
- Réseau sur le PC de Meryam : `hello-server_default`

**Q25.** La commande suivante permet au service fr
de communiquer avec le service ar :

```bash
docker compose exec fr wget -qO- http://ar:8080
```

Résultat obtenu sur le PC de Niama :

```text
Salam depuis la machine 06d85cc29fad !
```

Résultat obtenu sur le PC de Meryam :

```text
Salam depuis la machine 5ddcf977fa71 !
```

Docker Compose permet à fr de joindre ar par son nom
sur le réseau partagé.

La requête utilise le port interne 8080.
Le port publié 8082 n'est pas utilisé pour cette
communication interne.

### 8.3 — Persistance du journal

Le service client interroge le service fr toutes les
cinq secondes et enregistre les réponses dans le fichier
`/data/log.txt`.

Ce fichier est stocké dans le volume nommé `journal`.

### Consultation du journal

```bash
docker compose exec client cat /data/log.txt
```

### Recréation des conteneurs

```bash
docker compose down
docker compose up -d
```

Après quelques secondes :

```bash
docker compose exec client cat /data/log.txt
```

**Q26.** Après docker compose down puis docker compose up -d,
les anciennes lignes du journal sont toujours présentes.

Sur le PC de Niama :

- Ancien identifiant : `a607d227da84`
- Nouvel identifiant : `2cdf1a5be26f`

Le changement d'identifiant montre que le conteneur fr
a été recréé.

Le volume `devoir-docker_journal` a conservé le fichier
`/data/log.txt`.

Sur le PC de Meryam :

- Ancien identifiant : `99a2015aaa66`
- Nouvel identifiant : `4b6bd0508562`

Résultat observé :

```text
Bonjour depuis la machine 99a2015aaa66 !
Bonjour depuis la machine 99a2015aaa66 !
Bonjour depuis la machine 4b6bd0508562 !
Bonjour depuis la machine 4b6bd0508562 !
```

Le volume `hello-server_journal` a conservé les anciennes
lignes et les nouvelles lignes ont été ajoutées.

Avec la commande :

```bash
docker compose down -v
```

Le volume et son journal seraient supprimés.
Au prochain démarrage, un nouveau journal serait créé.

---

## Validation finale de Docker Compose

| Test | Résultat | État |
|---|---|---|
| Service fr sur le port 8081 | Bonjour | Réussi |
| Service ar sur le port 8082 | Salam | Réussi |
| Communication entre fr et ar | Communication interne fonctionnelle | Réussi |
| Service client | Enregistrement des réponses | Réussi |
| Réseau Docker | Création automatique | Réussi |
| Volume journal | Conservation des données | Réussi |
| Recréation des conteneurs | Anciennes et nouvelles lignes présentes | Réussi |

Les trois services fr, ar et client fonctionnent
correctement.

Les tests réalisés sur les deux ordinateurs confirment
le bon fonctionnement de Docker Compose et la persistance
des données.

---

## Structure du projet

```text
hello-server/
├── src/
│   └── main/
│       └── java/
│           └── HelloServer.java
├── .gitignore
├── Dockerfile
├── compose.yaml
├── pom.xml
└── README.md
```

## Gestion des versions avec Git et GitHub

Le travail a été réparti entre deux branches :

- personne1 : travail de Meryam.
- Niama : travail de Niama.
- main : version finale du projet.

Les contributions des deux membres du binôme ont été
réunies dans la branche main.

La fusion de la branche Niama a été réalisée sans conflit.

Dépôt GitHub :

https://github.com/meryam123-sudo/Devoir-Docker

---

## Conclusion

Ce devoir nous a permis de comprendre les principes
fondamentaux de Docker et leur utilisation dans une
démarche DevOps.

Nous avons appris à conteneuriser une application Java,
à construire et optimiser des images avec Maven,
à exploiter le cache Docker, à configurer les conteneurs
avec ARG et ENV et à distinguer CMD de ENTRYPOINT.

Nous avons également publié une image sur Docker Hub,
effectué un test croisé entre deux machines et utilisé
Docker Compose pour gérer plusieurs services,
les réseaux et les volumes persistants.

Les tests réalisés ont confirmé le bon fonctionnement
de notre application et la conservation des données
après la recréation des conteneurs.
