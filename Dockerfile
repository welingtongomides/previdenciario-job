FROM eclipse-temurin:11-jre-alpine

#
## Copy aplicacao
COPY target/previdenciario-batch.jar /opt/previdenciario-batch/previdenciario-batch.jar

#
## Update repo
RUN apk --update add tzdata \
 && rm -f /etc/localtime \
 && ln -sf /usr/share/zoneinfo/America/Sao_Paulo /etc/localtime

WORKDIR /opt/previdenciario-batch

###ENTRYPOINT [ "java", "-Djava.security.egd=file:/dev/./urandom", "-Duser.timezone=America/Sao_Paulo", "-jar", "/opt/previdenciario-batch/previdenciario-batch.jar" ]
### CMD [ "sh", "-c", "java -Djava.security.egd=file:/dev/./urandom -Duser.timezone=America/Sao_Paulo -jar /opt/previdenciario-batch/previdenciario-batch.jar" ]
