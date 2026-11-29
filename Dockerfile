
# Stage 1: Build
FROM eclipse-temurin:17-jdk AS build

WORKDIR /app

COPY . .

RUN chmod +x gradlew
RUN ./gradlew :backend:installDist --no-daemon

# Stage 2: Runtime
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/backend/build/install/backend/ ./

EXPOSE 10000

CMD ["sh", "-c", "exec ./bin/backend"]
