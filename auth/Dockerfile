# Stage 1: Compile kiểm tra code
FROM maven:3.9.9-eclipse-temurin-21 AS compile
WORKDIR /app

# Copy pom.xml và tải dependencies trước để cache
COPY pom.xml .
RUN mvn dependency:go-offline

# Copy source code
COPY src ./src

# Compile để kiểm tra code
RUN mvn clean compile

# Stage 2: Build jar
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src

RUN mvn clean package -DskipTests

# Stage 3: Chạy ứng dụng
FROM eclipse-temurin:21-jdk-jammy AS run
WORKDIR /app

COPY --from=build /app/target/auth-service.jar auth-service.jar

ENTRYPOINT ["java", "-jar", "auth-service.jar"]
