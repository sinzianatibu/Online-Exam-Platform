package org.example;

import java.time.LocalDateTime;

public class OpenEndedQuestion extends Question {
    private String correctAnswer;

    public OpenEndedQuestion(String theQuestion, String whoAsked, LocalDateTime whatTime, int difficulty, double maxPoints, String correctAnswer) {
        super(theQuestion, whoAsked, whatTime, difficulty, maxPoints);
        this.correctAnswer = correctAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    // suprascriu metoda de verificare a raspunsului
    @Override
    public <T> Correctness checkAnswer(T answer) {
        // raspunsul de tip generic answer il fac de tip String
        String studAnswer = (String) answer;

        int len = correctAnswer.length();
        int minLen = (int) (0.7 * len);         // -30% din lungime
        int maxLen = (int) (1.3 * len);         // +30% din lungime

        if (studAnswer.equals(correctAnswer)) {     // daca e exact acelasi String e corect
            return Correctness.correct;
        } else if (partiallyCorrect(studAnswer, correctAnswer, minLen, maxLen)) {        // cand metoda adiacenta din clasa Question e true, raspunsul e partial corect
            return Correctness.partially_correct;
        } else {        // in rest e incorect
            return Correctness.incorrect;
        }
    }

    // suprascriu metoda de stabilire a procentului
    @Override
    public double percentage(Correctness correctness) {
        if (correctness == Correctness.correct) {
            return 1;
        } else if (correctness == Correctness.partially_correct) {
            return 0.7;
        } else {
            return 0;
        }
    }

    // returnez correctAnswer ca sa fie accesibil de Platform prin Question
    public String getCorrectAnswerAsString() {
        return correctAnswer;
    }

    // raspunsul ramane String
    public Object studAnswerType (String originalStudAnswer) {
        return originalStudAnswer;
    }
}
