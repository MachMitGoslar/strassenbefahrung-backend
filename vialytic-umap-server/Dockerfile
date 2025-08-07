# Build Stage
FROM maven:3.9.6-eclipse-temurin-21 AS build

# Arbeitsverzeichnis erstellen
WORKDIR /app

# Projektdateien kopieren
COPY pom.xml .
COPY src ./src

# Projekt bauen (Fat JAR)
RUN mvn clean package -DskipTests

# ----------------------------------------

# Run Stage
FROM eclipse-temurin:21-jre

# Arbeitsverzeichnis im Container
WORKDIR /app

# Die gebaute JAR-Datei aus dem Build-Container kopieren
COPY --from=build /app/target/*.jar app.jar

# Port freigeben (anpassen falls nötig)
EXPOSE 8080

# Startbefehl
ENTRYPOINT ["java", "-jar", "app.jar"]
