FROM eclipse-temurin:17
COPY target/studentapp.jar studentapp.jar
CMD [ "java","-jar","studentapp.jar" ]