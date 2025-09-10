# syntax=docker/dockerfile:1

# -------- Build stage --------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom and resolve deps first for better caching
COPY pom.xml .
RUN mvn -q -B -e -DskipTests dependency:go-offline

# Copy source and build
COPY src ./src
RUN mvn -q -B -DskipTests package

# -------- Runtime stage --------
FROM eclipse-temurin:17-jre
WORKDIR /app

# Non-root user
RUN useradd -ms /bin/bash appuser
USER appuser

# Copy the fat jar
COPY --from=build /app/target/*.jar app.jar

# Expose the application port (matches server.port default)
EXPOSE 5455

# JVM tuning for containers
ENV JAVA_OPTS="-XX:+UseContainerSupport -XX:MaxRAMPercentage=75 -XX:MinRAMPercentage=50"

# Spring active profile can be overridden at runtime
ENV SPRING_PROFILES_ACTIVE=default

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]


