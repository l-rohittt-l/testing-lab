/**
 * Day 11 - Serializable class
 * Implements Serializable to allow object persistence
 */
import java.io.Serializable;

public class Student implements Serializable {

    // serialVersionUID for version control during deserialization
    private static final long serialVersionUID = 1L;

    private String name;
    private int    rollNumber;
    private double gpa;
    private transient String password;  // 'transient' – will NOT be serialized

    public Student(String name, int rollNumber, double gpa, String password) {
        this.name       = name;
        this.rollNumber = rollNumber;
        this.gpa        = gpa;
        this.password   = password;
    }

    @Override
    public String toString() {
        return "Student[name=" + name + ", roll=" + rollNumber +
               ", gpa=" + gpa + ", password=" + password + "]";
    }
}
