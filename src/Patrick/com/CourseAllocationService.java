package Patrick.com;

import java.util.List;
import java.util.Optional;

/**
 * CourseAllocationService
 * Provides business logic for CourseAllocation operations
 */
public class CourseAllocationService {

    private final CourseAllocationDAO allocationDAO;

    public CourseAllocationService(CourseAllocationDAO allocationDAO) {
        this.allocationDAO = allocationDAO;
    }

    // Add a new course allocation
    public void addCourseAllocation(CourseAllocation allocation) throws Exception {
        Optional<CourseAllocation> existing = allocationDAO.getCourseAllocationById(allocation.getAllocationId());
        if (existing.isPresent()) {
            throw new Exception("Allocation with ID " + allocation.getAllocationId() + " already exists.");
        }
        allocationDAO.addCourseAllocation(allocation);
    }

    // Update existing allocation
    public void updateCourseAllocation(CourseAllocation allocation) throws Exception {
        Optional<CourseAllocation> existing = allocationDAO.getCourseAllocationById(allocation.getAllocationId());
        if (existing.isEmpty()) {
            throw new Exception("Allocation with ID " + allocation.getAllocationId() + " does not exist.");
        }
        allocationDAO.updateCourseAllocation(allocation);
    }

    // Delete an allocation
    public void deleteCourseAllocation(String allocationId) throws Exception {
        allocationDAO.deleteCourseAllocation(allocationId);
    }

    // Retrieve an allocation by ID
    public Optional<CourseAllocation> getCourseAllocationById(String allocationId) throws Exception {
        return allocationDAO.getCourseAllocationById(allocationId);
    }

    // List all allocations
    public List<CourseAllocation> getAllCourseAllocations() throws Exception {
        return allocationDAO.getAllCourseAllocations();
    }

    // Get allocations by tutor
    public List<CourseAllocation> getAllocationsByTutor(String tutorId) throws Exception {
        return allocationDAO.getAllocationsByTutor(tutorId);
    }

    // Get allocations by course
    public List<CourseAllocation> getAllocationsByCourse(String courseId) throws Exception {
        return allocationDAO.getAllocationsByCourse(courseId);
    }

    // Get allocations by semester and year
    public List<CourseAllocation> getAllocationsBySemesterAndYear(int semester, int year) throws Exception {
        return allocationDAO.getAllocationsBySemesterAndYear(semester, year);
    }
}
