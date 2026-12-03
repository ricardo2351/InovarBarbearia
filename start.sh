#!/bin/sh
# Render e Railway informam a porta pela variavel PORT.
PORTA="${PORT:-8080}"
sed -i "s/port=\"8080\"/port=\"${PORTA}\"/" /usr/local/tomcat/conf/server.xml
exec catalina.sh run
