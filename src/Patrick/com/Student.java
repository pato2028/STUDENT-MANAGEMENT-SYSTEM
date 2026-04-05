package Patrick.com;
    //here we import the packages which are containing the classes 

    import java.time.LocalDate ;
    import java.util.Objects ;
//create the Student class 

    public class Student {
//here we define the encapsulated attributes/variables of this class

        private String studentId;
        private String firstName;
        private String lastName;
        private LocalDate dateOfBirth;
        private String major;
        private int currentSemester;
        private int currentYear;
        private String academicStatus;
//create a constructor that assigns all the the fields declared within the parameters

        public Student(String studentId, String firstName, String lastName, LocalDate dateOfBirth, String major, int currentSemester, int currentYear, String academicStatus) {
            this.studentId = studentId;
            this.firstName = firstName;
            this.lastName = lastName;
            this.dateOfBirth = dateOfBirth;
            this.currentSemester = currentSemester;
            this.currentYear = currentYear;
            this.academicStatus = academicStatus;
        }

//getters and setters which are used to get and update values in java
        
        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public LocalDate getDateOfBirth() {
            return dateOfBirth;
        }

        public String getMajor() {
            return major;
        }

        public int getCurrentSemester() {
            return currentSemester;
        }

        public int getCurrentYear() {
            return currentYear;
        }

        public String getAcademicStatus() {
            return academicStatus;
        }
        
        public String getStudentId() {
            return studentId;
        }

        public void setStudentId(String studentId) {
            this.studentId = studentId;
        }
        public String getStatus() {
            return academicStatus;
        }
//.....other getters/setters
// this is uded to determine whether students have the same data 
        @Override
        public String toString() {
            return String.join(",", studentId, firstName, lastName,
                    dateOfBirth.toString(), major, String.valueOf(currentSemester),
                    String.valueOf(currentYear), academicStatus);
        }

        public static Student fromString(String line) {
            String[] parts = line.split(",");
            if (parts.length == 8) {
                return new Student(parts[0], parts[1], parts[2],
                        LocalDate.parse(parts[3]), parts[4], Integer.parseInt(parts[5]),
                        Integer.parseInt(parts[6]), parts[7]);
            }

            throw new IllegalArgumentException("Invalid Student data format: "
                    + line);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Student student = (Student) o;
            return Objects.equals(studentId, student.studentId);
        }

        @Override
        public int hashCode() {
            return Objects.hash(studentId);
        }
    }

    

