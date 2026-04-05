
package Patrick.com;

import java.util.List;
import java.util.Optional;

/**
 * StudentDAO Interface
 * Defines CRUD operations for Student entity
 */
public interface StudentDAO {

    // Create
    void addStudent(Student student) throws Exception;

    // Update
    void updateStudent(Student student) throws Exception;

    // Delete
    void deleteStudent(String studentId) throws Exception;

    // Read one
    Optional<Student> getStudentById(String studentId) throws Exception;

    // Read all
    List<Student> getAllStudents() throws Exception;

    // Academic progression methods
    int countPassedCourses(String studentId, int semester, int year)
        throws Exception;

    boolean hasMetGraduationRequirements(String studentId)
        throws Exception;
}
