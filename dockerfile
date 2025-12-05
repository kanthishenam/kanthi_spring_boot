# Use Java 17 runtime
FROM eclipse-temurin:17-jre-alpine

# Set working directory
WORKDIR /opt/app

# Copy built jar from target
ARG JAR_FILE=target/kanthi-spring-web.jar
COPY ${JAR_FILE} app.jar

# Expose port
EXPOSE 8080

# Run the app
ENTRYPOINT ["java","-jar","app.jar"]