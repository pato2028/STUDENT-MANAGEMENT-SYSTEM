package Patrick.com;
import java.util.List;
import java.util.Optional;

public interface TutorDAO {

    // Create
    void addTutor(Tutor tutor) throws Exception;

    // Update
    void updateTutor(Tutor tutor) throws Exception;

    // Delete
    void deleteTutor(String tutorId) throws Exception;

    // Read one
    Optional<Tutor> getTutorById(String tutorId) throws Exception;

    // Read all
    List<Tutor> getAllTutors() throws Exception;

}