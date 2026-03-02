FROM eclipse-temurin:21-jdk-alpine
LABEL maintainer="atilimited.net"
EXPOSE 8887
VOLUME /tmp
COPY build/libs/*.jar wms_report.jar
ENTRYPOINT ["java","-jar","/wms_report.jar"]
