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
        // delta reprezinta 30% din lungimea raspunsului corect
        int delta = (int)(0.3 * correctAnswer.length());

        if (studAnswer.equals(correctAnswer)) {     // daca e exact acelasi String e corect
            return Correctness.correct;
        } else if (partiallyCorrect(studAnswer, correctAnswer, delta)) {        // cand metoda adiacenta din clasa Question e true, raspunsul e partial corect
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
}
