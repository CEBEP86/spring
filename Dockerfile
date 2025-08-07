FROM openjdk:alpine
LABEL maintainer="Samsonov <k.samsonov@org.ru>"

COPY ./target/backend-1.0.0.jar /app/

CMD ["java", "-agentlib:jdwp=transport=dt_socket,address=8015,server=y,suspend=n", "-Xmx512m", "-jar", "/app/backend-1.0.0.jar"]