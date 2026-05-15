FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /workspace

COPY pom.xml pom.xml
COPY common/pom.xml common/pom.xml
COPY gateway/pom.xml gateway/pom.xml

COPY common/src common/src
COPY gateway/src gateway/src

RUN mvn -pl gateway -am package -DskipTests

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /workspace/gateway/target/gateway-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 18080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
