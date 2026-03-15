import college.student.Student;
import college.faculty.Faculty;

public class runner {
    public static void main(String[] args) {

        Student s = new Student("Rahul", 101);
        Faculty f = new Faculty("Dr. Sharma", "Computer Science");

        s.displayStudent();
        f.displayFaculty();
    }
}
