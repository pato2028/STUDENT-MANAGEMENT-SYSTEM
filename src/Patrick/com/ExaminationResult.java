package Patrick.com;

import java.util.Objects;

public class ExaminationResult {

    private String resultId;
    private String enrollmentId;
    private String studentId;
    private String courseId;
    private double marks;
    private String grade;

    // CONSTRUCTOR

    public ExaminationResult(String resultId,
                             String enrollmentId,
                             String studentId,
                             String courseId,
                             double marks,
                             String grade) {

        this.resultId = resultId;
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.marks = marks;
        this.grade = grade;
    }

    // GETTERS

    public String getResultId() {
        return resultId;
    }

    public String getEnrollmentId() {
        return enrollmentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getCourseId() {
        return courseId;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        return grade;
    }
    public double getScore() {
        return marks;
    }

    // SETTER

    public void setResultId(String resultId) {
        this.resultId = resultId;
    }

    // TOSTRING

    @Override
    public String toString() {
        return String.join(",",
                resultId,
                enrollmentId,
                studentId,
                courseId,
                String.valueOf(marks),
                grade
        );
    }

    // EQUALS

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ExaminationResult)) return false;
        ExaminationResult that = (ExaminationResult) o;
        return Objects.equals(resultId, that.resultId);
    }

    // HASHCODE

    @Override
    public int hashCode() {
        return resultId.hashCode();
    }
}