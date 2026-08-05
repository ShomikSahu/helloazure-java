FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY HelloWorld.java .

RUN javac --release 17 --add-modules jdk.httpserver HelloWorld.java

EXPOSE 8080

CMD ["java", "--add-modules", "jdk.httpserver", "HelloWorld"]