# ---------- Build stage ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /workspace

# Copy the entire multi-module project
COPY . .

# Build only (no tests by default). Adjust as needed.
RUN mvn -q -DskipTests package

# ---------- Run stage ----------
FROM eclipse-temurin:17-jre
WORKDIR /app

# Copy bootable jar from delivery module
COPY delivery/target/delivery-*.jar app.jar

# Default JVM options (tweak memory if needed)
ENV JAVA_OPTS=""
# Spring Datasource defaults (override via env or compose)
ENV SPRING_DATASOURCE_URL="jdbc:postgresql://postgres:5432/merchantdb"
ENV SPRING_DATASOURCE_USERNAME="merchant"
ENV SPRING_DATASOURCE_PASSWORD="merchant"

EXPOSE 8080
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]
