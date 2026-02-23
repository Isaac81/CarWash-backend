FROM eclipse-temurin:25-jdk AS builder
WORKDIR /app
COPY . .
#Build the application
RUN cd backend && ./mvnw clean package -DskipTests
#Run the application
FROM eclipse-temurin:25-jre
WORKDIR /app/backend
COPY --from=builder /app/backend/target/*.jar app.jar
EXPOSE 4100
ENTRYPOINT ["java", "-jar", "app.jar"]