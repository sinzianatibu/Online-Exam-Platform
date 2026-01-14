[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/6Kxex2x2)

Tibu Sinziana 323CB

Tema 2 POO

    Main.java

In main se initializeaza platforma si are loc gestionarea comenzilor
din input. Citesc fisierul de input linie cu linie si dau split dupa
fiecare " | " si trim. Fiecare bucata obtinuta va fi adaugata intr un
ArrayList si reprezinta informatii despre comanda. Pentru fiecare comanda,
apelez metoda corespunzatoare din clasa Platform cu parametrii obtinuti
din input. Fac conversia partilor din String in double, int sau LocalDateTime,
folosind formatul precizat.

    Platform.java

Clasa Platform implementeaza toate comenzile procesate in Main.
Ea contine colectiile "Map<String, Exam>" si "Map<String, Student>"
care au fost alese pentru a putea gasi in O(1) examenele si studentii
dupa nume. Toate comenzile in afara de "register_student" specifica 
un examen prin numele sau, iar comenzile "register_student", "submit_exam" 
si "show_student_score" identifica studentul dupa nume. Map permite
acces direct la obiect prin metoda get(). 

Metodele clasei sunt:

*createExam* - creeaza o instanta a unui examen si o salveaza 
in Map, folosind numele drept cheie

*addQuestion* - verifica ce fel de intrebare este si apeleaza constructorul obiectului corespunzator,
apoi adauga intrebarea in lista de intrebari

*listQuestionsHistory* - cauta examenul dupa numele primit ca parametru si obtine lista de intrebari
sortata cronologic, folosind metoda din Exam. Apoi formateaza timestampul primit pentru a construi 
numele fisierului de output si il creeaza. Pentru fiecare intrebare, extrage datele cerute 
si alcatuieste textul care va fi scris linie cu linie in fisier.

*printExam* - identic cu "listQuestionsHistory", doar ca se foloseste metoda din
Exam care sorteaza dupa dificultate

*registerStudent* - cauta studentul dupa nume pentru a verifica daca exista deja, iar daca nu, 
 creeaza un nou Student cu numele si grupa primite ca parametri si il adauga in colectie.

*submitExam* - metoda verifica in primul rand daca submitul unui examen are loc in intervalul permis, iar daca nu,
se arunca o exceptie, studentul primeste automat 0 pe examen si se afiseaza un mesaj corespunzator in console.out. Cand scriu in console,
folosesc FileWriter cu append = true deoarece nu vreau sa suprascriu, ci sa scriu in continuare.
Daca submitul e valid, metoda parcurge intrebarile si raspunsurile studentului in paralel si verifica
fiecare raspuns folosind "checkAnswer". Apoi calculeaza scorul obtinut in functie de corectitudine si aduna tot la nota finala. 
Nota e salvata in cadrul examenului pentru studentul respectiv.

*showStudentScore* - cauta examenul si studentul dupa nume, obtine Map-ul student-nota pentru examenul respectiv
si dupa obtine scorul studentului pe acel examen. Construieste mesajul cerut si il adauga in console.out.

*generateReport* - foloseste perechile student-nota si le adauga intr o lista, apoi le sorteaza alfabetic. Apoi
parcurge fiecare pereche din lista, extrage studentul si nota si le scrie in output.

    Exam.java

Clasa Exam contine atributele din enunt, plus colectiile "List<Question.>" si "Map<Student, Double>".
Folosesc o lista de intrebari pentru a le retine in ordinea in care au fost adaugate.
Lista permite parcurgerea intrebarilor si aplicarea usoara a diferitelor sortari necesare ( cronologica pentru "questionsHistory"
sau dupa dificultate pentru "printQuestions"). Colectia "Map<Student, Double>" este utilizata pentru a asocia fiecarui student scorul obtinut la examen. 
Map permite acces rapid la nota unui student folosind obiectul Student drept cheie in metodele "addStudentScore", "showStudentScore" si "generateReport".

*questionsHistory* - metoda creeaza o copie a listei de intrebari pentru a evita modificarea acesteia. 
Copia este sortata folosind o clasa anonima Comparator, unde metoda compare ordoneaza intrebarile cronologic dupa data 
la care au fost adaugate (folosind compareTo). In caz de egalitate, se sorteaza dupa numele autorului. Se returneaza lista de intrebari sortata.

*printQuestions* si *sortStudentsAlphabetically* - metode identice de sortare, doar ca a doua face o lista de perechi student-scor si pe aceea o sorteaza

*submissionIsInInterval* - verifica daca submisia unui examen este inainte de ora inceperii sau dupa ora terminarii unui examen, iar daca
nu se incadreaza in interval, arunca o exceptie care va fi tratata in Platform.

    Student.java

Clasa Student are ca atribut colectia "Map<String, Double>" care retine nota studentului respectiv
la fiecare examen. Nu folosesc acest atribut, dar este cerut in cerinta si am ales un Map pentru a avea legatura 
examen-nota in cazul in care un student ar fi trebuit sa caute eficient nota la un examen.

    Gradable.java

Interfata contine doar metoda abstracta percentage, ca in cerinta.

    Question.java

*checkAnswer* - metoda abstracta generica, returneaza corectitudinea raspunsului

*partiallyCorrect* - metoda suplimentara care verifica daca un raspuns este partial corect, folosita de OpenEndedQuestion si FillInTheBlankQuestion.
Verifica daca lungimea raspunsului studentului nu respecta rangeul, caz in care raspunsul e automat raspuns fals. Daca se incadreaza ca lungime, metoda 
verifica daca raspunsul studentului este substring al raspunsului corect si vice versa.

*getCorrectAnswerAsString* - am nevoie de metoda pentru a nu folosi instanceOf. In Platform
am un obiect de tip Question pentru care vreau sa stiu raspunsul corect, insa doar subclasele au atributul correctAnswer.
Pentru a putea accesa raspunsul subclaselor, creez aceasta metoda abstracta care va fi implementata de subclase ca getter. 

*studAnswerType* - am creat metoda tot pentru a evita folosirea instanceOf. 
In Platform primesc un String din input pe post de raspuns, insa metodele clasei MultipleChoiceQuestion asteapta un raspuns de tip ResponseOption.
Aceasta metoda abstracta va fi implementata de subclasele Question si va returna raspunsul ca obiectul cerut.

    OpenEndedQuestion.java, FillInTheBlankQuestion.java, MultipleChoiceQuestion.java

Clasele suprascriu metoda abstracta generica "checkAnswer" din Question si metoda abstracta "percentage" din Gradable si le implementeaza conform cerintei.
In MCQ, metoda "getCorrectAnswerAsString" converteste un ResponseOption in String, iar in "studAnswerType", converteste un String in ResponseOption.

    Correctness.java, ResponseOption.java
Sunt Enumurile cerute in enunt.

    SubmissionOutsideTimeIntervalException.java
Exceptia personalizata e utilizata pentru a semnala incercarea de a trimite o 
solutie in afara intervalului de timp permis. Clasa stocheaza momentul erorii intr un obiect de tip LocalDateTime 
si suprascrie metoda toString() pentru a returna data si ora in formatul specificat. Aceasta va fi folosita pentru 
formularea mesajului de eroare in Platform.