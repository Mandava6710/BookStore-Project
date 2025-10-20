FROM bellsoft/liberica-openjdk-alpine:21
WORKDIR /app
COPY target/catalog-service-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
