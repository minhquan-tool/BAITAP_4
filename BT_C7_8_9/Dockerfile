FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B dependency:go-offline || true
COPY src ./src
RUN mvn -B clean package -DskipTests

FROM tomcat:10.1-jdk17-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/BT_C7_1.war /usr/local/tomcat/webapps/ROOT.war

ENV CATALINA_OPTS="-Xms64m -Xmx256m"
EXPOSE 8080

CMD ["sh", "-c", "sed -i -E \"s|<Connector port=\\\"[0-9]+\\\" protocol=\\\"HTTP/1\\.1\\\"|<Connector port=\\\"${PORT:-8080}\\\" protocol=\\\"HTTP/1.1\\\"|\" /usr/local/tomcat/conf/server.xml && exec catalina.sh run"]
