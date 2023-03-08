FROM adoptopenjdk:11-jre-hotspot

#
## Copy aplicacao
COPY target/previdenciario-batch.jar /opt/previdenciario-batch/previdenciario-batch.jar

#
## Update repo
RUN apt-get update \
 && apt-get install -y tzdata \
 && rm -f /etc/localtime \
 && ln -sf /usr/share/zoneinfo/America/Sao_Paulo /etc/localtime

WORKDIR /opt/previdenciario-batch

###ENTRYPOINT [ "java", "-Djava.security.egd=file:/dev/./urandom", "-Duser.timezone=America/Sao_Paulo", "-jar", "/opt/previdenciario-batch/previdenciario-batch.jar" ]
### CMD [ "sh", "-c", "java -Djava.security.egd=file:/dev/./urandom -Duser.timezone=America/Sao_Paulo -jar /opt/previdenciario-batch/previdenciario-batch.jar" ]
