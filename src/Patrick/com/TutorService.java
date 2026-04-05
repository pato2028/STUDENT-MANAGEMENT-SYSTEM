package Patrick.com;

import java.util.List;
import java.util.Optional;

/**
 * TutorService
 * Provides business logic for Tutor operations
 */
public class TutorService {

    private final TutorDAO tutorDAO;

    public TutorService(TutorDAO tutorDAO) {
        this.tutorDAO = tutorDAO;
    }

    // Add a new tutor
    public void addTutor(Tutor tutor) throws Exception {
        Optional<Tutor> existing = tutorDAO.getTutorById(tutor.getTutorId());
        if (existing.isPresent()) {
            throw new Exception("Tutor with ID " + tutor.getTutorId() + " already exists.");
        }
        tutorDAO.addTutor(tutor);
    }

    // Update existing tutor
    public void updateTutor(Tutor tutor) throws Exception {
        Optional<Tutor> existing = tutorDAO.getTutorById(tutor.getTutorId());
        if (existing.isEmpty()) {
            throw new Exception("Tutor with ID " + tutor.getTutorId() + " does not exist.");
        }
        tutorDAO.updateTutor(tutor);
    }

    // Delete a tutor
    public void deleteTutor(String tutorId) throws Exception {
        tutorDAO.deleteTutor(tutorId);
    }

    // Retrieve a tutor by ID
    public Optional<Tutor> getTutorById(String tutorId) throws Exception {
        return tutorDAO.getTutorById(tutorId);
    }

    // List all tutors
    public List<Tutor> getAllTutors() throws Exception {
        return tutorDAO.getAllTutors();
    }
}
