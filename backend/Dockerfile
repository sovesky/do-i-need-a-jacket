# Build stage
FROM alpine/java:21-jdk as build
WORKDIR /
COPY . .
RUN ./gradlew clean build -x test

# Run stage
FROM alpine/java:21-jdk as run
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring
WORKDIR /home/spring/
COPY --from=build /build/libs/doineedajacket-0.0.1-SNAPSHOT.jar ./
RUN mv ./doineedajacket-0.0.1-SNAPSHOT.jar ./app.jar
ENTRYPOINT ["java","-jar","app.jar"]
EXPOSE 8081