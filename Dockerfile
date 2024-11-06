FROM eclipse-temurin:11-jre-alpine

#
## Copy aplicacao
COPY target/previdenciario-job.jar /opt/previdenciario/previdenciario-job.jar
COPY fonts/font-extensions.tar.gz /opt/fonts/

#
## Update repo
RUN echo https://alpinelinux.c3sl.ufpr.br/v3.18/main > /etc/apk/repositories \
  && echo https://alpinelinux.c3sl.ufpr.br/v3.18/community >> /etc/apk/repositories \
  && apk add fontconfig tzdata \
  && cp -f /usr/share/zoneinfo/America/Sao_Paulo /etc/localtime \
  && tar -vxzf /opt/fonts/font-extensions.tar.gz -C / \
  && fc-cache -v -r

#
## Workdir
WORKDIR /opt/previdenciario

#
## Expose
EXPOSE 8080

#
## ENTRYPOINT / Command
ENTRYPOINT [ "sh", "-c", "java $JAVA_OPTS -jar /opt/previdenciario/previdenciario-job.jar" ]

