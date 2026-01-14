package org.example;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Platform {
    private Map<String, Exam> exams;            // caut des un examen dupa nume, deci folosesc map pt cautare eficienta
    private Map<String, Student> students;      // la fel pt studenti, ii caut dupa nume
    private String startPath;

    // constructorul primeste din main numele testului ca sa formeze calea de output
    public Platform(String testName) {
        this.startPath = "src/main/resources/" + testName + "/";
        this.exams = new HashMap<>();
        this.students = new HashMap<>();
    }

    // formatter folosit in metode
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");

    // COMANDA 1
    public void createExam(String examName, LocalDateTime startExam, LocalDateTime finishExam) {
        Exam e = new Exam(examName, startExam, finishExam);
        exams.put(examName, e);     // salvez examenul in map, folosind numele drept cheie
    }

    // COMANDA 2
    public void addQuestion(LocalDateTime date, String questionType, String examName, String whoAsked, int difficulty, double maxPoints, String theQuestion, String correctAnswer) {
        Question q;

        // verific ce fel de intrebare am si creez obiectul corespunzator
        if (questionType.equals("open_ended")) {
            q = new OpenEndedQuestion(theQuestion, whoAsked, date, difficulty, maxPoints, correctAnswer);
        } else if (questionType.equals("fill_in_the_blank")) {
            q = new FillInTheBlankQuestion(theQuestion, whoAsked, date, difficulty, maxPoints, correctAnswer);
        } else {
            q = new MultipleChoiceQuestion(theQuestion, whoAsked, date, difficulty, maxPoints, correctAnswer);
        }

        Exam e = exams.get(examName);       // caut examenul dupa nume
        e.addQuestionToList(q);             // adaug intrebarea la examen
    }

    // COMANDA 3
    public void listQuestionsHistory(LocalDateTime date, String examName) throws FileNotFoundException {
        Exam e = exams.get(examName);
        List<Question> history = e.questionsHistory();      // obtin lista de intrebari sortate cronologic

        String timestamp = date.format(formatter);          // formatez data pt numele fisierului
        String path = startPath + "questions_history_" + examName + "_" + timestamp + ".out";
        File file = new File(path);
        PrintWriter pw = new PrintWriter(file);             // deschid fisierul pt scriere

        // parcurg toate intrebarile sortate, construiesc linia de output conform cerintei si o scriu in fisier
        for (Question h : history) {
            StringBuilder text = new StringBuilder().append(h.getWhatTime().format(formatter)).append(" | ").
                    append(h.getTheQuestion()).append(" | ").append(h.getCorrectAnswerAsString()).append(" | ").
                    append(h.getDifficulty()).append(" | ").append(h.getMaxPoints()).append(" | ").append(h.getWhoAsked());
            pw.println(text);
        }

        pw.close();
    }

    // COMANDA 4
    // exact la fel ca mai sus, dar folosesc lista de intrebari sortate dupa dificultate
    public void printExam(LocalDateTime date, String examName) throws FileNotFoundException {
        Exam e = exams.get(examName);
        List<Question> print = e.printQuestions();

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
        if (!students.containsKey(studName)) {                  // verific daca numele studentului exista
            Student s = new Student(studName, studGroup);       // creez studentul doar daca nu exista deja
            students.put(studName, s);                          // il adaug in map
        }
    }

    // COMANDA 6
    public void submitExam (LocalDateTime date, String examName, String studName, List<String> studAnswers) throws IOException {
        Exam e = exams.get(examName);                              // obtin examenul si studentul dupa nume
        Student s = students.get(studName);
        double finalGrade = 0;                                     // variabila unde voi aduna scorurile pe fiecare intrebare
        List<Question> printedQuestions = e.printQuestions();      // obtin lista cu intrebarile sortate pt examen

        try {
            e.submissionIsInInterval(date);                                 // verific daca studentul a terminat examenul la timp
        } catch (SubmissionOutsideTimeIntervalException exception) {        // daca e in afara intervalului
            e.addStudentScore(s, 0);                                  // studentul primeste automat 0 pe examen
            String error = exception.toString() + " | Submission outside of time interval for student " + studName;     // construiesc mesajul

            String path = startPath + "console.out";                        // construiesc calea pt console
            FileWriter fw = new FileWriter(path, true);             // deschid fisierul si scriu in el cu append (nu vreau sa sterg continutul existent)
            PrintWriter pw = new PrintWriter(fw);

            pw.println(error);                                             // scriu mesajul in continuare
            fw.close();
            pw.close();
            return;
        }

        // parcurg toate intrebarile din examen
        for (int i = 0; i < printedQuestions.size(); i++) {
            // iau prima intrebare cu primul raspuns si asa mai departe
            Question q = printedQuestions.get(i);
            String a = studAnswers.get(i);

            // q.studAnswerType(a) converteste din String in ResponseOption cand intrebarea e MCQ
            // pentru ca checkAnswer sa primeasca tipul cerut de fiecare clasa
            Correctness c =  q.checkAnswer(q.studAnswerType(a));                  // verific corectitudinea raspunsului
            double percent = q.percentage(c);                                      // calculez ce procentaj din punctaj va primi pe raspuns in functie de corectitudine
            double scorePerQuestion = percent * q.getMaxPoints();                 // scalez scorul pe intrebare raportat la procent
            finalGrade += scorePerQuestion;                                       // adaug punctele obtinute
        }

        // dupa ce am parcurs toate raspunsurile, salvez nota finala in examen
        e.addStudentScore(s, finalGrade);
    }

    // COMANDA 7
    public void showStudentScore(LocalDateTime date, String studName, String examName) throws IOException {
        Exam e = exams.get(examName);                               // gasesc examenul si studentul
        Student s = students.get(studName);
        Map<Student, Double> scoreMap = e.getStudentScores();      // obtin map de studenti si notele lor pe un anumit examen
        double score = scoreMap.get(s);                            // obtin nota studentului

        // alcatuiesc mesajul si scriu nota cu 2 zecimale
        String timestamp = date.format(formatter);
        String message = timestamp + " | The score of " + studName + " for exam " + examName + " is " + String.format("%.2f", score);

        // scriu mesajul in console cu append
        String path = startPath + "console.out";
        FileWriter fw = new FileWriter(path, true);
        PrintWriter pw = new PrintWriter(fw);

        pw.println(message);
        fw.close();
        pw.close();
    }

    // COMANDA 8
    public void generateReport(LocalDateTime date, String examName) throws FileNotFoundException {
        Exam e = exams.get(examName);
        // folosesc perechea student-nota si sortez alfabetic dupa numele studentului, obtinand o lista
        List<Map.Entry<Student, Double>> alphabeticalList = e.sortStudentsAlphabetically();

        String timestamp = date.format(formatter);
        String path = startPath + "exam_report_" + examName + "_" + timestamp + ".out";
        PrintWriter pw = new PrintWriter(path);

        // parcurg fiecare pereche din lista sortata
        for (Map.Entry<Student, Double> entry : alphabeticalList) {
            // extrag studentul si scorul asociat si scriu in output
            Student s = entry.getKey();
            double score = entry.getValue();
            pw.println(s.getStudName() + " | " + String.format("%.2f", score));
        }

        pw.close();
    }
}
