package Patrick.com;

import java.util.List;
import java.util.Optional;

/**
 * EnrollmentService
 * Provides business logic for Enrollment operations
 */
public class EnrollmentService {

    private final EnrollmentDAO enrollmentDAO;

    public EnrollmentService(EnrollmentDAO enrollmentDAO) {
        this.enrollmentDAO = enrollmentDAO;
    }

    // Add a new enrollment
    public void addEnrollment(Enrollment enrollment) throws Exception {
        Optional<Enrollment> existing = enrollmentDAO.getEnrollmentById(enrollment.getEnrollmentId());
        if (existing.isPresent()) {
            throw new Exception("Enrollment with ID " + enrollment.getEnrollmentId() + " already exists.");
        }
        enrollmentDAO.addEnrollment(enrollment);
    }

    // Update existing enrollment
    public void updateEnrollment(Enrollment enrollment) throws Exception {
        Optional<Enrollment> existing = enrollmentDAO.getEnrollmentById(enrollment.getEnrollmentId());
        if (existing.isEmpty()) {
            throw new Exception("Enrollment with ID " + enrollment.getEnrollmentId() + " does not exist.");
        }
        enrollmentDAO.updateEnrollment(enrollment);
    }

    // Delete an enrollment
    public void deleteEnrollment(String enrollmentId) throws Exception {
        enrollmentDAO.deleteEnrollment(enrollmentId);
    }

    // Retrieve an enrollment by ID
    public Optional<Enrollment> getEnrollmentById(String enrollmentId) throws Exception {
        return enrollmentDAO.getEnrollmentById(enrollmentId);
    }

    // List all enrollments
    public List<Enrollment> getAllEnrollments() throws Exception {
        return enrollmentDAO.getAllEnrollments();
    }

    // Get enrollments by student
    public List<Enrollment> getEnrollmentsByStudent(String studentId) throws Exception {
        return enrollmentDAO.getEnrollmentsByStudent(studentId);
    }

    // Get enrollments by course
    public List<Enrollment> getEnrollmentsByCourse(String courseId) throws Exception {
        return enrollmentDAO.getEnrollmentsByCourse(courseId);
    }

    // Get enrollments by semester and year
    public List<Enrollment> getEnrollmentsBySemesterAndYear(int semester, int year) throws Exception {
        return enrollmentDAO.getEnrollmentsBySemesterAndYear(semester, year);
    }
}
