FROM eclipse-temurin:11-jre-alpine

#
## Copy aplicacao
COPY target/previdenciario-job.jar /opt/prevjud/previdenciario-job.jar

#
## Update repo
RUN apk --update add tzdata \
 && rm -f /etc/localtime \
 && ln -sf /usr/share/zoneinfo/America/Sao_Paulo /etc/localtime

WORKDIR /opt/prevjud

EXPOSE 8080
