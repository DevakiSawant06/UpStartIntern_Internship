import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class StudentManager implements StudentOperations {
    private final List<Student> students = new ArrayList<>();
    private final Path dataFile;

    public StudentManager(String fileName) throws IOException {
        if (fileName == null || fileName.trim().isEmpty()) {
            throw new IllegalArgumentException("Data file name cannot be empty.");
        }
        dataFile = Path.of(fileName);
        loadFromFile();
    }

    private void loadFromFile() throws IOException {
        if (!Files.exists(dataFile)) {
            return;
        }

        List<String> lines = Files.readAllLines(dataFile, StandardCharsets.UTF_8);
        int lineNumber = 0;

        for (String line : lines) {
            lineNumber++;
            if (line.trim().isEmpty()) {
                continue;
            }

            String[] fields = line.split("\\|", -1);
            if (fields.length != 4) {
                throw new IOException("Invalid data format on line " + lineNumber + " of " + dataFile + ".");
            }

            try {
                Double grade = fields[3].trim().isEmpty()
                        ? null
                        : Double.parseDouble(fields[3].trim());

                Student student = new Student(fields[0], fields[1], fields[2], grade);

                if (searchStudent(student.getStudentId()) != null) {
                    throw new IllegalArgumentException("Duplicate student ID: " + student.getStudentId());
                }

                students.add(student);
            } catch (IllegalArgumentException exception) {
                throw new IOException("Invalid student record on line " + lineNumber
                        + ": " + exception.getMessage(), exception);
            }
        }
    }

    private void saveToFile() throws IOException {
        Path parent = dataFile.toAbsolutePath().getParent();
        if (parent != null) {
            Files.createDirectories(parent);
        }

        List<String> lines = new ArrayList<>();
        for (Student student : students) {
            String gradeText = student.hasGrade()
                    ? Double.toString(student.getGrade())
                    : "";

            lines.add(student.getStudentId() + "|"
                    + student.getName() + "|"
                    + student.getCourse() + "|"
                    + gradeText);
        }

        Files.write(dataFile, lines, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE);
    }

    @Override
    public void enrollStudent(Student student) throws IOException {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }

        if (searchStudent(student.getStudentId()) != null) {
            throw new IllegalArgumentException("A student with this ID already exists.");
        }

        students.add(student);
        try {
            saveToFile();
        } catch (IOException exception) {
            students.remove(student);
            throw exception;
        }
    }

    @Override
    public boolean assignGrade(String studentId, double grade) throws IOException {
        Student existingStudent = searchStudent(studentId);
        if (existingStudent == null) {
            return false;
        }

        Student updatedStudent = new Student(
                existingStudent.getStudentId(),
                existingStudent.getName(),
                existingStudent.getCourse(),
                grade);

        int index = students.indexOf(existingStudent);
        students.set(index, updatedStudent);

        try {
            saveToFile();
        } catch (IOException exception) {
            students.set(index, existingStudent);
            throw exception;
        }

        return true;
    }

    @Override
    public Student searchStudent(String studentId) {
        if (studentId == null) {
            return null;
        }

        String searchId = studentId.trim();
        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(searchId)) {
                return student;
            }
        }
        return null;
    }

    @Override
    public List<Student> getAllStudents() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }

    @Override
    public void generateReport() {
        System.out.println("\n================ STUDENT REPORT ================");

        if (students.isEmpty()) {
            System.out.println("No students are currently enrolled.");
            return;
        }

        System.out.printf("%-12s %-20s %-25s %-12s%n",
                "Student ID", "Name", "Course", "Grade");
        System.out.println("--------------------------------------------------------------------------");

        double totalGrades = 0;
        int gradedCount = 0;

        for (Student student : students) {
            String gradeText = student.hasGrade()
                    ? String.format(Locale.ROOT, "%.2f", student.getGrade())
                    : "Not graded";

            System.out.printf("%-12s %-20s %-25s %-12s%n",
                    student.getStudentId(),
                    student.getName(),
                    student.getCourse(),
                    gradeText);

            if (student.hasGrade()) {
                totalGrades += student.getGrade();
                gradedCount++;
            }
        }

        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Total students: " + students.size());
        System.out.println("Students graded: " + gradedCount);

        if (gradedCount > 0) {
            System.out.printf(Locale.ROOT, "Average grade: %.2f%n", totalGrades / gradedCount);
        } else {
            System.out.println("Average grade: Not available (no grades entered)");
        }
    }
}
