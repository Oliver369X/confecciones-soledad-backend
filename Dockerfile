# syntax=docker/dockerfile:1

# ===== Stage 1: Build =====
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /app

# Copy pom and resolve deps first (better layer caching)
COPY pom.xml ./
RUN mvn -B -q -e -DskipTests dependency:go-offline

# Copy sources and build
COPY src ./src
RUN mvn -B -q -DskipTests package

# ===== Stage 2: Run =====
FROM eclipse-temurin:17-jre
WORKDIR /app

# App runtime configuration (can be overridden at runtime)
ENV SERVER_PORT=8081 \
    EMAIL_MONITORING_INTERVAL=30000 \
    SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/db_grupo07sa \
    SPRING_DATASOURCE_USERNAME=grupo07sa \
    SPRING_DATASOURCE_PASSWORD=grup007grup007* \
    SPRING_MAIL_HOST=mail.tecnoweb.org.bo \
    SPRING_MAIL_PORT=25 \
    SPRING_MAIL_USERNAME=grupo07sa@tecnoweb.org.bo \
    SPRING_MAIL_PASSWORD=grup007grup007*

# Copy fat jar from builder
COPY --from=build /app/target/confecciones-soledad-backend-1.0.0.jar /app/app.jar

EXPOSE 8081

# Health-friendly default options
ENTRYPOINT ["java","-jar","/app/app.jar","--server.port=${SERVER_PORT}","--email.monitoring.interval=${EMAIL_MONITORING_INTERVAL}","--spring.datasource.url=${SPRING_DATASOURCE_URL}","--spring.datasource.username=${SPRING_DATASOURCE_USERNAME}","--spring.datasource.password=${SPRING_DATASOURCE_PASSWORD}","--spring.mail.host=${SPRING_MAIL_HOST}","--spring.mail.port=${SPRING_MAIL_PORT}","--spring.mail.username=${SPRING_MAIL_USERNAME}","--spring.mail.password=${SPRING_MAIL_PASSWORD}"]
