// package com.example.demo;

// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication
// public class DemoApplication {

// 	public static void main(String[] args) {
// 		SpringApplication.run(DemoApplication.class, args);
// 	}

// }




// added code down here
package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestParam;  
import org.springframework.web.bind.annotation.RequestBody;  


@RestController
public class MyRestController {

  // public static void main(String[] args) {
	// 	SpringApplication.run(DemoApplication.class, args);
	// }

  @GetMapping(path="/")
  @ResponseStatus(HttpStatus.OK)
  public String getRoot() {
      return "Good day!";
  }

  //  curl.exe -X POST -H "Content-Type: application/json" -d http://localhost:8081/say-hi-back?data=Hi_there
  @PostMapping(path="/say-hi-back", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String say_hi_back(@RequestParam(value = "data", // @RequestBody  @RequestParam
    defaultValue = "Enjoy␣your␣day!\n") String data) {
    return "Echo: " + data;
  }
  //curl.exe -X POST -H "Content-Type: application/json" -d http://localhost:8081/email-address-valid?email="alan@ias.edu"


  //curl.exe -X POST -H "Content-Type: application/json" -d http://localhost:8081/email-address-valid?email="alan@iasedu"


  @PostMapping(path="/email-address-valid", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)

  //email validation 

    public String isEmailValid(@RequestParam(value = "email") String email) {
    String data = "";
    // check if email contains '@' and '.'
    int atIndex = email.indexOf("@"); //find position of '@'
    int dotIndex = email.indexOf("."); //find position of '.'
    boolean valid = atIndex > 0 && dotIndex > atIndex + 1; // '@' not first character and at least 1 character between '@' and '.' (ie @.com is not valid)
    if (valid) {
      data = "Valid email address.";
    } else {
      data = "Invalid email address.";
    }   
    return "Email check: " + email + " is " + data + "\n";
  }

  // public String isEmailValid(@RequestParam(value = "email") String email) {
  //  String data = "";
  //  if (email.contains("@") && email.contains(".")) {
  //    data = "Valid email address.";
  //  } else {
  //    data = "Invalid email address.";
  //  }   
  //    return "Email check: " + email + " is " + data + "\n";
 //  }

  // end of email validation 

  // Password validation
  @PostMapping(path="/PasswordStrength", consumes="application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String PasswordStrong(@RequestParam(value = "password") String password) {
    int score = scorePassword(password); // call ScorePassword, calculate password score and place in score
    String strength = score >=5 ? "Strong" : (score >=3 ? "Medium" : "Weak"); // 5-7 strong, 3-4 medium, 0-2weak
    return "Password strength: " + score + "/7 (" + strength + ")\n"; //7 checks, send response
  }

  private int scorePassword(String password) {
    int score = 0;
    if (password.length() >= 8) score++;
    if (password.length() >= 15) score++;
    if (password.matches(".*[A-Z].*")) score++; //uppercase
    if (password.matches(".*[a-z].*")) score++; //lowercase
    if (password.matches(".*[0-9].*")) score++; //number
    if (password.matches(".*[^A-Za-z0-9].*")) score++; //character
    if (password.matches(".*[!@#$%^&*].*")) score++; //symbol
    return score;
  }

  }

  //chmod +x mvnw
// run the application with: ./mvnw spring-boot:run
