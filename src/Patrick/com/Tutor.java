package Patrick.com;

import java.util.Objects;

public class Tutor {

    // Fields

    private String tutorId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String department;

    // Constructor

    public Tutor(String tutorId,
                 String firstName,
                 String lastName,
                 String email,
                 String phone,
                 String department) {

        this.tutorId = tutorId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.department = department;
    }

    // Getters

    public String getTutorId() {
        return tutorId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    // Setter example

    public void setTutorId(String tutorId) {
        this.tutorId = tutorId;
    }

    // toString

    @Override
    public String toString() {

        return String.join(",",
                tutorId,
                firstName,
                lastName,
                email,
                phone,
                department
        );
    }

    // fromString (for file/database loading)

    public static Tutor fromString(String line) {

        String[] parts = line.split(",");

        if (parts.length == 6) {

            return new Tutor(
                    parts[0],
                    parts[1],
                    parts[2],
                    parts[3],
                    parts[4],
                    parts[5]
            );
        }

        throw new IllegalArgumentException(
                "Invalid Tutor data format: " + line
        );
    }

    // equals

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (o == null || getClass() != o.getClass())
            return false;

        Tutor tutor = (Tutor) o;

        return Objects.equals(tutorId, tutor.tutorId);
    }

    // hashCode

    @Override
    public int hashCode() {
        return Objects.hash(tutorId);
    }
}