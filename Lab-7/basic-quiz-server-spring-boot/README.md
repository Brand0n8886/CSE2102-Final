# basic-quiz-server-spring-boot
>the quiz server checks for empty answers and incorrect answers also ending at a completion page that can returns to home page
>
# Run the following commands
> > Rebuild class files and Spring-boot cache <br />
> mvn clean install <br />
> mvn dependency:purge-local-repository <br />
> mvn dependency:tree <br />
>> mvn spring-boot:run <br />
# keep the mvn spring-boot:run command running
> paste /get_question at the end of the test page to access questions

> 

# For the controller navigate to the following by pasting this
> /workspaces/CSE2102-Final/Lab-7/basic-quiz-server-spring-boot/src/main/java/com/example/demo/controller/HomeController.java

## Tech stack

- Java: 17
- Spring Boot: 3.3.5
- Spring Framework: 6.1.14 (managed by Spring Boot)
- Spring Web: `spring-boot-starter-web` (version managed by Spring Boot)
- Thymeleaf: 3.1.2.RELEASE
- Maven: wrapper script present, but no `.mvn/wrapper/maven-wrapper.properties` is included; Maven version is not pinned

## Architecture

![Lab 7 architecture](architecture.svg)

