# Use OpenJDK 17 as base image
FROM openjdk:21-jdk-slim

# Set working directory
WORKDIR /app

# Copy the JAR file
COPY target/config-server-0.0.1-SNAPSHOT.jar app.jar

# Expose the port
EXPOSE 8888

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]