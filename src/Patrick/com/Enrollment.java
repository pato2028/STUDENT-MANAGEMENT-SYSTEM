// ENROLLMENT CLASS

// This class represents a student enrollment in a specific course.
// Each enrollment links a student and a course for a given semester and year.

package Patrick.com;

import java.time.LocalDate;
import java.util.Objects;

public class Enrollment {

    private String enrollmentId;
    private String studentId;
    private String courseId;
    private int semester;
    private int year;
    private LocalDate enrollmentDate;

    // =========================
    // CONSTRUCTOR
    // =========================

    public Enrollment(String enrollmentId,
                      String studentId,
                      String courseId,
                      int semester,
                      int year) {

        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.semester = semester;
        this.year = year;

        // Automatically set today's date
        this.enrollmentDate = LocalDate.now();
    }

    // =========================
    // GETTER METHODS
    // =========================

    public String getEnrollmentId() {
        return enrollmentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public int getSemester() {
        return semester;
    }

    public int getYear() {
        return year;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    // =========================
    // SETTER METHODS
    // =========================

    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    // =========================
    // TOSTRING METHOD
    // =========================

    @Override
    public String toString() {
        return String.join(",",
                enrollmentId,
                studentId,
                courseId,
                String.valueOf(semester),
                String.valueOf(year),
                enrollmentDate.toString()
        );
    }

    // =========================
    // FROMSTRING METHOD
    // =========================

    public static Enrollment fromString(String line) {

        String[] parts = line.split(",");

        if (parts.length == 6) {

            Enrollment enrollment = new Enrollment(
                    parts[0],
                    parts[1],
                    parts[2],
                    Integer.parseInt(parts[3]),
                    Integer.parseInt(parts[4])
            );

            enrollment.setEnrollmentDate(
                    LocalDate.parse(parts[5])
            );

            return enrollment;
        }

        throw new IllegalArgumentException(
                "Invalid Enrollment data format: " + line
        );
    }

    // =========================
    // EQUALS METHOD
    // =========================

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (o == null || getClass() != o.getClass())
            return false;

        Enrollment that = (Enrollment) o;

        return Objects.equals(
                enrollmentId,
                that.enrollmentId
        );
    }

    // =========================
    // HASHCODE METHOD
    // =========================

    @Override
    public int hashCode() {
        return enrollmentId.hashCode();
    }
}