package Patrick.com;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * EnrollmentDatabaseDAO
 * JDBC implementation of EnrollmentDAO
 */
public class EnrollmentDatabaseDAO implements EnrollmentDAO {

    @Override
    public void addEnrollment(Enrollment enrollment) throws Exception {
        String sql = "INSERT INTO enrollments (enrollment_id, student_id, course_id, semester, year) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, enrollment.getEnrollmentId());
            stmt.setString(2, enrollment.getStudentId());
            stmt.setString(3, enrollment.getCourseId());
            stmt.setInt(4, enrollment.getSemester());
            stmt.setInt(5, enrollment.getYear());

            stmt.executeUpdate();
        }
    }

    @Override
    public void updateEnrollment(Enrollment enrollment) throws Exception {
        String sql = "UPDATE enrollments SET student_id=?, course_id=?, semester=?, year=? WHERE enrollment_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, enrollment.getStudentId());
            stmt.setString(2, enrollment.getCourseId());
            stmt.setInt(3, enrollment.getSemester());
            stmt.setInt(4, enrollment.getYear());
            stmt.setString(5, enrollment.getEnrollmentId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteEnrollment(String enrollmentId) throws Exception {
        String sql = "DELETE FROM enrollments WHERE enrollment_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, enrollmentId);
            stmt.executeUpdate();
        }
    }

    @Override
    public Optional<Enrollment> getEnrollmentById(String enrollmentId) throws Exception {
        String sql = "SELECT * FROM enrollments WHERE enrollment_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, enrollmentId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Enrollment enrollment = new Enrollment(
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                return Optional.of(enrollment);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Enrollment> getAllEnrollments() throws Exception {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT * FROM enrollments";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Enrollment enrollment = new Enrollment(
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                enrollments.add(enrollment);
            }
        }

        return enrollments;
    }

    @Override
    public List<Enrollment> getEnrollmentsByStudent(String studentId) throws Exception {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT * FROM enrollments WHERE student_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Enrollment enrollment = new Enrollment(
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                enrollments.add(enrollment);
            }
        }

        return enrollments;
    }

    @Override
    public List<Enrollment> getEnrollmentsByCourse(String courseId) throws Exception {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT * FROM enrollments WHERE course_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, courseId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Enrollment enrollment = new Enrollment(
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                enrollments.add(enrollment);
            }
        }

        return enrollments;
    }

    @Override
    public List<Enrollment> getEnrollmentsBySemesterAndYear(int semester, int year) throws Exception {
        List<Enrollment> enrollments = new ArrayList<>();
        String sql = "SELECT * FROM enrollments WHERE semester=? AND year=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, semester);
            stmt.setInt(2, year);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Enrollment enrollment = new Enrollment(
                        rs.getString("enrollment_id"),
                        rs.getString("student_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                enrollments.add(enrollment);
            }
        }

        return enrollments;
    }
}
