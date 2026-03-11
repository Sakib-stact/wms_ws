FROM eclipse-temurin:21-jre-alpine
LABEL maintainer="atilimited.net"
EXPOSE 8885
VOLUME /tmp
COPY build/libs/*.jar wms_setup.jar
ENTRYPOINT ["java", "-jar", "/wms_setup.jar"]