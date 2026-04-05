package Patrick.com;

import java.util.List;
import java.util.Optional;

/**
 * EnrollmentDAO Interface
 * Defines CRUD and query operations for Enrollment entity
 */
public interface EnrollmentDAO {

    // Create
    void addEnrollment(Enrollment enrollment) throws Exception;

    // Update
    void updateEnrollment(Enrollment enrollment) throws Exception;

    // Delete
    void deleteEnrollment(String enrollmentId) throws Exception;

    // Read one
    Optional<Enrollment> getEnrollmentById(String enrollmentId) throws Exception;

    // Read all
    List<Enrollment> getAllEnrollments() throws Exception;

    // Additional retrieval methods required by the PDF

    List<Enrollment> getEnrollmentsByStudent(String studentId) throws Exception;

    List<Enrollment> getEnrollmentsByCourse(String courseId) throws Exception;

    List<Enrollment> getEnrollmentsBySemesterAndYear(int semester, int year) throws Exception;
}
