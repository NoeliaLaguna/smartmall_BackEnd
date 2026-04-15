# Imagen base con Maven y Java 17
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copiamos pom primero (mejor para cache)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copiamos el resto del código
COPY src ./src

# Compilamos
RUN mvn clean package -DskipTests

# Imagen ligera para ejecutar
FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

# Copiamos el jar generado
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-jar","app.jar"]