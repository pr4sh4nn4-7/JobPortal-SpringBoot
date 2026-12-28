
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /workspace

COPY pom.xml ./
COPY common-libraries/pom.xml common-libraries/
COPY cloud/pom.xml cloud/
COPY services/pom.xml services/
COPY services/user/pom.xml services/user/
COPY services/job/pom.xml services/job/
COPY services/company/pom.xml services/company/


COPY common-libraries/src common-libraries/src
COPY services/user/src services/user/src




RUN --mount=type=cache,target=/root/.m2 \
  mvn -B -ntp -pl services/user -am clean package -Dmaven.test.skip=true


FROM eclipse-temurin:21-jre-alpine AS extract
WORKDIR /workspace
COPY --from=build /workspace/services/user/target/user-*.jar app.jar
RUN java -Djarmode=tools -jar app.jar extract --layers --destination extracted


FROM eclipse-temurin:21-jre-alpine


RUN addgroup -S -g 10001 app && adduser -S -D -H -u 10001 -G app app
WORKDIR /app



COPY --from=extract /workspace/extracted/dependencies/ ./
COPY --from=extract /workspace/extracted/spring-boot-loader/ ./
COPY --from=extract /workspace/extracted/snapshot-dependencies/ ./
COPY --from=extract /workspace/extracted/application/ ./

USER 10001:10001
EXPOSE 8081



ENV JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75 -XX:+ExitOnOutOfMemoryError"


HEALTHCHECK --interval=30s --timeout=5s --start-period=60s --retries=3 \
  CMD wget -q -O /dev/null http://127.0.0.1:8081/.well-known/jwks.json || exit 1


ENTRYPOINT ["java", "-jar", "app.jar"]
