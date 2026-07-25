# Stage 1: Build the Java Application
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app
# Note: In a real project, we would copy the pom.xml and src/ from Week_4
COPY pom.xml .
COPY src ./src
# RUN mvn clean package -DskipTests

# Stage 2: Run the Application
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /app/target/SpringREST_JWT_App-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
