package org.example;

import java.time.LocalDateTime;

public abstract class Question implements Gradable {
    private String theQuestion;
    private String whoAsked;
    private LocalDateTime whatTime;
    private int difficulty;
    private double maxPoints;

    public Question(String theQuestion, String whoAsked, LocalDateTime whatTime, int difficulty, double maxPoints) {
        this.theQuestion = theQuestion;
        this.whoAsked = whoAsked;
        this.whatTime = whatTime;
        this.difficulty = difficulty;
        this.maxPoints = maxPoints;
    }

    public Question() {}

    public String getTheQuestion() {
        return theQuestion;
    }

    public void setTheQuestion(String theQuestion) {
        this.theQuestion = theQuestion;
    }

    public String getWhoAsked() {
        return whoAsked;
    }

    public void setWhoAsked(String whoAsked) {
        this.whoAsked = whoAsked;
    }

    public LocalDateTime getWhatTime() {
        return whatTime;
    }

    public void setWhatTime(LocalDateTime whatTime) {
        this.whatTime = whatTime;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    public double getMaxPoints() {
        return maxPoints;
    }

    public void setMaxPoints(double maxPoints) {
        this.maxPoints = maxPoints;
    }

    public abstract <T> Correctness checkAnswer (T answer);

    // metoda suplimentara care verifica daca un raspuns este parial corect, folosita de OpenEndedQ si FillInQ
    // delta este range ul in care se poate gresi pentru fiecare caz
    protected boolean partiallyCorrect (String studAnswer, String correctAnswer, int delta) {

        // calculez lungimea minima si maxima acceptata
        int minLength = correctAnswer.length() - delta;
        int maxLength = correctAnswer.length() + delta;

        // daca lungimea raspunsului studentului nu respecta range ul, e automat raspuns fals
        if (studAnswer.length() < minLength || studAnswer.length() > maxLength)
            return false;

        // daca se incadreaza ca lungime, verific daca raspunsul studentului este substring al raspunsului corect si vice versa
        if (correctAnswer.contains(studAnswer) || studAnswer.contains(correctAnswer))
            return true;

        return false;
    }

    // metoda care va fi implementata de getteri subclaselor
    // folosesc metoda in Platform, cand pentru un obiect de tip Question
    // trebuie sa stiu si correctAnswer (care apartie subclaselor)
    public abstract String getCorrectAnswerAsString();

}
