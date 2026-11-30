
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

### Personne 2

- Partie 5 : Securite et surveillance
- Partie 6 : Publication sur Docker Hub
- Partie 7 : Finalisation du bilan
- Partie 8 : Volumes et Docker Compose
- Questions Q17 a Q26
