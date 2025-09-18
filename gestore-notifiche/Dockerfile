FROM openjdk:21-jdk-slim

WORKDIR /app

COPY target/gestore-notifiche-0.0.1.jar /gestore-notifiche.jar

ENTRYPOINT ["java","-jar","/gestore-notifiche.jar"]
