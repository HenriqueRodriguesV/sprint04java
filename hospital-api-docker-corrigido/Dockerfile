# --- STAGE 1: Build the application ---
FROM maven:3.8.6-openjdk-17 AS build

# Define o diretório de trabalho
WORKDIR /app

# Copia o pom.xml e baixa as dependências (para aproveitar o cache do Docker)
COPY pom.xml .
RUN mvn dependency:go-offline

# Copia o código-fonte
COPY src ./src

# Compila e empacota a aplicação, criando o JAR final com dependências
# O driver Oracle (ojdbc8.jar) deve ser instalado no repositório Maven local ANTES de rodar o build
RUN mvn clean package -DskipTests

# --- STAGE 2: Create the final image ---
FROM openjdk:17-jdk-slim

# Define o diretório de trabalho
WORKDIR /app

# Expõe a porta que o Spark Java usa
EXPOSE 4567

# Copia o JAR final da fase de build
COPY --from=build /app/target/hospital-api-1.0.0-jar-with-dependencies.jar hospital-api.jar

# Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "hospital-api.jar"]
