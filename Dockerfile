# Stage 1: Build (Using Maven to compile)
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Run (Using lightweight JRE)
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app
# Copy the jar from the build stage
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
# The profile is passed as an environment variable in docker-compose
ENTRYPOINT ["java", "-jar", "app.jar"]
