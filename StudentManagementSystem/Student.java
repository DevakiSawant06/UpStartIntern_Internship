import java.util.Locale;

public class Student extends Person {
    private final String studentId;
    private final String course;
    private Double grade;

    public Student(String studentId, String name, String course) {
        this(studentId, name, course, null);
    }

    public Student(String studentId, String name, String course, Double grade) {
        super(name);
        this.studentId = validateText(studentId, "Student ID");
        this.course = validateText(course, "Course");
        if (grade != null) {
            validateGrade(grade);
        }
        this.grade = grade;
    }

    private static String validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }

        String cleanedValue = value.trim();
        if (cleanedValue.contains("|") || cleanedValue.contains("\n") || cleanedValue.contains("\r")) {
            throw new IllegalArgumentException(fieldName + " cannot contain | or line breaks.");
        }
        return cleanedValue;
    }

    private static void validateGrade(double grade) {
        if (!Double.isFinite(grade) || grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourse() {
        return course;
    }

    public Double getGrade() {
        return grade;
    }

    public boolean hasGrade() {
        return grade != null;
    }

    public void setGrade(double grade) {
        validateGrade(grade);
        this.grade = grade;
    }

    @Override
    public String toString() {
        String gradeText = hasGrade()
                ? String.format(Locale.ROOT, "%.2f", grade)
                : "Not graded";

        return "ID: " + studentId
                + " | Name: " + getName()
                + " | Course: " + course
                + " | Grade: " + gradeText;
    }
}
