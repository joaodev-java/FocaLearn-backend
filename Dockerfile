# utilizando imagem oficial do maven com java 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copia os arquivos de configuração e código fonte
COPY . .

# ignora os testes na compilação
RUN mvn clean package -DskipTests

# Execução (Apenas o Java Runtime para rodar a aplicação)
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copia o arquivo .jar gerado no estágio anterior para /app/app.jar
COPY --from=build /app/target/sensores-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]