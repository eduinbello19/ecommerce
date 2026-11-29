FROM eclipse-temurin:25-jdk-noble AS build
WORKDIR /app
COPY . .
RUN sh mvnw -B -DskipTests package

FROM eclipse-temurin:25-jre-noble
WORKDIR /app
COPY --from=build /app/target/tienda.war /app/tienda.war
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/tienda.war"]
