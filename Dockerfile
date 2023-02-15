FROM adoptopenjdk:11-jre-hotspot

#
## Copy aplicacao
COPY target/previdenciario.jar /opt/previdenciario/previdenciario.jar

#
## Fontes TTF MSCore
COPY ttf-mscorefonts.tar.gz /opt/

#
## Update repo
RUN apt-get update \
 && apt-get install -y apt-transport-https apt-utils libfreetype6 wget tzdata \
 && rm -f /etc/localtime \
 && ln -sf /usr/share/zoneinfo/America/Sao_Paulo /etc/localtime

#
## Install true type fonts MSCore and Roboto
RUN apt-get install -y fonts-roboto \
 && tar -vxzf /opt/ttf-mscorefonts.tar.gz -C / \
 && rm -f /opt/ttf-mscorefonts.tar.gz \
 && fc-cache -v -f

WORKDIR /opt/previdenciario

EXPOSE 8080

ENTRYPOINT [ "java", "-Djava.security.egd=file:/dev/./urandom", "-Duser.timezone=America/Sao_Paulo", "-Xms256m", "-Xmx4g", "-jar", "/opt/previdenciario/previdenciario.jar", "--spring.config.location=file:/opt/previdenciario/config/" ]
