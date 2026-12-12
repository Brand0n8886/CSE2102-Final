package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import jakarta.validation.Valid;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
class MyRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void passwordStrength_strong() throws Exception {
        //in a terminal, next line returns strong so test shoudld return "Strong"
        //curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/PasswordStrength?password=Abcdef123!@#'   
        mockMvc.perform(post("/PasswordStrength")   
                .contentType(MediaType.APPLICATION_JSON)
                .param("password", "Abcdefgh123!@#")) 
            .andExpect(status().isCreated())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Strong"))); // shoudld return "Strong"
    }

    @Test
    void passwordStrength_weak() throws Exception {
        //in a terminal, next line returns weak so test shoudld return "Weak"
        //curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/PasswordStrength?password=ab'
        mockMvc.perform(post("/PasswordStrength")   
                .contentType(MediaType.APPLICATION_JSON)
                .param("password", "ab")) 
            .andExpect(status().isCreated())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Weak"))); // shoudld return "Weak"
    }

    @Test
    void passwordStrength_medium() throws Exception {
        //in a terminal, next line returns medium so test should return "Medium"
        //curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/PasswordStrength?password=HelloWorld'
        mockMvc.perform(post("/PasswordStrength")   
                .contentType(MediaType.APPLICATION_JSON)
                .param("password", "HelloWorld")) 
            .andExpect(status().isCreated())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Medium"))); // should return "Medium"
    }

    @Test
    void email_valid() throws Exception {
        //in a terminal, next line returns valid email so test shoudld return "Valid email address."
        //curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/email-address-valid?email=alan@ias.edu'   
        mockMvc.perform(post("/email-address-valid")   
                .contentType(MediaType.APPLICATION_JSON)
                .param("email", "alan@ias.edu")) 
            .andExpect(status().isCreated())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Valid email address."))); // shoudld return "Valid email address."
    }

    @Test
    void email_invalid() throws Exception {
        //in a terminal, next line returns invalid email so test shoudld return "Invalid email address."
        //curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/email-address-valid?email=alan@iasedu'   
        mockMvc.perform(post("/email-address-valid")   
                .contentType(MediaType.APPLICATION_JSON)
                .param("email", "alan@iasedu")) 
            .andExpect(status().isCreated())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Invalid email address."))); // shoudld return "Invalid email address."
    }

    @Test
    void email_invalid_without_dot_TLD() throws Exception {
        //in a terminal, next line returns invalid email so test shoudld return "Invalid email address."
        //curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/email-address-valid?email=alan@ias'   
        mockMvc.perform(post("/email-address-valid")   
                .contentType(MediaType.APPLICATION_JSON)
                .param("email", "alan@ias"))
            .andExpect(status().isCreated())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Invalid email address."))); // shoudld return "Invalid email address."
    }

    @Test
    void email_invalid_at_dot_com() throws Exception {
        //in a terminal, next line returns invalid email so test shoudld return "Invalid email address."
        //curl -X POST -H "Content-Type: application/json" 'http://localhost:8080/email-address-valid?email=@.com'   
        mockMvc.perform(post("/email-address-valid")   
                .contentType(MediaType.APPLICATION_JSON)
                .param("email", "@.com")) 
            .andExpect(status().isCreated())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Invalid email address."))); // shoudld return "Invalid email address."
    }

//curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@ias.edu"
//curl.exe -X POST -H "Content-Type: application/json" http://localhost:8081/email-address-valid?email="alan@iasedu"

//curl.exe -X POST -H "Content-Type: application/json" http://localhost:8080/email-address-valid?email="alan@ias.edu"
//curl.exe -X POST -H "Content-Type: application/json" http://localhost:8080/email-address-valid?email="alan@iasedu"


}
// run the application with: ./mvnw spring-boot:run
// browse to "demo" folder
// ./mvnw test
// Maven will search for all test classes /demo/src/test/java/com/example/demo
// and find and run MyRestControllerTest and DemoApplicationTests

//remember test runs  = demoapplicationTests (1 test), MyRestControllerTest (4 tests) = total = 5 tests