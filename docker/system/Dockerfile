FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /workspace

COPY pom.xml pom.xml
COPY common/pom.xml common/pom.xml
COPY system/pom.xml system/pom.xml

COPY common/src common/src
COPY system/src system/src

RUN mvn -pl system -am package -DskipTests

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /workspace/system/target/system-0.0.1-SNAPSHOT.jar /app/app.jar

EXPOSE 18081

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
