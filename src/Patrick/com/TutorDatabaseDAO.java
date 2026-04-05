package Patrick.com;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * TutorDatabaseDAO
 * JDBC implementation of TutorDAO
 */
public class TutorDatabaseDAO implements TutorDAO {

    @Override
    public void addTutor(Tutor tutor) throws Exception {
        String sql = "INSERT INTO tutors (tutor_id, first_name, last_name, email, phone) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tutor.getTutorId());
            stmt.setString(2, tutor.getFirstName());
            stmt.setString(3, tutor.getLastName());
            stmt.setString(4, tutor.getEmail());
            stmt.setString(5, tutor.getPhone());

            stmt.executeUpdate();
        }
    }

    @Override
    public void updateTutor(Tutor tutor) throws Exception {
        String sql = "UPDATE tutors SET first_name=?, last_name=?, email=?, phone=? WHERE tutor_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tutor.getFirstName());
            stmt.setString(2, tutor.getLastName());
            stmt.setString(3, tutor.getEmail());
            stmt.setString(4, tutor.getPhone());
            stmt.setString(5, tutor.getTutorId());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteTutor(String tutorId) throws Exception {
        String sql = "DELETE FROM tutors WHERE tutor_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tutorId);
            stmt.executeUpdate();
        }
    }

    @Override
    public Optional<Tutor> getTutorById(String tutorId) throws Exception {
        String sql = "SELECT * FROM tutors WHERE tutor_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tutorId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Tutor tutor = new Tutor(
                        rs.getString("tutor_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("department")
                );

                return Optional.of(tutor);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Tutor> getAllTutors() throws Exception {
        List<Tutor> tutors = new ArrayList<>();
        String sql = "SELECT * FROM tutors";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Tutor tutor = new Tutor(
                        rs.getString("tutor_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("department")
                   
                );

                tutors.add(tutor);
            }
        }

        return tutors;
    }
}
