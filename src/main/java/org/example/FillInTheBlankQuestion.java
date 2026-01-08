package org.example;

import java.time.LocalDateTime;

public class FillInTheBlankQuestion extends Question {
    private String correctAnswer;

    public FillInTheBlankQuestion(String theQuestion, String whoAsked, LocalDateTime whatTime, int difficulty, double maxPoints, String correctAnswer) {
        super(theQuestion, whoAsked, whatTime, difficulty, maxPoints);
        this.correctAnswer = correctAnswer;
    }

    public FillInTheBlankQuestion() {}

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public FillInTheBlankQuestion(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    @Override
    public <T> Correctness checkAnswer(T answer) {
        String studAnswer = (String) answer;

        int len = correctAnswer.length();
        int minLen = len - 2;
        int maxLen = len + 2;

        if (studAnswer.equals(correctAnswer)) {
            return Correctness.correct;
        } else if (partiallyCorrect(studAnswer, correctAnswer, minLen, maxLen)) {
            return Correctness.partially_correct;
        } else {
            return Correctness.incorrect;
        }
    }

    @Override
    public double percetage(Correctness correctness) {
        if (correctness == Correctness.correct) {
            return 1;
        } else if (correctness == Correctness.partially_correct) {
            return 0.5;
        } else {
            return 0;
        }
    }

    public String getCorrectAnswerAsString() {
        return correctAnswer;
    }

    public Object studAnswerType (String originalStudAnswer) {
        return originalStudAnswer;
    }
}
