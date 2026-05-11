# Stage 1: Build
FROM gradle:8-jdk21 AS build
WORKDIR /home/gradle/src
COPY --chown=gradle:gradle . .
RUN gradle buildFatJar --no-daemon

# Stage 2: Runtime
FROM openjdk:21-slim
WORKDIR /app
EXPOSE 8080
COPY --from=build /home/gradle/src/build/libs/*-all.jar /app/city-flocks.jar

# Environment variable for Firestore Emulator
# In development, this should point to the emulator host
# ENV FIRESTORE_EMULATOR_HOST=localhost:8080

ENTRYPOINT ["java", "-jar", "/app/city-flocks.jar"]
