FROM openjdk:8-jdk-alpine
MAINTAINER enarvaezo@hotmail.com
COPY build/libs/datacom-0.0.1-SNAPSHOT.jar datacom-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","/datacom-0.0.1-SNAPSHOT.jar"]
