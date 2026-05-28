# Generar antes: ./prepare-docker.sh
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY docker/app.jar app.jar

RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

EXPOSE 3310

ENV JAVA_OPTS=""
ENV SPRING_PROFILES_ACTIVE=docker
ENV DATACOM_MULTITENANT_ENABLED=false
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
