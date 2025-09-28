FROM openjdk:21
COPY target/*.jar app-1.jar
EXPOSE 8081
VOLUME /tmp
ENTRYPOINT ["java","-jar","app-1.jar"]

