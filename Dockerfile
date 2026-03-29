# Image de base : Java 17 (OpenJDK via Eclipse Temurin) version légère Alpine
FROM eclipse-temurin:17-jdk-alpine

# Définition du répertoire de travail dans le conteneur
WORKDIR /app

# Copie du fichier JAR généré (build Maven/Gradle) dans le conteneur
# target/*.jar permet de prendre automatiquement le JAR généré
COPY target/*.jar app.jar

# Expose le port utilisé par l'application Spring Boot
EXPOSE 8081

# Commande exécutée au démarrage du conteneur
# Lance l'application Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]