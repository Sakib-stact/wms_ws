FROM eclipse-temurin:21-jdk-alpine
LABEL maintainer="atilimited.net"
EXPOSE 8880
VOLUME /tmp
COPY build/libs/*.jar wms_gateway.jar
ENTRYPOINT ["java","-jar","/wms_gateway.jar"]
