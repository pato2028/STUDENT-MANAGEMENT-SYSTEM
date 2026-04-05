package Patrick.com;
//here we import java utility library which handles objects safely in java
import java.util.Objects;
//here we create a Course class 
public class Course{
//define the encapsulated attributes of the course class 
private String courseId;
private String courseName;
private int credits; 
private String department;
// here we define a constructor to assign the calues to the attributes 
public Course(String courseId,String courseName,int credits,String department){
this.courseId=courseId;
this.courseName=courseName;
this.credits=credits;
this.department=department;

}
//here we define a getter method 

    public String getCourseName() {
        return courseName;
    }

    public int getCredits() {
        return credits;
    }

    public String getDepartment() {
        return department;
    }


public String getCourseId(){
return courseId;

}
//this is a setter method
public void setCourseId(String courseId){
this.courseId =courseId;
}
//this converts the Couse object into text TO STING METHOD
@Override
    public String toString() {

        return String.join(",",
                courseId,
                courseName,
                String.valueOf(credits),
                department
        );
    }


// CONVERTS THE TEXT BACK INTO THE Course Object
public static Course fromString(String line) {

        String[] parts = line.split(",");

        if (parts.length == 4) {

            return new Course(
                    parts[0],
                    parts[1],
                    Integer.parseInt(parts[2]),
                    parts[3]
            );
        }

        throw new IllegalArgumentException(
                "Invalid Course data format: " + line
        );
    }
// this the equals method which checks the dublication of data
@Override
    public boolean equals(Object o) {

        if (this == o)
            return true;

        if (o == null || getClass() != o.getClass())
            return false;

        Course course = (Course) o;

        return Objects.equals(courseId, course.courseId);
    }

// this is the hasscode method 
 @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}
