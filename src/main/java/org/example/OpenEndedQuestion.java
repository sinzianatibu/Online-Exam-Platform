package org.example;

import java.time.LocalDateTime;

public class OpenEndedQuestion extends Question {
    private String correctAnswer;

    public OpenEndedQuestion(String theQuestion, String whoAsked, LocalDateTime whatTime, int difficulty, double maxPoints, String correctAnswer) {
        super(theQuestion, whoAsked, whatTime, difficulty, maxPoints);
        this.correctAnswer = correctAnswer;
    }

    public OpenEndedQuestion() {}

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public OpenEndedQuestion(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    @Override
    public <T> Correctness checkAnswer(T answer) {
        // raspunsul de tip generic answer il fac de tip String
        String studAnswer = (String) answer;

        int len = correctAnswer.length();
        int minLen = (int) (0.7 * len);
        int maxLen = (int) (1.3 * len);

        if (studAnswer.equals(correctAnswer)) {     // daca e exact acelasi String e corect
            return Correctness.correct;
        } else if (partiallyCorrect(studAnswer, correctAnswer, minLen, maxLen)) {        // cand metoda adiacenta din clasa Question e true, raspunsul e partial corect
            return Correctness.partially_correct;
        } else {        // in rest e incorect
            return Correctness.incorrect;
        }
    }

    @Override
    public double percetage(Correctness correctness) {
        if (correctness == Correctness.correct) {
            return 1;
        } else if (correctness == Correctness.partially_correct) {
            return 0.7;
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
