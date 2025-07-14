FROM openjdk:21-jdk-slim AS build
WORKDIR /workspace/app
COPY . .
RUN ./gradlew build -x test  # Gradle
FROM openjdk:21-jdk-slim
WORKDIR /app
COPY --from=build /workspace/app/build/libs/*.jar app.jar
CMD ["java", "-jar", "app.jar"]