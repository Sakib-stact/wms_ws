FROM eclipse-temurin:21-jdk-alpine
LABEL maintainer="atilimited.net"
EXPOSE 8881
VOLUME /tmp
COPY build/libs/*.jar wms_auth.jar
ENTRYPOINT ["java","-jar","/wms_auth.jar"]
