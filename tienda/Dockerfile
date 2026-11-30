FROM eclipse-temurin:25-jdk-noble AS build
WORKDIR /app

COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw -B -q dependency:go-offline

COPY src ./src
RUN ./mvnw -B -DskipTests clean package

FROM eclipse-temurin:25-jre-noble
WORKDIR /app

RUN useradd -r -u 1001 appuser
COPY --from=build /app/target/tienda.war /app/tienda.war
RUN chown appuser:appuser /app/tienda.war
USER appuser

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/tienda.war"]
