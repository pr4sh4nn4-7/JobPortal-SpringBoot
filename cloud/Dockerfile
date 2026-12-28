# syntax=docker/dockerfile:1
#
# cloud service
# Build from the PROJECT ROOT (the folder with the top pom.xml), not from this folder:
#   docker build -f cloud/Dockerfile -t jobportal/cloud:local .
# The dot at the end is the "build context": the files Docker is allowed to COPY.

# ---------- Stage 1: build (has Maven + JDK, is thrown away afterwards) ----------
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /workspace

# 1) Copy every pom.xml first. Maven reads the parent and ALL listed modules,
#    even the ones we do not build, so none of these can be left out.
COPY pom.xml ./
COPY common-libraries/pom.xml common-libraries/
COPY cloud/pom.xml cloud/
COPY services/pom.xml services/
COPY services/user/pom.xml services/user/
COPY services/job/pom.xml services/job/
COPY services/company/pom.xml services/company/

# 2) Copy source code only for what this service needs.
COPY cloud/src cloud/src

# 3) -pl = build this module, -am = "also make" the local modules it depends on.
#    The cache mount keeps downloaded libraries between builds (never in the image).
#    Tests are skipped here: run them in CI before building the image.
RUN --mount=type=cache,target=/root/.m2 \
  mvn -B -ntp -pl cloud -am clean package -Dmaven.test.skip=true

# ---------- Stage 2: split the jar into layers for faster rebuilds and pushes ----------
FROM eclipse-temurin:21-jre-alpine AS extract
WORKDIR /workspace
COPY --from=build /workspace/cloud/target/cloud-*.jar app.jar
RUN java -Djarmode=tools -jar app.jar extract --layers --destination extracted

# ---------- Stage 3: runtime (only a Java runtime and our app) ----------
FROM eclipse-temurin:21-jre-alpine

# A normal user with no password and no home: a hacked app does not get root.
RUN addgroup -S -g 10001 app && adduser -S -D -H -u 10001 -G app app
WORKDIR /app

# Files stay owned by root, so the app can read them but cannot change them.
# Order matters: things that change rarely come first.
COPY --from=extract /workspace/extracted/dependencies/ ./
COPY --from=extract /workspace/extracted/spring-boot-loader/ ./
COPY --from=extract /workspace/extracted/snapshot-dependencies/ ./
COPY --from=extract /workspace/extracted/application/ ./

USER 10001:10001
EXPOSE 8080

# Use at most 75% of the container memory for the Java heap, and exit on
# out-of-memory so Docker can restart a clean process.
ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75 -XX:+ExitOnOutOfMemoryError"

# No HEALTHCHECK yet: add Spring Boot Actuator and check /actuator/health.

# "exec form": Java is process 1 and receives the stop signal, so it shuts down cleanly.
ENTRYPOINT ["java", "-jar", "app.jar"]
