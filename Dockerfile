FROM maven:3-jdk-11 as build
ARG NEXUS_USERNAME
ARG NEXUS_PASSWORD
WORKDIR /app
COPY . .

RUN mvn --settings .m2/settings.xml clean package spring-boot:repackage -DskipTests

# Segunda fase: criação da imagem final
FROM eclipse-temurin:11-jre-alpine
COPY --from=build /app/target/previdenciario-job.jar /opt/previdenciario/previdenciario-job.jar

# Configuração do fuso horário
ENV TZ="America/Sao_Paulo"

WORKDIR /opt/previdenciario
EXPOSE 8080
ENTRYPOINT [ "java", "-jar", "/opt/previdenciario/previdenciario-job.jar" ]