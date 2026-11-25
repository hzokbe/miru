FROM gradle:jdk25-alpine AS build

WORKDIR /app

COPY settings.gradle* build.gradle* gradle.properties* ./

RUN --mount=type=cache,target=/home/gradle/.gradle gradle dependencies --no-daemon -q || true

COPY src src

RUN --mount=type=cache,target=/home/gradle/.gradle gradle bootJar -x test --no-daemon

FROM eclipse-temurin:25-jre-alpine

WORKDIR /app

RUN addgroup -S app && adduser -S app -G app

COPY --from=build /app/build/libs/*.jar miru.jar

USER app

EXPOSE 8080

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "miru.jar"]
