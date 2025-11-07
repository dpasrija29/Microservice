FROM openjdk:17

ARG JAR_FILE=target/*jar

COPY ${JAR_FILE} sampleapp.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/sampleapp.jar"]