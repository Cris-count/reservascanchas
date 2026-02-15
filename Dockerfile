#
# Build stage (Maven + JDK 17)
#
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests clean package

#
# Package stage (JRE 17)
#
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copia el JAR ejecutable de Spring Boot (nombre exacto para evitar ambigüedad)
COPY --from=build /app/target/reservacanchas-0.0.1-SNAPSHOT.jar app.jar

# Puerto por defecto (ajústalo si usas otro)
EXPOSE 8080

ENTRYPOINT ["java","-jar","/app/app.jar"]