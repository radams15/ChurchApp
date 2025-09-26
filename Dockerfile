FROM docker.io/maven:3.9.4-eclipse-temurin-21-alpine as builder

ENV MAVEN_OPTS="-XX:+TieredCompilation -XX:TieredStopAtLevel=1"
WORKDIR /opt/app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY ./src ./src
RUN mvn clean install -Dmaven.test.skip=true



FROM docker.io/openjdk:21-jdk-slim

WORKDIR /opt/app
COPY --from=builder /opt/app/target/church-app-*.jar /opt/app/app.jar

CMD ["java", "-jar", "/opt/app/app.jar"]