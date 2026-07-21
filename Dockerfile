FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests


FROM eclipse-temurin:21-jre

WORKDIR /app

RUN mkdir -p /app/data

COPY --from=build /app/target/sistema-usuarios-1.0.0.jar app.jar

ENV DATABASE_URL=jdbc:sqlite:/app/data/banco.db

VOLUME ["/app/data"]

ENTRYPOINT ["java", "-jar", "app.jar"]