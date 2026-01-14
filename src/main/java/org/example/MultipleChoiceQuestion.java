package org.example;

import java.time.LocalDateTime;

public class MultipleChoiceQuestion extends Question {
    private ResponseOption correctAnswer;

    public MultipleChoiceQuestion(String theQuestion, String whoAsked, LocalDateTime whatTime, int difficulty, double maxPoints, String correctAnswer) {
        super(theQuestion, whoAsked, whatTime, difficulty, maxPoints);
        this.correctAnswer = ResponseOption.valueOf(correctAnswer);
    }

    public ResponseOption getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(ResponseOption correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    @Override
    public <T> Correctness checkAnswer(T answer) {
        ResponseOption studAnswer = (ResponseOption) answer;

        if (studAnswer.equals(correctAnswer)) {
            return Correctness.correct;
        } else {
            return Correctness.incorrect;
        }
    }

    @Override
    public double percentage(Correctness correctness) {
        if (correctness == Correctness.correct)
            return 1;
        return 0;
    }

    // returnez correctAnswer ca String
    public String getCorrectAnswerAsString() {
        return correctAnswer.toString();
    }

    // convertesc raspunsul la ResponseOption
    public Object studAnswerType (String originalStudAnswer) {
        ResponseOption newStudAnswer = ResponseOption.valueOf(originalStudAnswer);
        return newStudAnswer;
    }
}
