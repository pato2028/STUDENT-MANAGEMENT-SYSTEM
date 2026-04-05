package Patrick.com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * StudentDatabaseDAO
 * Implements StudentDAO using JDBC and MySQL database
 */
public class StudentDatabaseDAO implements StudentDAO {

    @Override
    public void addStudent(Student student) throws Exception {

        String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, student.getStudentId());
            stmt.setString(2, student.getFirstName());
            stmt.setString(3, student.getLastName());
            stmt.setDate(4, java.sql.Date.valueOf(student.getDateOfBirth()));
            stmt.setString(5, student.getMajor());
            stmt.setInt(6, student.getCurrentSemester());
            stmt.setInt(7, student.getCurrentYear());
            stmt.setString(8, student.getAcademicStatus());

            stmt.executeUpdate();
        }
    }

    @Override
    public void updateStudent(Student student) throws Exception {

        String sql = "UPDATE students SET first_name=?, last_name=?, date_of_birth=?, major=?, current_semester=?, current_year=?, academic_status=? WHERE student_id=?";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, student.getFirstName());
            stmt.setString(2, student.getLastName());
            stmt.setDate(3, java.sql.Date.valueOf(student.getDateOfBirth()));
            stmt.setString(4, student.getMajor());
            stmt.setInt(5, student.getCurrentSemester());
            stmt.setInt(6, student.getCurrentYear());
            stmt.setString(7, student.getAcademicStatus());
            stmt.setString(8, student.getStudentId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteStudent(String studentId) throws Exception {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, studentId);
            stmt.executeUpdate();
        }
    }

    @Override
    public Optional<Student> getStudentById(String studentId) throws Exception {

        String sql = "SELECT * FROM students WHERE student_id=?";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, studentId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Student student = new Student(
                    rs.getString("student_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getDate("date_of_birth").toLocalDate(),
                    rs.getString("major"),
                    rs.getInt("current_semester"),
                    rs.getInt("current_year"),
                    rs.getString("academic_status")
                );

                return Optional.of(student);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Student> getAllStudents() throws Exception {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM students";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                students.add(
                    new Student(
                        rs.getString("student_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getDate("date_of_birth").toLocalDate(),
                        rs.getString("major"),
                        rs.getInt("current_semester"),
                        rs.getInt("current_year"),
                        rs.getString("academic_status")
                    )
                );
            }
        }

        return students;
    }

    @Override
    public int countPassedCourses(String studentId, int semester, int year)
        throws Exception {

        String sql = "SELECT COUNT(*) FROM examination_results er " +
                     "JOIN enrollments e ON er.enrollment_id = e.enrollment_id " +
                     "WHERE e.student_id=? AND e.semester=? AND e.year=? " +
                     "AND er.grade IN ('A','B','C')";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, studentId);
            stmt.setInt(2, semester);
            stmt.setInt(3, year);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }

    @Override
    public boolean hasMetGraduationRequirements(String studentId)
        throws Exception {

        String sql = "SELECT COUNT(*) FROM examination_results er " +
                     "JOIN enrollments e ON er.enrollment_id = e.enrollment_id " +
                     "WHERE e.student_id=? AND er.grade IN ('A','B','C')";

        try (
            Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, studentId);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) >= 40; // Example graduation requirement
            }
        }

        return false;
    }
}
