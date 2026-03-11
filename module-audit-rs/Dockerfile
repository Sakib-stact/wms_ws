FROM eclipse-temurin:21-jre-alpine
LABEL maintainer="atilimited.net"
EXPOSE 8883
VOLUME /tmp
COPY build/libs/*.jar wms_audit.jar
ENTRYPOINT ["java", "-jar", "/wms_audit.jar"]
#ENTRYPOINT ["java", "-Dspring.profiles.active=docker", "-jar", "/wms_audit.jar"]