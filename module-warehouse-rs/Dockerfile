FROM eclipse-temurin:21-jre-alpine
LABEL maintainer="atilimited.net"
EXPOSE 8886
VOLUME /tmp
COPY build/libs/*.jar wms_warehouse.jar
ENTRYPOINT ["java", "-jar", "/wms_warehouse.jar"]