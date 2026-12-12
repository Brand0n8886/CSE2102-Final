package com.example.demo.controller;

import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.GetMapping; 
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Greeting;
import com.example.demo.model.MyString;
import com.example.demo.model.GetQuestion;
import com.example.demo.model.Count;
import com.example.demo.model.MyString;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.model.questions.*;

@SessionAttributes("count")

@Controller 
public class HomeController { 

	@GetMapping("/") 
	public String home() { 
		return "home";  // for home.html 
	} 

	@GetMapping("/greeting")
		public String greetingForm(Model model) {
			Count count = new Count();
			count.count = count.count + 1;
			model.addAttribute("greeting", new Greeting());
			model.addAttribute("count", new Count());
			
			return "greeting";
	}

	@PostMapping("/greeting")
	public String greetingSubmit(@ModelAttribute Greeting greeting, @ModelAttribute Count count, Model model) {
		model.addAttribute("greeting", greeting);
		model.addAttribute("count", count);
		return "result";
  	}

	@GetMapping({"/get_question", "/get-question"})
	public String questionForm(Model model) {
		Count count = model.containsAttribute("count") ? (Count) model.getAttribute("count") : new Count();
		count.count = count.count + 1;
		System.out.println("Count is " + count.getCount());	
		model.addAttribute("count", count);
		
		MyString myStringObject = model.containsAttribute("myString") ? (MyString) model.getAttribute("myString") : new MyString();
		GetQuestion getQuestion = new GetQuestion();
		myStringObject.setMyString(getQuestion.nextQuestion(count.getCount() - 1).getQuestion());
		model.addAttribute("myString", myStringObject );

		return "question";
	}

	@PostMapping({"/get_question", "/get-question"})
	public String questionFormPOST(	@ModelAttribute("count") Count count, 
									@ModelAttribute("myString") MyString myStringObject, 
									// @RequestParam String answer, 
									@RequestParam(required = false) String answer,
									Model model) {

		// address error condition if answer is null or empty
		if (answer == null || answer.isEmpty()) {
			model.addAttribute("error", "Please select an answer before clicking submit");
			return "question";
		}

			GetQuestion getQuestion = new GetQuestion();
			QuestionTrueFalse qtf = getQuestion.nextQuestion(count.getCount() - 1);
			model.addAttribute("QuestionTrueFalse", qtf);

			Boolean answerBool = Boolean.valueOf(answer);
		
		// address error condition if answer is null or empty
		//	System.out.println("No answer provided");


		// increment counter only after a correct answer 
		if (answerBool.equals(qtf.getAnswer())) {
			count.count = count.count + 1;
			model.addAttribute("count", count);

				//have we completed all 5 questions?
				if (count.getCount() > 5) {
					return "results";
				}

			myStringObject.setMyString(getQuestion.nextQuestion(count.getCount()).getQuestion());
			model.addAttribute("myString", myStringObject);
			model.addAttribute("correct", "Correct answer");
		} else { //wrong answer provided- try again
			model.addAttribute("error", "Incorrect answer. Try Again.");
			myStringObject.setMyString(qtf.getQuestion());
			model.addAttribute("myString", myStringObject);
			model.addAttribute("count", count);
		
		System.out.println("The answer is " + answer);
		}
		return "question";
		
	
	}

}

//  chmod +x mvnw
// ./mvnw clean install 
// ./mvnw dependency:purge-local-repository 
// ./mvnw dependency:tree 
// ./mvnw spring-boot:run

// http://localhost:8080/get_question