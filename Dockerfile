FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

COPY . .

# Give execution permission to mvnw
RUN chmod +x mvnw

# Build application
RUN ./mvnw clean package -DskipTests

EXPOSE 8080

CMD ["java", "-jar", "target/monitoring-0.0.1-SNAPSHOT.jar"]