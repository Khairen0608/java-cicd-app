FROM openjdk:17-jdk-slim
WORKDIR /app
COPY build/libs/java-cicd-app.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
