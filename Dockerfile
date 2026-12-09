FROM eclipse-temurin:25.0.5.1_2-jre-noble

COPY target/rest-demo.jar rest-d.jar

ENTRYPOINT ["java", "-jar", "/rest-d.jar"]