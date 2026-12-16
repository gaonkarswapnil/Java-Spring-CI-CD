# Use Java 17 JDK image
FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Copy Maven wrapper and project files
COPY . .

# Build Spring Boot application
RUN chmod +x mvnw && ./mvnw clean package -DskipTests

# Expose Spring Boot port
EXPOSE 8080

# Run Spring Boot JAR
ENTRYPOINT ["sh", "-c", "java -jar target/*.jar"]
