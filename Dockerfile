FROM eclipse-temurin:25.0.5.1_2-jdk-noble

ADD target/rest-demo.jar rest-demo.jar

ENTRYPOINT ["java", "-jar" , "/rest-demo.jar"]