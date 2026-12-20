FROM gradle:8.10-jdk17 AS builder
WORKDIR /app

USER root
RUN apt-get update && apt-get install -y --no-install-recommends ca-certificates && update-ca-certificates

COPY build.gradle.kts settings.gradle.kts ./
COPY src ./src
RUN gradle war --no-daemon --stacktrace

FROM tomcat:10.1-jre17-temurin
COPY --from=builder /app/build/libs/clothes-shop.war /usr/local/tomcat/webapps/clothes-shop.war
EXPOSE 8080
