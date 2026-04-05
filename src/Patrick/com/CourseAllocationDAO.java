package Patrick.com;

import java.util.List;
import java.util.Optional;

public interface CourseAllocationDAO {

    void addCourseAllocation(CourseAllocation allocation) throws Exception;

    void updateCourseAllocation(CourseAllocation allocation) throws Exception;

    void deleteCourseAllocation(String allocationId) throws Exception;

    Optional<CourseAllocation> getCourseAllocationById(String allocationId) throws Exception;

    List<CourseAllocation> getAllCourseAllocations() throws Exception;

    List<CourseAllocation> getAllocationsByTutor(String tutorId) throws Exception;

    List<CourseAllocation> getAllocationsByCourse(String courseId) throws Exception;

    List<CourseAllocation> getAllocationsBySemesterAndYear(int semester, int year) throws Exception;
}