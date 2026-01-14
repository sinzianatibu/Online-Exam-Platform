_**Statistici
in urma examenelor**_

Platforma poate fi extinsa dincolo de functionalitatea de examinare, prin 
introducerea unei modalitati de analiza a performantei si generare de statistici.

Aceasta presupune introducerea clasei _Statistics_, care are 
rolul de a procesa date in urma examenelor, fiind separata de logica de stocare a informatiilor
pentru a nu aglomera clasele _Exam_ sau _Student_. 
Clasa preia colectiile de scoruri si raspunsuri si formuleaza statistici
pentru profesor, utile in analizarea procesului de examinare. Cateva din metodele care pot fi incluse in clasa sunt:

_Analiza promovabilitatii_: Metoda calculeaza cati studenti au obtinut o nota peste pragul 
de trecere si returneaza un procent. Este o metoda utila pentru a vedea rapid succesul general al examenului si pentru a
genera liste doar cu studentii care au promovat.

_Identificarea intrebarilor dificile si usoare_:
Desi intrebarile au un grad de dificultate atribuit de autor, rezultatele elevilor pot 
sa nu corespunda. Metoda analizeaza performanta fiecarei intrebari, verificand procentul de 
raspunsuri corecte. In urma acestei analize, s ar putea modifica dificultatea unei intrebari (daca elevii nu au
reusit sa raspunda deloc la o intrebare considerata de dificultate medie, de exemplu, ea ar deveni o intrebare dificila).

_Calcularea mediei_: Calculeaza media notelor tuturor participantilor la un examen. Ajuta la identificarea nivelului mediu de pregatire al grupei si 
tine evidenta mediilor examenelor precedente pentru a observa evolutia.

Toate aceste functionalitati pot fi implementate drept comenzi separate in _Platform_, sau pot fi
adunate intr un singur raport in urma examenului.