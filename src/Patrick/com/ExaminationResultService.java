package Patrick.com;

import java.util.List;
import java.util.Optional;

/**
 * ExaminationResultService
 * Provides business logic for ExaminationResult operations
 */
public class ExaminationResultService {

    private final ExaminationResultDAO resultDAO;

    public ExaminationResultService(ExaminationResultDAO resultDAO) {
        this.resultDAO = resultDAO;
    }

    // Add a new examination result
    public void addResult(ExaminationResult result) throws Exception {
        Optional<ExaminationResult> existing = resultDAO.getResultById(result.getResultId());
        if (existing.isPresent()) {
            throw new Exception("Result with ID " + result.getResultId() + " already exists.");
        }
        resultDAO.addResult(result);
    }

    // Update existing result
    public void updateResult(ExaminationResult result) throws Exception {
        Optional<ExaminationResult> existing = resultDAO.getResultById(result.getResultId());
        if (existing.isEmpty()) {
            throw new Exception("Result with ID " + result.getResultId() + " does not exist.");
        }
        resultDAO.updateResult(result);
    }

    // Delete a result
    public void deleteResult(String resultId) throws Exception {
        resultDAO.deleteResult(resultId);
    }

    // Retrieve a result by ID
    public Optional<ExaminationResult> getResultById(String resultId) throws Exception {
        return resultDAO.getResultById(resultId);
    }

    // List all results
    public List<ExaminationResult> getAllResults() throws Exception {
        return resultDAO.getAllResults();
    }

    // Retrieve results by student
    public List<ExaminationResult> getResultsByStudent(String studentId) throws Exception {
        return resultDAO.getResultsByStudent(studentId);
    }

    // Retrieve results by course
    public List<ExaminationResult> getResultsByCourse(String courseId) throws Exception {
        return resultDAO.getResultsByCourse(courseId);
    }

    // Retrieve results by enrollment
    public List<ExaminationResult> getResultsByEnrollment(String enrollmentId) throws Exception {
        return resultDAO.getResultsByEnrollment(enrollmentId);
    }
}
