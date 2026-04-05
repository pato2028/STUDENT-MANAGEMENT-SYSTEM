package Patrick.com;
import java.util.List;
import java.util.Optional;

/**
 * ExaminationResultDAO Interface
 * Defines CRUD and query operations for ExaminationResult entity
 */
public interface ExaminationResultDAO {

    // Create
    void addResult(ExaminationResult result) throws Exception;

    // Update
    void updateResult(ExaminationResult result) throws Exception;

    // Delete
    void deleteResult(String resultId) throws Exception;

    // Read one
    Optional<ExaminationResult> getResultById(String resultId) throws Exception;

    // Read all
    List<ExaminationResult> getAllResults() throws Exception;

    // Additional methods required by the PDF

    List<ExaminationResult> getResultsByStudent(String studentId) throws Exception;

    List<ExaminationResult> getResultsByCourse(String courseId) throws Exception;

    List<ExaminationResult> getResultsByEnrollment(String enrollmentId) throws Exception;
}