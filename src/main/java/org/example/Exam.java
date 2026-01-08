package org.example;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.*;

public class Exam {
    private String examName;
    private LocalDateTime startTime;
    private LocalDateTime finishTime;
    private List<Question> questions;
    private Map<Student, Double> studentScores;

    public Exam(String examName, LocalDateTime startTime, LocalDateTime finishTime) {
        this.examName = examName;
        this.startTime = startTime;
        this.finishTime = finishTime;
        this.questions = new ArrayList<>();
        this.studentScores = new HashMap<>();
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getFinishTime() {
        return finishTime;
    }

    public void setFinishTime(LocalDateTime finishTime) {
        this.finishTime = finishTime;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

    public Map<Student, Double> getStudentScores() {
        return studentScores;
    }

    public void setStudentScores(Map<Student, Double> studentScores) {
        this.studentScores = studentScores;
    }

    // adaug o intrebare in lista
    public void addQuestionToList(Question q) {
        questions.add(q);
    }

    // sortez cronologic dupa data, apoi alfabetic dupa autor
    public List<Question> questionsHistory() {
        // creez o lista goala in care voi pune intrebarile
        List<Question> copy = new ArrayList<>();
        // adaug toate intrebarile in copy
        copy.addAll(questions);

        // ma folosesc de o clasa anonima pentru a compara
        copy.sort(new Comparator<Question>() {
            @Override
            public int compare(Question q1, Question q2) {
                // daca data intrebarilor nu coincide
                if (!q1.getWhatTime().isEqual(q2.getWhatTime())) {
                    // ordonez dupa data
                    return q1.getWhatTime().compareTo(q2.getWhatTime());
                }
                // daca data coincide, ordonez dupa autor
                return q1.getWhoAsked().compareTo(q2.getWhoAsked());
            }
        });

        // returnez lista sortata
        return copy;
    }

    // analog
    public List<Question> printQuestions() {
        List<Question> copy = new ArrayList<>();
        copy.addAll(questions);

        copy.sort(new Comparator<Question>() {
            @Override
            public int compare(Question q1, Question q2) {
                if (q1.getDifficulty() != q2.getDifficulty()) {

                    return q1.getDifficulty() - q2.getDifficulty();
                }
                return q1.getTheQuestion().compareTo(q2.getTheQuestion());
            }
        });

        return copy;
    }

    // adaug un student si scorul sau
    public void addStudentScore(Student student, double score) {
        studentScores.put(student, score);
    }


    public List<Map.Entry<Student, Double>> sortScores() {
        List<Map.Entry<Student, Double>> list = new ArrayList<>();
        list.addAll(studentScores.entrySet());

        list.sort(new Comparator<Map.Entry<Student, Double>>() {
            @Override
            public int compare(Map.Entry<Student, Double> e1, Map.Entry<Student, Double> e2) {
                return Double.compare(e2.getValue(), e1.getValue());
            }
        });

        return list;
    }

    public void writeScoresToFile(String path) throws FileNotFoundException {
        PrintWriter pw = new PrintWriter(path);

        for (Map.Entry<Student, Double> e : sortScores()) {
            Student s = e.getKey();
            double score = e.getValue();

            pw.println(s.getStudName() + " | " + String.format("%.2f", score));
        }

        pw.close();
    }

    public List<Map.Entry<Student, Double>> sortStudentsAlphabetically() {
        List<Map.Entry<Student, Double>> list = new ArrayList<>();
        list.addAll(studentScores.entrySet());

        list.sort(new Comparator<Map.Entry<Student, Double>>() {
            @Override
            public int compare(Map.Entry<Student, Double> e1, Map.Entry<Student, Double> e2) {
                return e1.getKey().getStudName().compareTo(e2.getKey().getStudName());
            }
        });

        return list;
    }


    public void submissionIsInInterval(LocalDateTime date) throws SubmissionOutsideTimeIntervalException {
        if (date.isBefore(startTime) || date.isAfter(finishTime))
            throw new SubmissionOutsideTimeIntervalException(date);
    }

}
