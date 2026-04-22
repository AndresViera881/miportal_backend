FROM eclipse-temurin:25-jdk

WORKDIR /app

ARG JAR_FILE=target/miportal_backend*.jar

COPY ${JAR_FILE} app.jar

ENTRYPOINT ["java","-jar","app.jar"]