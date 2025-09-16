FROM maven:3.9.11-eclipse-temurin-21-noble AS build
WORKDIR /app

COPY pom.xml .

RUN mvn dependency:go-offline

COPY src ./src

RUN mvn clean package -DskipTests


FROM openjdk:21-jdk-slim
VOLUME /tmp
COPY --from=build /app/target/gestore-destinatari-0.0.1.jar /app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
