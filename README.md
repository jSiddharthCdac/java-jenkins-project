# Java Jenkins Project

A Java application for Jenkins CI/CD that allows:
1. Custom user messages (instead of "Hello World")
2. Execution of system commands through Java

## Features
- Interactive console application
- Accepts user input for custom messages
- Executes system commands safely
- Maven-based build system
- Jenkins pipeline ready

## Build Instructions

### Local Build
```bash
mvn clean compile
mvn package
java -jar target/java-jenkins-project-1.0-SNAPSHOT.jar