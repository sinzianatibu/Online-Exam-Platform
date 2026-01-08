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
    protected boolean partiallyCorrect (String studAnswer, String correctAnswer, int minLen, int maxLen) {
        // daca lungimea raspunsului studentului nu respecta range ul, e automat raspuns fals
        if (studAnswer.length() < minLen || studAnswer.length() > maxLen)
            return false;

        // daca se incadreaza ca lungime, verific daca raspunsul studentului este substring al raspunsului corect si vice versa
        if (correctAnswer.contains(studAnswer) || studAnswer.contains(correctAnswer))
            return true;

        return false;
    }

    // metoda care va fi implementata de getterii subclaselor
    // folosesc metoda in Platform, cand pentru un obiect de tip Question
    // trebuie sa stiu si correctAnswer (care apartine subclaselor)
    public abstract String getCorrectAnswerAsString();

    // iau raspunsul dat de student in input ca String si am nevoie fie sa ramana String, fie sa il convertesc in ResponseOption
    public abstract Object studAnswerType (String originalStudAnswer);

}
