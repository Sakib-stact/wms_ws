FROM eclipse-temurin:21-jdk-alpine
LABEL maintainer="atilimited.net"
EXPOSE 8882
VOLUME /tmp
COPY build/libs/*.jar wms_user.jar
ENTRYPOINT ["java","-jar","/wms_user.jar"]
