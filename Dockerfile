
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY target/shopcalc.jar app.jar

ENV REG_NO=FA23-BSE-012

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
