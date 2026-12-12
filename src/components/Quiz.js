import React from 'react';
import quizPageStyle from '../QuizPageStyle';
import my_state from './my_state';
// import the quiz questions from JSON file 
import  my_questions from '../model/basic_questions.json';

{/* number of questions displayed per page */}
const questions_per_page = 3;

// scorecard for tracking the quiz progress
class Quiz extends React.Component {

    state = {
        score: 0,
        count: 0,
        page: 0,
        answered: {},
        feedback: null
    };

    // calculate the total pages based on number of questions per page
    totalPages = Math.ceil(my_questions.length / questions_per_page);

    // get questions for current page 
    getPageQuestions = () => {
        const start = this.state.page * questions_per_page;
        return my_questions.slice(start, start + questions_per_page);
    };

    // Check answer - if right lock question and advance to next question - otherwsise try again
    handleAnswer = (quest, ans) => {
        if (this.state.answered[quest.id]) return; 
    
        if (ans.isCorrect) {
        const newAnswered = { ...this.state.answered, [quest.id]: true };
            this.setState({
                score: this.state.score + 1,
                count: this.state.count + 1,
                answered: newAnswered,
                feedback: "Correct"
            });
        } else {
            this.setState({
                count: this.state.count + 1,
                
                feedback: "Incorrect"
            });
        }
        };

// have all questions on current page been answered - yes then show next button
allAnsweredOnPage = () => {
    return this.getPageQuestions().every (q => this.state.answered[q.id]);
};

// if more pages move to next page otherwise call onComplete to get to results page
handleNext = () => {
    if (this.state.page < this.totalPages - 1) {
        this.setState({ page: this.state.page + 1, feedback: null });
    } else {
        this.props.onComplete({ score: this.state.score, count: this.state.count });
    }
};  

render () {
    const questions = this.getPageQuestions();
    const isLastPage = this.state.page === this.totalPages - 1;

    return (
        <div style={quizPageStyle}>
            <h1> Page {this.state.page + 1} of {this.totalPages} </h1> // display page number
            {questions.map((quest) => ( // render each question and answers
                <div key={quest.id}>
                    <h2>{quest ["question"]}</h2>
                    {quest["answers"].map((ans) => (
                        <div key = {ans["answer"]}>
                            <label>
                            <input
                                type="radio" // radio buttons for selecting answer
                                name={quest ["id"]}
                                disabled = {this.state.answered[quest.id]} // one answer correct lock question
                                onClick={() => this.handleAnswer(quest, ans)}
                            />
                            {ans["answer"]}
                        </label>
                        <br />
                    </div>
                ))}
                <br />
            </div>
        ))}
        {this.allAnsweredOnPage() && (
            <button onClick={this.handleNext}>
                {/* if last page show Finish instead of Next */}
                {isLastPage ? "Finish" : "Next"}
            </button>
        )}
        {this.state.feedback && <p>{this.state.feedback}</p>}                
        </div>
    );    
}        
}
export default Quiz;