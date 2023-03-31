FROM eclipse-temurin:11-jre-alpine

#
## Copy aplicacao
COPY target/prevjud-batch-processdossie.jar /opt/prevjud/prevjud-batch-processdossie.jar

#
## Update repo
RUN apk --update add tzdata \
 && rm -f /etc/localtime \
 && ln -sf /usr/share/zoneinfo/America/Sao_Paulo /etc/localtime

WORKDIR /opt/prevjud

EXPOSE 8080

###ENTRYPOINT [ "java", "-Djava.security.egd=file:/dev/./urandom", "-jar", "/opt/prevjud/prevjud-batch-processdossie.jar" ]
### CMD [ "sh", "-c", "java -Djava.security.egd=file:/dev/./urandom -Duser.timezone=America/Sao_Paulo -jar /opt/prevjud/prevjud-batch-processdossie.jar" ]
