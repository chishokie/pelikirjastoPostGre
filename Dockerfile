# Build vaihe
FROM eclipse-temurin:17-jdk-focal AS builder

WORKDIR /opt/app

# Kopioi Mavenin asetukset ja projektin metadata
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN chmod +x ./mvnw

# Lataa riippuvuudet
RUN ./mvnw dependency:go-offline

# Kopioi lähdekoodin
COPY ./src ./src

# Buildaa projektin
RUN ./mvnw clean install -DskipTests

# Kopioi JAR tiedoston suoraan (ei käytetä find-kometoa)
RUN cp target/*.jar /opt/app/app.jar

# Runtime virhe
FROM eclipse-temurin:17-jdk-focal

WORKDIR /opt/app

# Kopio buildattu JAR-tiedosto
COPY --from=builder /opt/app/app.jar /opt/app/app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/opt/app/app.jar"]

