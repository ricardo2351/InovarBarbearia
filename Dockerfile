# Etapa 1: compila o projeto e gera o WAR
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# Etapa 2: Tomcat 10.1 com Java 17
FROM tomcat:10.1-jdk17-temurin

RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/ROOT.war /usr/local/tomcat/webapps/ROOT.war

# Ajustes para ambientes com memoria limitada
ENV CATALINA_OPTS="-Xms64m -Xmx320m -Djava.awt.headless=true -Dfile.encoding=UTF-8"

COPY start.sh /start.sh
RUN sed -i 's/\\r$//' /start.sh && chmod +x /start.sh
CMD ["/start.sh"]
