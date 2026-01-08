package org.example;

import java.util.Map;

public class Student {
    private String studName;
    private String studGroup;
    private Map<String, Double> examScore;

    public Student(String studName, String studGroup) {
        this.studName = studName;
        this.studGroup = studGroup;
    }

    public String getStudName() {
        return studName;
    }

    public void setStudName(String studName) {
        this.studName = studName;
    }

    public String getStudGroup() {
        return studGroup;
    }

    public void setStudGroup(String studGroup) {
        this.studGroup = studGroup;
    }

    public Map<String, Double> getExamScore() {
        return examScore;
    }

    public void setExamScore(Map<String, Double> examScore) {
        this.examScore = examScore;
    }
}
