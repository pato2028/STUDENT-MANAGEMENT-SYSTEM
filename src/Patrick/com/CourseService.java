package Patrick.com;

import java.util.List;
import java.util.Optional;

/**
 * CourseService
 * Provides business logic for Course operations
 */
public class CourseService {

    private final CourseDAO courseDAO;

    public CourseService(CourseDAO courseDAO) {
        this.courseDAO = courseDAO;
    }

    // Add a new course
    public void addCourse(Course course) throws Exception {
        Optional<Course> existing = courseDAO.getCourseById(course.getCourseId());
        if (existing.isPresent()) {
            throw new Exception("Course with ID " + course.getCourseId() + " already exists.");
        }
        courseDAO.addCourse(course);
    }

    // Update existing course
    public void updateCourse(Course course) throws Exception {
        Optional<Course> existing = courseDAO.getCourseById(course.getCourseId());
        if (existing.isEmpty()) {
            throw new Exception("Course with ID " + course.getCourseId() + " does not exist.");
        }
        courseDAO.updateCourse(course);
    }

    // Delete a course
    public void deleteCourse(String courseId) throws Exception {
        courseDAO.deleteCourse(courseId);
    }

    // Retrieve a course by ID
    public Optional<Course> getCourseById(String courseId) throws Exception {
        return courseDAO.getCourseById(courseId);
    }

    // List all courses
    public List<Course> getAllCourses() throws Exception {
        return courseDAO.getAllCourses();
    }
}
