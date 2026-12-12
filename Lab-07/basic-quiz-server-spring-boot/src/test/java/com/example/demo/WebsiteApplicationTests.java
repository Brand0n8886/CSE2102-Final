package com.example.demo;

import com.example.demo.model.questions.ArrayQuestionsTrueFalse;	
import com.example.demo.model.questions.QuestionTrueFalse;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class ArrayQuestionsTrueFalseTest {

	private ArrayQuestionsTrueFalse questions;

	@BeforeEach
	void setUp() {
		questions = new ArrayQuestionsTrueFalse();
		
	}
	@Test
	void firstQuestionIsTrue() {
		//The earth is the 3rd planet from its star = true
		QuestionTrueFalse firstQuestion = questions.nextQuestion(0);
		assertTrue(firstQuestion.getAnswer());
	}

	@Test
	void secondQuestionIsFalse() {
		//The earth and mars have the same atmosphere: false
		QuestionTrueFalse secondQuestion = questions.nextQuestion(1);
		assertFalse(secondQuestion.getAnswer());
	}

	@Test
	void thirdQuestionIsFalse() {
		//Saturn in the largest planet: false
		QuestionTrueFalse thirdQuestion = questions.nextQuestion(2);
		assertFalse(thirdQuestion.getAnswer());
	}
	@Test
	void fourthQuestionIsTrue() {
		//Jupiter in the largest planet: true
		QuestionTrueFalse fourthQuestion = questions.nextQuestion(3);
		assertTrue(fourthQuestion.getAnswer());
	}

	@Test
	void fifthQuestionIsFalse() {
		//No planets are retrograde in our solar system: false
		QuestionTrueFalse fifthQuestion = questions.nextQuestion(4);
		assertFalse(fifthQuestion.getAnswer());
	}

}

// ./mvnw test