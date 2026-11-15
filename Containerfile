FROM eclipse-temurin:21-jre

WORKDIR /app

COPY target/*.jar actus-1.0.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "actus-1.0.jar"]