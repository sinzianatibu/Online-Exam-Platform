package org.example;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Platform {
    private Map<String, Exam> exams;        // caut des un examen dupa nume, deci folosesc Map pentru cautare eficienta
    private Map<String, Student> students;
    private String startPath;

    public Platform(String testName) {
        this.startPath = "src/main/resources/" + testName + "/";
        this.exams = new HashMap<>();
        this.students = new HashMap<>();
    }

    // COMANDA 1

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");

    public void createExam(String examName, LocalDateTime startExam, LocalDateTime finishExam) {
        Exam e = new Exam(examName, startExam, finishExam);
        exams.put(examName, e);
    }

    // COMANDA 2
    public void addQuestion(LocalDateTime date, String questionType, String examName, String whoAsked, int difficulty, double maxPoints, String theQuestion, String correctAnswer) {
        Question q;
        if (questionType.equals("open_ended")) {
            q = new OpenEndedQuestion(theQuestion, whoAsked, date, difficulty, maxPoints, correctAnswer);
        } else if (questionType.equals("fill_in_the_blank")) {
            q = new FillInTheBlankQuestion(theQuestion, whoAsked, date, difficulty, maxPoints, correctAnswer);
        } else {
            q = new MultipleChoiceQuestion(theQuestion, whoAsked, date, difficulty, maxPoints, correctAnswer);
        }

        Exam e = exams.get(examName);
        e.addQuestionToList(q);
    }

    // COMANDA 3

    public void listQuestionsHistory(LocalDateTime date, String examName) throws FileNotFoundException {
        Exam e = exams.get(examName);
        List<Question> history = new ArrayList<>();
        history = e.questionsHistory();

        String timestamp = date.format(formatter);

        String path = startPath + "questions_history_" + examName + "_" + timestamp + ".out";
        File file = new File(path);
        PrintWriter pw = new PrintWriter(file);

        for (Question h : history) {

            StringBuilder text = new StringBuilder().append(h.getWhatTime().format(formatter)).append(" | ").append(h.getTheQuestion()).
                    append(" | ").append(h.getCorrectAnswerAsString()).append(" | ").append(h.getDifficulty()).
                    append(" | ").append(h.getMaxPoints()).append(" | ").append(h.getWhoAsked());
            pw.println(text);
        }

        pw.close();
    }

    // COMANDA 4
    // seamana cu cea de sus, sa vad daca fac 2 in 1
    public void printExam(LocalDateTime date, String examName) throws FileNotFoundException {
        Exam e = exams.get(examName);
        List<Question> print = new ArrayList<>();
        print = e.printQuestions();

        String timestamp = date.format(formatter);

        String path = startPath + "print_exam_" + examName + "_" + timestamp + ".out";
        File file = new File(path);
        PrintWriter pw = new PrintWriter(file);

        for (Question p : print) {

            StringBuilder text = new StringBuilder().append(p.getMaxPoints()).append(" | ").append(p.getTheQuestion()).
                    append(" | ").append(p.getDifficulty()).append(" | ").append(p.getCorrectAnswerAsString());
            pw.println(text);
        }

        pw.close();
    }

    // COMANDA 5
    public void registerStudent(String studName, String studGroup) {
        if (!students.containsKey(studName)) {      // caut studentul dupa nume si daca nu exista
            Student s = new Student(studName, studGroup);       // creez studentul
            students.put(studName, s);      // il adaug in hashmap dupa nume
        }
    }

    // COMANDA 6

    public void submitExam (LocalDateTime date, String examName, String studName, List<String> studAnswers) throws IOException {
        Exam e = exams.get(examName);                              // gasesc examenul cu numele respectiv
        Student s = students.get(studName);                        // gasesc studentul dupa nume
        double finalGrade = 0;                                         // adun scorurile pe fiecare intrebare si obtin nota finala
        List<Question> printedQuestions = e.printQuestions();      // sortez intrebarile dupa ordinea in care sunt in examen

        try {
            e.submissionIsInInterval(date);                                 // verific daca studentul a terminat examenul la timp
        } catch (SubmissionOutsideTimeIntervalException exception) {        // daca prind exceptie
            e.addStudentScore(s, 0);                                  // ii dau automat 0 pe examen
            String error = exception.toString() + " | Submission outside of time interval for student " + studName;     // construiesc mesajul

            String path = startPath + "console.out";
            File file = new File(path);
            try (PrintWriter pw = new PrintWriter(new FileWriter(path, true))) {
                pw.println(error);         // scriu mesajul in console.out
            }

            return;
        }

        // parcurg toate intrebarile din examen
        for (int i = 0; i < printedQuestions.size(); i++) {
            // iau prima intrebare si primul raspuns samd
            Question q = printedQuestions.get(i);
            String a = studAnswers.get(i);

            // q.studAnswerType(a) converteste din String in ResponseOption cand intrebarea e MCQ, pentru ca scheckAnswer sa primeasca tipul cerut de fiecare clasa
            Correctness c =  q.checkAnswer(q.studAnswerType(a));      // verific corectitudinea raspunsului
            double percent = q.percetage(c);        // calculez ce procentaj din punctaj va primi pe raspuns in functie de corectitudine
            double scorePerQuestion = percent * q.getMaxPoints();
            finalGrade += scorePerQuestion;
        }

        // dupa ce am parcurs toate raspunsurile, adaug nota finala
        e.addStudentScore(s, finalGrade);
    }

    // COMANDA 7
    public void showStudentScore(LocalDateTime date, String studName, String examName) throws IOException {
        Exam e = exams.get(examName);
        Student s = students.get(studName);
        double score = e.getStudentScores().get(s);

        String timestamp = date.format(formatter);
        String message = timestamp + " | The score of " + studName + " for exam " + examName + " is " + String.format("%.2f", score);

        String path = startPath + "console.out";
        File file = new File(path);
        try (PrintWriter pw = new PrintWriter(new FileWriter(path, true))) {
            pw.println(message);
        }
    }

    // COMANDA 8
    public void generateReport(LocalDateTime date, String examName) throws FileNotFoundException {
        Exam e = exams.get(examName);
        String timestamp = date.format(formatter);
        String path = startPath + "exam_report_" + examName + "_" + timestamp + ".out";
        PrintWriter pw = new PrintWriter(path);

        for (Map.Entry<Student, Double> ex : e.sortStudentsAlphabetically()) {
            Student s = ex.getKey();
            double score = ex.getValue();
            pw.println(s.getStudName() + " | " + String.format("%.2f", score));
        }

        pw.close();
    }

}
