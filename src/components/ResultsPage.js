import React from "react";
import { formatScore } from "../controller/ScoreController";



export default function ResultsPage ({ score, count, onRestart }) {
    //check score and count are valid to guard divsion by zero
    const percentage = count > 0 ? Math.round ((score / count) * 100) : 0;
    //dpassing percentage threshold for passing the quiz
    const passed = percentage >= 70;
    // result object containing correct, total, percentage, pass status
    const result = { correct: score, total: count, percentage, passed };


    return (
        <div>
            <h1>Quiz Results</h1>
            <p data-testid = "score-display">{formatScore(result)}</p>
            <p data-testid = "pass-status">
                {passed ? "Congratulations! You passed the quiz." : "Sorry, you did not pass the quiz."}
            </p>
            <button onClick = {onRestart} data-testid = "restart-button">
                Restart Quiz
            </button>
        </div>

    );
}
