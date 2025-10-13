# Use OpenJDK 17 as base image
FROM openjdk:21-jdk-slim

# Set working directory
WORKDIR /app

# Copy the JAR file (built by Maven)
COPY target/auth-service-0.0.1-SNAPSHOT.jar app.jar

# Expose the port
EXPOSE 8086

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]