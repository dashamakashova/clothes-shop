FROM gradle:8.10-jdk17 AS builder
WORKDIR /app

USER root
RUN apt-get update && apt-get install -y --no-install-recommends ca-certificates && update-ca-certificates

COPY build.gradle.kts settings.gradle.kts ./
COPY src ./src

RUN gradle installDist --no-daemon --stacktrace

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/build/install/clothes-shop ./
ENTRYPOINT ["/app/bin/clothes-shop"]