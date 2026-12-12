import { computerScore } from "./ScoreController";

describe("computerScore", () => {

    test ("returns zeros for empty array", () => {
        expect (computerScore([])).toEqual({ correct: 0, total: 0, percentage: 0, passed: false });
    });

    test ("counts correct answers", () => {
        const answers = [
            { selected: "a", correct: "a" }, 
            { selected: "b", correct: "b" },
            { selected: "c", correct: "c" },
        ];
        expect(computerScore(answers)).toEqual({ correct: 3, total: 3, percentage: 100, passed: true });
    });
}); 




// npm test -- --watchAll=false src/controller/ScoreController.test.js