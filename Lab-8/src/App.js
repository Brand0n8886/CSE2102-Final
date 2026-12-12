import logo from './logo.svg';
// import './App.css';
import Quiz from './components/Quiz.js';
import React, { useState } from "react";
import ResultsPage from "./components/ResultsPage";
import questions from "./model/basic_questions.json";

function App () {
  const [phase, setPhase] = useState("quiz"); // track phase of app is in (quiz or results)
  // mconst [answers, setAnswers] = useState([]);
  const [score, setScore] = useState(0); // beginn at 0 and store the number of correct answers
  const [count, setCount] = useState(0); // store the total number of attempts

  const handleQuizComplete = ({ score, count }) => { // update state, handle quiz completion
    setScore(score);
    setCount(count);
    setPhase("results");
  };

  const handleRestart = () => { //restart quiz
    setScore(0); // reset score 0
    setCount(0); // reset count 0
    setCount(0); // reset count 0
    setPhase("quiz"); // start the quiz from the beginning
  };

  return (
    <div className="App">
      // render quiz or results page based on current phase
      {phase === "quiz" ? (
        <Quiz onComplete = {handleQuizComplete} /> // render quiz component
      ) : (
        <ResultsPage score = {score} count = {count} onRestart = {handleRestart} /> // render results page
      )}
    </div>
  );
}

export default App;


//npm start