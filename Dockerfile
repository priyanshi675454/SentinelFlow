# Multi-stage build for SentinelFlow API
FROM openjdk:21-jdk-slim as builder

WORKDIR /app
COPY pom.xml .
COPY core/pom.xml core/
COPY api/pom.xml api/
COPY dashboard/pom.xml dashboard/
COPY agent/pom.xml agent/

# Download dependencies
RUN apt-get update && apt-get install -y maven && mvn dependency:go-offline -B

COPY . .
RUN mvn clean package -DskipTests

# Runtime stage
FROM openjdk:21-jre-slim

WORKDIR /app
COPY --from=builder /app/api/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]