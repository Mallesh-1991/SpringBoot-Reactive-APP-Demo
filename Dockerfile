# --- Stage 1: Build the application ---
#FROM maven:3.9.4-eclipse-temurin-17 as builder

#WORKDIR /build

# Copy source code and build
#COPY . .
#RUN mvn clean package -DskipTests


# --- Stage 2: Run the application ---
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copy only the built jar from stage 1
COPY target/SpringBoot.reactiveApp-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 9090

ENTRYPOINT ["java", "-jar", "app.jar"]
