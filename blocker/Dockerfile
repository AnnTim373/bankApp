FROM amazoncorretto:21
COPY target/*.jar bankapp-blocker.jar
ENTRYPOINT ["java","-Dspring.profiles.active=default","-jar","/bankapp-blocker.jar"]
