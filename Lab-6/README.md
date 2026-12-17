The MyRestController has four endpoints a GET / that returns a greeting, a POST /say-hi-back that echos, a POST /email-address-valid that checks for @ and . in an email, and a POST /password-quality that scores a password it checks for length, character, variety, and symbols, and labels them Strong, Medium, or Weak.
| Endpoint | Consumes | Returns |
| --- | --- | --- |
| password-quality | Abcdef123!@# | Strong |
| password-quality | HelloWorld | Medium |
| password-quality | ab | Weak |
| email-address-valid | alan@ias.edu | Valid email address |
| email-address-invalid | alan@iasedu | Invalid email address |
| email-address-invalid | @.com | Invalid email address |
| email-address-invalid | alan@ias | Invalid email address |

README

Run in one terminal ./mvnw spring-boot:run

Then run in a separate terminal 

curl -X POST "http://localhost:8080/say-hi-back?data=Hi_there"

To manually test Password
curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/PasswordStrength?password=Abcdef123!@#'   
curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/PasswordStrength?password=ab'
curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/PasswordStrength?password=HelloWorld'

To manually test email
curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/email-address-valid?email=alan@ias.edu'   
curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/email-address-valid?email=alan@iasedu'   
curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/email-address-valid?email=alan@ias'   
curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/email-address-valid?email=@.com'   

To test script - run this in another terminal
./mvnw test

## Tech stack

- Java: 21
- Spring Boot: 4.1.2
- Spring Framework: 7.0.10 (managed by Spring Boot)
- Spring Web MVC: `spring-boot-starter-webmvc` (version managed by Spring Boot)
- Maven: wrapper downloads Maven 3.10.0
- Thymeleaf: not used

## Architecture

![Lab 6 architecture](architecture.svg)