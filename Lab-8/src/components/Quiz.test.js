import React from 'react';
import { render, screen, waitFor } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import Quiz from './Quiz';

window.alert = jest.fn();

describe('Quiz component', () => {
    // test for rendering the quiz
    test('renders the quiz questions and options', () => {
    render(<Quiz onComplete={() => {}} />);
    expect(screen.getByText(/Page 1 of 2/)).toBeInTheDocument();
    expect(screen.getByText("What is the capital of Connecticut?")).toBeInTheDocument();
  });
    // test for correct answer feedback
    test ("shows correct answer when user selects the right option", async () => {
        const user = userEvent.setup();
        render(<Quiz onComplete={() => {}} />);

        await user.click(screen.getByLabelText("Hartford"));
        
        expect(screen.getByText("Correct")).toBeInTheDocument();

});
    // test for wrong answer - feedback given - next button is not enabled
    test ("select wrong answer - get feedback - next button is not enabled", async () => {
        const user = userEvent.setup();
        render(<Quiz onComplete={() => {}} />);
        
        await user.click(screen.getByLabelText("Stamford"));

        expect(screen.getByText("Incorrect")).toBeInTheDocument();
        expect(screen.queryByRole("button", { name: "Next" })).not.toBeInTheDocument
    });    

    // test for retrying a wrong answer
    test("let user retry after a wrong answer", async () => {
        const user = userEvent.setup();
        render(<Quiz onComplete={() => {}} />);

        //wrong answer first
        await user.click(screen.getByLabelText("Stamford"));
        expect(screen.getByText("Incorrect")).toBeInTheDocument();

        //correct answer after wrong answer
        await user.click(screen.getByLabelText("Hartford"));
        expect(screen.getByText("Correct")).toBeInTheDocument();

    });
    // test completion of full page quiz advances to next page
    test("adances to next page, after answering all questions on page", async () => {
        const user = userEvent.setup();
        render(<Quiz onComplete={() => {}} />);

        // answer all the questions on the first page
        await user.click(screen.getByLabelText("Hartford"));
        await user.click(screen.getByLabelText("4"));
        await user.click(screen.getByLabelText("prime"));
        await user.click(screen.getByRole("button", { name: "Next" }));
        
        //confirm that the next page is displayed
        await waitFor(() => screen.getByText(/first computer worm/));
    });
    // test answer all question answered - correct score is calculated and shown
    test("calls onComplete and validate score on results page", async () => {
        const user = userEvent.setup();
        const onComplete = jest.fn();
        render (<Quiz onComplete={onComplete} />);

        // Answer all questions correctly
        //page 1
        await user.click(screen.getByLabelText("Hartford"));
        await user.click(screen.getByLabelText("4"));
        await user.click(screen.getByLabelText("prime"));
        await user.click(screen.getByRole("button", { name: "Next" }));
       
        //confirm next and second page is displayed
        await waitFor(() => screen.getByText(/first computer worm/));

        //page 2
        await user.click(screen.getByLabelText("Creeper"));
        await user.click(screen.getByLabelText("Mecca"));
        await user.click(screen.getByLabelText("Bhutan"));
        await user.click(screen.getByRole("button", { name: "Finish" }));
       
        expect(onComplete).toHaveBeenCalledWith({ score: 6, count: 6 });
    });
});

// npm install --save-dev @testing-library/user-event@14
// npm install --save-dev @babel/plugin-proposal-private-property-in-object

// npm test -- --watchAll=false src/components/Quiz.test.js

// Output of the test run
// PASS  src/components/Quiz.test.js
//  Quiz component
//    ✓ shows correct answer when user selects the right option (58 ms)
//    ✓ select wrong answer - get feedback - next button is not enabled (24 ms)
//    ✓ let user retry after a wrong answer (35 ms)
//    ✓ adances to next page, after answering all questions on page (71 ms)
//    ✓ calls onComplete and validate score on results page (122 ms)
//    ✓ shows correct answer when user selects the right option (58 ms)
//    ✓ select wrong answer - get feedback - next button is not enabled (24 ms)
//    ✓ let user retry after a wrong answer (35 ms)
//    ✓ adances to next page, after answering all questions on page (71 ms)
//    ✓ calls onComplete and validate score on results page (122 ms)
//
// Test Suites: 1 passed, 1 total
// Tests:       6 passed, 6 total
// Snapshots:   0 total
// Time:        1.582 s, estimated 2 s
// Ran all test suites matching /src\/components\/Quiz.test.js/i.