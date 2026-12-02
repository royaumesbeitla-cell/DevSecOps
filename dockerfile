# ---------- Stage 1: build the jar with Maven ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
# Download the dependencies first (this layer is reused if pom.xml did not change)
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src ./src
RUN mvn -B package

# ---------- Stage 2: small image that only runs the jar ----------
# JRE only (no Maven, no compiler) on Alpine Linux = smaller image, fewer CVEs for Trivy
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Install the latest security fixes of the Alpine packages
RUN apk upgrade --no-cache

# Create a normal user: the app must not run as root
RUN addgroup -S -g 10001 app && adduser -S -u 10001 -G app app
COPY --from=build --chown=10001:10001 /app/target/inventory.jar app.jar
USER 10001

EXPOSE 8080
# Docker checks every 30s that the app still answers
HEALTHCHECK --interval=30s --timeout=3s --start-period=30s \
  CMD ["wget", "-q", "--spider", "http://localhost:8080/actuator/health"]

ENTRYPOINT ["java", "-jar", "app.jar"]
