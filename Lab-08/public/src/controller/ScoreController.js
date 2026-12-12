export function computerScore(answers) {
    // if (!Array.isArray(answers)) {
    if (!Array.isArray(answers) || answers.length === 0) {
        return {correct: 0, total: 0, percentage: 0, passed: false };
    }

    const correct = answers.filter( 
        (a) => a.selected == a.correct // check if selected answer is correct
    ).length;

    const total = answers.length; // total number of questions
    const percentage = Math.round ((correct / total) * 100); // calculate percentage of correct answers
    const passed = percentage >= 70; // determine if percentage meets the passing threshold

    return { correct, total, percentage, passed };
}
export function formatScore(score) {
    return `${score.correct}/${score.total} (${score.percentage}%)`;
}    
