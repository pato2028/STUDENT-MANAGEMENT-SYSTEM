package Patrick.com;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * CourseAllocationDatabaseDAO
 * JDBC implementation of CourseAllocationDAO
 */
public class CourseAllocationDatabaseDAO implements CourseAllocationDAO {

    @Override
    public void addCourseAllocation(CourseAllocation allocation) throws Exception {
        String sql = "INSERT INTO course_allocations (allocation_id, tutor_id, course_id, semester, year) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, allocation.getAllocationId());
            stmt.setString(2, allocation.getTutorId());
            stmt.setString(3, allocation.getCourseId());
            stmt.setInt(4, allocation.getSemester());
            stmt.setInt(5, allocation.getYear());

            stmt.executeUpdate();
        }
    }

    @Override
    public void updateCourseAllocation(CourseAllocation allocation) throws Exception {
        String sql = "UPDATE course_allocations SET tutor_id=?, course_id=?, semester=?, year=? WHERE allocation_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, allocation.getTutorId());
            stmt.setString(2, allocation.getCourseId());
            stmt.setInt(3, allocation.getSemester());
            stmt.setInt(4, allocation.getYear());
            stmt.setString(5, allocation.getAllocationId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteCourseAllocation(String allocationId) throws Exception {
        String sql = "DELETE FROM course_allocations WHERE allocation_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, allocationId);
            stmt.executeUpdate();
        }
    }

    @Override
    public Optional<CourseAllocation> getCourseAllocationById(String allocationId) throws Exception {
        String sql = "SELECT * FROM course_allocations WHERE allocation_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, allocationId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                CourseAllocation allocation = new CourseAllocation(
                        rs.getString("allocation_id"),
                        rs.getString("tutor_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                return Optional.of(allocation);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<CourseAllocation> getAllCourseAllocations() throws Exception {
        List<CourseAllocation> allocations = new ArrayList<>();
        String sql = "SELECT * FROM course_allocations";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                CourseAllocation allocation = new CourseAllocation(
                        rs.getString("allocation_id"),
                        rs.getString("tutor_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                allocations.add(allocation);
            }
        }

        return allocations;
    }

    @Override
    public List<CourseAllocation> getAllocationsByTutor(String tutorId) throws Exception {
        List<CourseAllocation> allocations = new ArrayList<>();
        String sql = "SELECT * FROM course_allocations WHERE tutor_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tutorId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                CourseAllocation allocation = new CourseAllocation(
                        rs.getString("allocation_id"),
                        rs.getString("tutor_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                allocations.add(allocation);
            }
        }

        return allocations;
    }

    @Override
    public List<CourseAllocation> getAllocationsByCourse(String courseId) throws Exception {
        List<CourseAllocation> allocations = new ArrayList<>();
        String sql = "SELECT * FROM course_allocations WHERE course_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, courseId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                CourseAllocation allocation = new CourseAllocation(
                        rs.getString("allocation_id"),
                        rs.getString("tutor_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                allocations.add(allocation);
            }
        }

        return allocations;
    }

    @Override
    public List<CourseAllocation> getAllocationsBySemesterAndYear(int semester, int year) throws Exception {
        List<CourseAllocation> allocations = new ArrayList<>();
        String sql = "SELECT * FROM course_allocations WHERE semester=? AND year=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, semester);
            stmt.setInt(2, year);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                CourseAllocation allocation = new CourseAllocation(
                        rs.getString("allocation_id"),
                        rs.getString("tutor_id"),
                        rs.getString("course_id"),
                        rs.getInt("semester"),
                        rs.getInt("year")
                );

                allocations.add(allocation);
            }
        }

        return allocations;
    }
}
