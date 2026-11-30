
# Etape 1 : construction
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /src

COPY pom.xml .

RUN mvn -q -B dependency:go-offline

COPY src ./src

RUN mvn -q -B package -DskipTests

# Etape 2 : execution
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /src/target/hello-server.jar app.jar

ARG APP_VERSION=1.0

LABEL org.opencontainers.image.version=$APP_VERSION

ENV GREETING="Bonjour"

EXPOSE 8080

ENTRYPOINT ["java"]

CMD ["-jar", "app.jar"]
