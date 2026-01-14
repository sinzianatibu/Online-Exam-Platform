package org.example;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        // numele testului e primit ca prim argument
        String testName = args[0];

        // construiesc calea fisierului de input
        String path = "src/main/resources/" + testName + "/input.in";

        // deschid fisierul
        File file = new File(path);
        Scanner scanner = new Scanner(file);

        // creez platforma
        Platform platform = new Platform(testName);

        // cat linie cu linie din input
        while (scanner.hasNext()) {
            String line = scanner.nextLine();

            // separ linia dupa | (fac si trim ca sa scap de spatii) si pun partile intr un arraylist
            List<String> parts = new ArrayList<>();
            String[] tempParts = line.split("\\|");
            for (String p : tempParts)
                parts.add(p.trim());

            // extrag stringul cu data si ora
            String dateString = parts.get(0);
            // creez un formatter dupa forma din input
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy-HH-mm");
            // convertesc stringul in localdatetime dupa formatul
            LocalDateTime date = LocalDateTime.parse(dateString, formatter);

            // in functie de comanda, apelez o metoda diferita din platform
            String cmd = parts.get(1);

            switch (cmd) {
                case "create_exam": {
                    String examName = parts.get(2);
                    LocalDateTime examStart = LocalDateTime.parse(parts.get(3), formatter);
                    LocalDateTime examFinish = LocalDateTime.parse(parts.get(4), formatter);
                    platform.createExam(examName, examStart, examFinish);
                    break;
                }
                case "add_question": {
                    String questionType = parts.get(2);
                    String examName = parts.get(3);
                    String whoAsked = parts.get(4);
                    int difficulty = Integer.parseInt(parts.get(5));
                    double maxPoints = Double.parseDouble(parts.get(6));
                    String theQuestion = parts.get(7);
                    String correctAnswer = parts.get(8);
                    platform.addQuestion(date, questionType, examName, whoAsked, difficulty, maxPoints, theQuestion, correctAnswer);
                    break;
                }
                case "list_questions_history": {
                    String examName = parts.get(2);
                    platform.listQuestionsHistory(date, examName);
                    break;
                }
                case "print_exam": {
                    String examName = parts.get(2);
                    platform.printExam(date, examName);
                    break;
                }
                case "register_student": {
                    String studName = parts.get(2);
                    String studGroup = parts.get(3);
                    platform.registerStudent(studName, studGroup);
                    break;
                }
                case "submit_exam": {
                    String examName = parts.get(2);
                    String studName = parts.get(3);
                    List<String> studAnswers = new ArrayList<>();
                    for (int i = 4; i < parts.size(); i++)
                        studAnswers.add(parts.get(i));
                    platform.submitExam(date, examName, studName, studAnswers);
                    break;
                }
                case "show_student_score": {
                    String studName = parts.get(2);
                    String examName = parts.get(3);
                    platform.showStudentScore(date, studName, examName);
                    break;
                }
                case "generate_report": {
                    String examName = parts.get(2);
                    platform.generateReport(date, examName);
                    break;
                }
                case "exit": {
                    return;
                } default:
                    break;
                }
            }

        scanner.close();
        }
}