# ---------- Stage 1: build the Spring Boot jar ----------
FROM docker.io/library/maven:3.9-eclipse-temurin-17 AS build

WORKDIR /workspace

COPY pom.xml ./
RUN mvn -B -ntp dependency:go-offline

COPY src ./src

RUN mvn -B -ntp clean package

# ---------- Stage 2: runtime ----------
FROM docker.io/library/eclipse-temurin:17-jre


RUN groupadd --system spring && useradd --system --gid spring spring


WORKDIR /app

COPY --from=build /workspace/target/*.jar /app/actus.jar

USER spring:spring

ENV SPRING_PROFILES_ACTIVE=prod

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/actus.jar"]