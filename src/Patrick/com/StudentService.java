package Patrick.com;

import java.util.List;
import java.util.Optional;

/**
 * StudentService
 * Provides business logic for Student operations
 */
public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    // Add a new student
    public void addStudent(Student student) throws Exception {
        // Example validation: check if student already exists
        Optional<Student> existing = studentDAO.getStudentById(student.getStudentId());
        if (existing.isPresent()) {
            throw new Exception("Student with ID " + student.getStudentId() + " already exists.");
        }
        studentDAO.addStudent(student);
    }

    // Update existing student
    public void updateStudent(Student student) throws Exception {
        Optional<Student> existing = studentDAO.getStudentById(student.getStudentId());
        if (existing.isEmpty()) {
            throw new Exception("Student with ID " + student.getStudentId() + " does not exist.");
        }
        studentDAO.updateStudent(student);
    }

    // Delete a student
    public void deleteStudent(String studentId) throws Exception {
        studentDAO.deleteStudent(studentId);
    }

    // Retrieve a student by ID
    public Optional<Student> getStudentById(String studentId) throws Exception {
        return studentDAO.getStudentById(studentId);
    }

    // List all students
    public List<Student> getAllStudents() throws Exception {
        return studentDAO.getAllStudents();
    }

    // Check graduation eligibility
    public boolean hasMetGraduationRequirements(String studentId) throws Exception {
        return studentDAO.hasMetGraduationRequirements(studentId);
    }

    // Count courses passed in a specific semester/year
    public int countPassedCourses(String studentId, int semester, int year) throws Exception {
        return studentDAO.countPassedCourses(studentId, semester, year);
    }
}
