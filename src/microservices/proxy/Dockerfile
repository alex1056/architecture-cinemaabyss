FROM gradle:9.9.1-jdk25-alpine AS build

WORKDIR /build
COPY . /build

RUN gradle build --no-daemon
FROM amazoncorretto:25-alpine-jdk

COPY --from=build /build/build/libs/*.jar ./application.jar

EXPOSE 8000
CMD java -jar ./application.jar