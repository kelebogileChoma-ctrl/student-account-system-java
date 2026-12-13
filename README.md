# Student Account Management System (Java, OOP)

A console program that reads student records from a CSV file, works out each student's credits and updated account balance using different rules for full-time and part-time students, and writes a report file for each group.

Built to practise object-oriented programming in Java: abstraction, inheritance, polymorphism, file reading and writing, and exception handling.

## How it works

1. `StudentDemo` reads `students.csv`. A line starting with `F` becomes a `FullTimeStudent`, and a line starting with `P` becomes a `PartTimeStudent`.
2. Each student calculates its own credits and new balance through the methods defined in the abstract `Student` class.
3. The program writes one report per student to `full_time.txt` or `part_time.txt`.

## OOP concepts used

| Concept | Where |
|---|---|
| Abstraction | `Student` is an abstract class that declares `calculateCredits()`, `calculateNewBalance()` and `makeReport()` |
| Inheritance | `FullTimeStudent` and `PartTimeStudent` extend `Student` and share its fields |
| Polymorphism and overriding | Each subclass overrides the three methods, and `StudentDemo` treats all students as `Student` objects |
| File input and output | `Scanner` reads the CSV, and `BufferedWriter` writes the reports |
| Exception handling | `try-with-resources` and `IOException` handling around the file operations |

## Business rules

| | Full-time | Part-time |
|---|---|---|
| Credits per module | 30 | 15 |
| Balance unchanged | Balance under R3000 and under 50 credits | Balance under R5000 and under 100 credits |
| Lower increase | 8% if balance is under R3000 and credits are 50 or more | 5% if balance is under R5000 and credits are 100 or more |
| Higher increase | 16% if balance is R3000 or more | 10% if balance is R5000 or more |

## Input format

`students.csv` has one student per line: `id,name,modulesCompleted,accountBalance`

```
F001,Clare,6,12000.75
P001,Nkosi,5,3500.50
```

The ID must start with `F` (full-time) or `P` (part-time). All the names and IDs in the sample file are made up.

## How to run

Make sure Java (JDK 17 or newer) is installed, then run these from the project folder:

```
javac -d out src/*.java
java -cp out StudentDemo
```

The reports appear as `full_time.txt` and `part_time.txt` in the same folder.

## Sample output

```
@kelebogileChoma-ctrl ➜ /workspaces/student-account-system-java (main) $ head -n 14 full_time.txt
Full-time student {
id: F001
name: Clare
credits: 180
balance: R13920.87
}

Full-time student {
id: F003
name: Mandla
credits: 120
balance: R9280.00
}

@kelebogileChoma-ctrl ➜ /workspaces/student-account-system-java (main) $
```

## Project structure

```
src/
  Student.java
  FullTimeStudent.java
  PartTimeStudent.java
  StudentDemo.java
students.csv
```

## Author

Kelebogile Choma, BSc Computer Science student at the University of the Western Cape
[LinkedIn](https://www.linkedin.com/in/kelebogile-choma-604410342)
