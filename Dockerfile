# Multi-stage build for TN Government Exam Eligibility Checker (Spring Boot 3 + Undertow)
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# Cache dependencies first
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# Copy source and database seed script, then package executable JAR
COPY src ./src
COPY database.sql ./database.sql
RUN mvn -B -DskipTests package

FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

COPY --from=build /app/target/tn-exam-checker.jar /app/app.jar

EXPOSE 8080

# -Xmx384m fits comfortably inside 512 MB free-tier cloud containers
ENTRYPOINT ["java", "-Xmx384m", "-jar", "/app/app.jar"]
