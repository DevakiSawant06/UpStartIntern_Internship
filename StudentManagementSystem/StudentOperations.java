import java.io.IOException;
import java.util.List;

public interface StudentOperations {
    void enrollStudent(Student student) throws IOException;

    boolean assignGrade(String studentId, double grade) throws IOException;

    Student searchStudent(String studentId);

    List<Student> getAllStudents();

    void generateReport();
}
