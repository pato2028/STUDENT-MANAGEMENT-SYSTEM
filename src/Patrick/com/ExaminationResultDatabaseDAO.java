package Patrick.com;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * ExaminationResultDatabaseDAO
 * JDBC implementation of ExaminationResultDAO
 */
public class ExaminationResultDatabaseDAO implements ExaminationResultDAO {

    @Override
    public void addResult(ExaminationResult result) throws Exception {
        String sql = "INSERT INTO examination_results (result_id, enrollment_id, student_id, course_id, score, grade) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, result.getResultId());
            stmt.setString(2, result.getEnrollmentId());
            stmt.setString(3, result.getStudentId());
            stmt.setString(4, result.getCourseId());
            stmt.setDouble(5, result.getScore());
            stmt.setString(6, result.getGrade());

            stmt.executeUpdate();
        }
    }

    @Override
    public void updateResult(ExaminationResult result) throws Exception {
        String sql = "UPDATE examination_results SET enrollment_id=?, student_id=?, course_id=?, score=?, grade=? WHERE result_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, result.getEnrollmentId());
            stmt.setString(2, result.getStudentId());
            stmt.setString(3, result.getCourseId());
            stmt.setDouble(4, result.getScore());
            stmt.setString(5, result.getGrade());
            stmt.setString(6, result.getResultId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteResult(String resultId) throws Exception {
        String sql = "DELETE FROM examination_results WHERE result_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, resultId);
            stmt.executeUpdate();
        }
    }

    @Override
    public Optional<ExaminationResult> getResultById(String resultId) throws Exception {
        String sql = "SELECT * FROM examination_results WHERE result_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, resultId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                ExaminationResult result = new ExaminationResult(
                        rs.getString("result_id"),
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getDouble("score"),
                        rs.getString("grade")
                );

                return Optional.of(result);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<ExaminationResult> getAllResults() throws Exception {
        List<ExaminationResult> results = new ArrayList<>();
        String sql = "SELECT * FROM examination_results";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                ExaminationResult result = new ExaminationResult(
                        rs.getString("result_id"),
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getDouble("score"),
                        rs.getString("grade")
                );

                results.add(result);
            }
        }

        return results;
    }

    @Override
    public List<ExaminationResult> getResultsByStudent(String studentId) throws Exception {
        List<ExaminationResult> results = new ArrayList<>();
        String sql = "SELECT * FROM examination_results WHERE student_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ExaminationResult result = new ExaminationResult(
                        rs.getString("result_id"),
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getDouble("score"),
                        rs.getString("grade")
                );

                results.add(result);
            }
        }

        return results;
    }

    @Override
    public List<ExaminationResult> getResultsByCourse(String courseId) throws Exception {
        List<ExaminationResult> results = new ArrayList<>();
        String sql = "SELECT * FROM examination_results WHERE course_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, courseId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ExaminationResult result = new ExaminationResult(
                        rs.getString("result_id"),
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getDouble("score"),
                        rs.getString("grade")
                );

                results.add(result);
            }
        }

        return results;
    }

    @Override
    public List<ExaminationResult> getResultsByEnrollment(String enrollmentId) throws Exception {
        List<ExaminationResult> results = new ArrayList<>();
        String sql = "SELECT * FROM examination_results WHERE enrollment_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, enrollmentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                ExaminationResult result = new ExaminationResult(
                        rs.getString("result_id"),
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getDouble("score"),
                        rs.getString("grade")
                );

                results.add(result);
            }
        }

        return results;
    }
}
