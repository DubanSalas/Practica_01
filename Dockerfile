# =========================================================
# Stage 1: Build - Compila el proyecto con Maven
# =========================================================
FROM maven:3.9.0-eclipse-temurin-17-alpine AS builder
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -q
COPY src ./src
RUN mvn clean package -DskipTests -q

# =========================================================
# Stage 2: Final - Imagen liviana sin root
# =========================================================
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Crear usuario no-root (no usar root por seguridad)
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# Copiar el jar compilado del stage anterior
COPY --from=builder /app/target/*.jar app.jar

# Usar usuario no-root
USER appuser

# Puerto flexible via variable de entorno
EXPOSE ${PORT:-8090}

ENTRYPOINT ["java", "-jar", "app.jar"]
