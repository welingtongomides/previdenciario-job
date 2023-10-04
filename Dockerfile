FROM eclipse-temurin:11-jre-alpine

#
## Copy aplicacao
COPY target/previdenciario-job.jar /opt/previdenciario/previdenciario-job.jar

#
## Update repo
RUN rm -f /etc/localtime \
 && ln -sf /usr/share/zoneinfo/America/Sao_Paulo /etc/localtime

#
## Workdir
WORKDIR /opt/previdenciario

#
## Expose
EXPOSE 8080

#
## Command
CMD echo "JAVA_OPTS=$JAVA_OPTS"; \
 echo ""; \
 java $JAVA_OPTS -jar /opt/previdenciario/previdenciario-job.jar;

