# Student Management System

A menu-driven Java application for enrolling students, assigning grades, searching records, and generating student reports. The application saves records in a text file so that student information is available the next time the program is run.

## Requirements

- JDK 11 or later
- Terminal / Command Prompt

Check that Java is installed:

```bash
java -version
javac -version
```

## Project files

```text
StudentManagementSystem/
├── Person.java
├── Student.java
├── StudentOperations.java
├── StudentManager.java
├── StudentManagementSystem.java
└── README.md
```

The program creates `students.txt` automatically the first time a record is saved. It is stored in the folder from which the program is run.

## Class hierarchy and design

```text
                 Person (abstract class)
                           |
                           | extends
                           v
                       Student

StudentOperations (interface)
          ^
          | implements
          |
     StudentManager
          ^
          | used by
          |
 StudentManagementSystem
       (main / driver)
```

### Class responsibilities

- **Person.java** — Abstract base class that stores shared person information, such as the student's name.
- **Student.java** — Extends `Person`. Stores the student ID, course, and optional grade. It validates grades from 0 to 100.
- **StudentOperations.java** — Interface that defines the main student-management operations: enrol, assign grade, search, list students, and generate a report.
- **StudentManager.java** — Implements `StudentOperations`. Manages the student collection, prevents duplicate IDs, calculates report statistics, and reads/writes the data file.
- **StudentManagementSystem.java** — Driver class containing `main()`. Displays the menu and accepts user input.

The design uses both an abstract base class (`Person`) and an interface (`StudentOperations`) to demonstrate object-oriented programming.

## How to compile and run

Open a terminal in the project folder.

Compile all Java source files:

```bash
javac Person.java Student.java StudentOperations.java StudentManager.java StudentManagementSystem.java
```

Run the application:

```bash
java StudentManagementSystem
```

## Menu options

1. **Enrol student** — Add a student using a unique student ID, name, and course.
2. **Assign grade** — Assign or update a grade between 0 and 100.
3. **Search student** — Find a student using their ID.
4. **Generate report** — Display all students, grades, total enrolment, number of graded students, and average grade.
5. **Display all students** — List the student records currently loaded.
6. **Exit** — Close the application.

## Data file format

Student records are stored one per line in `students.txt`, using this format:

```text
studentId|name|course|grade
```

Example:

```text
S101|Aarav Shah|Computer Engineering|88.5
S102|Mira Patel|Information Technology|
```

A blank grade means that the student has not been graded yet. The application loads this file when it starts and updates it after a student is enrolled or a grade is assigned.

To keep the text-file format simple, student IDs, names, and course names cannot contain the `|` character or line breaks.
