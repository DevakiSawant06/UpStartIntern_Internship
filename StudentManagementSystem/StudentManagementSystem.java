import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class StudentManagementSystem {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            StudentManager manager = new StudentManager("students.txt");
            System.out.println("Student Management System");
            System.out.println("Student records are loaded from students.txt");
            runMenu(manager);
        } catch (IOException exception) {
            System.out.println("Could not load or save student data: " + exception.getMessage());
        }
    }

    private static void runMenu(StudentManager manager) {
        boolean running = true;

        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Enrol student");
            System.out.println("2. Assign grade");
            System.out.println("3. Search student");
            System.out.println("4. Generate report");
            System.out.println("5. Display all students");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    enrolStudent(manager);
                    break;
                case "2":
                    assignGrade(manager);
                    break;
                case "3":
                    searchStudent(manager);
                    break;
                case "4":
                    manager.generateReport();
                    break;
                case "5":
                    displayAllStudents(manager);
                    break;
                case "6":
                    running = false;
                    System.out.println("Exiting Student Management System.");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 6.");
            }
        }
    }

    private static void enrolStudent(StudentManager manager) {
        System.out.println("\n--- Enrol Student ---");
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter course: ");
        String course = scanner.nextLine();

        try {
            manager.enrollStudent(new Student(id, name, course));
            System.out.println("Student enrolled successfully.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Could not enrol student: " + exception.getMessage());
        } catch (IOException exception) {
            System.out.println("Could not save student record: " + exception.getMessage());
        }
    }

    private static void assignGrade(StudentManager manager) {
        System.out.println("\n--- Assign Grade ---");
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine();

        double grade;
        while (true) {
            System.out.print("Enter grade (0-100): ");
            String input = scanner.nextLine().trim();
            try {
                grade = Double.parseDouble(input);
                break;
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }

        try {
            if (manager.assignGrade(id, grade)) {
                System.out.println("Grade assigned successfully.");
            } else {
                System.out.println("Student not found.");
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid grade: " + exception.getMessage());
        } catch (IOException exception) {
            System.out.println("Could not save grade: " + exception.getMessage());
        }
    }

    private static void searchStudent(StudentManager manager) {
        System.out.println("\n--- Search Student ---");
        System.out.print("Enter student ID: ");
        String id = scanner.nextLine();

        Student student = manager.searchStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            System.out.println(student);
        }
    }

    private static void displayAllStudents(StudentManager manager) {
        List<Student> students = manager.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students are currently enrolled.");
            return;
        }

        System.out.println("\n--- All Students ---");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
