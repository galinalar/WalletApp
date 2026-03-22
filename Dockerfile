FROM maven:3.9.9 AS builder

WORKDIR /WalletApp
COPY pom.xml .
COPY src ./src
RUN mvn package -DskipTests

FROM eclipse-temurin:17-jdk-jammy
WORKDIR /WalletApp
COPY --from=builder /WalletApp/target/WalletApp-0.0.1-SNAPSHOT.jar /wallet-app.jar

ENTRYPOINT ["java", "-jar", "/wallet-app.jar"]
EXPOSE 8080