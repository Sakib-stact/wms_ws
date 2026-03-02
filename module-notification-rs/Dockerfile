FROM eclipse-temurin:21-jdk-alpine
LABEL maintainer="atilimited.net"
EXPOSE 8884
VOLUME /tmp
COPY build/libs/*.jar wms_notification.jar
ENTRYPOINT ["java","-jar","/wms_notification.jar"]
