package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Platform {
    private Map<String, Exam> exams;        // caut des un examen dupa nume, deci folosesc Map pentru cautare eficienta
    private String startPath;

    public Platform(String testName) {
        this.startPath = "src/main/resources/" + testName + "/";
        this.exams = new HashMap<>();
    }


    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");

    public void createExam(String examName, LocalDateTime startExam, LocalDateTime finishExam) {
        Exam e = new Exam(examName, startExam, finishExam);
        exams.put(examName, e);
    }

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

    public void listQuestionsHistory(LocalDateTime date, String examName) throws FileNotFoundException {
        Exam e = exams.get(examName);
        List<Question> history = new ArrayList<>();
        history = e.questionsHistory();

        String timestamp = date.format(formatter);

        String path = startPath + "questions_history_" + examName + "_" + timestamp + ".out";
        File file = new File(path);
        PrintWriter out = new PrintWriter(file);

        for (Question h : history) {

            StringBuilder text = new StringBuilder().append(h.getWhatTime().format(formatter)).append(" | ").append(h.getTheQuestion()).
                    append(" | ").append(h.getCorrectAnswerAsString()).append(" | ").append(h.getDifficulty()).
                    append(" | ").append(h.getMaxPoints()).append(" | ").append(h.getWhoAsked());
            out.println(text);
        }

        out.close();
    }
}
