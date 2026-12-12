import React from "react";
import { render, screen } from "@testing-library/react";
import userEvent from "@testing-library/user-event";
import ResultsPage from "./ResultsPage";

describe("ResultsPage", () => {
    test ("display formatted results", () => {
        render (<ResultsPage score = {3} count = {6} onRestart={() => {}} />);
        expect (screen.getByTestId ("score-display")).toHaveTextContent("3/6 (50%)");
    });
});

    test (" display quiz pass message for > 70%", () => {
        render (<ResultsPage score = {7} count = {10} onRestart={() => {}} />);
        expect (screen.getByTestId ("pass-status")).toHaveTextContent("Congratulations");
    });


    test (" display quiz fail message for > 70%", () => {
    render (<ResultsPage score = {3} count = {6} onRestart={() => {}} />);
    expect (screen.getByTestId ("pass-status")).toHaveTextContent("Sorry");
    });

// npm test -- --watchAll=false src/components/ResultsPage.test.js

// run all tests
// npm test -- --watchAll=false