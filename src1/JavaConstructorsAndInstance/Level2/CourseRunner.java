package JavaConstructorsAndInstance.Level2;

public class CourseRunner {

    public static void main(String[] args) {

        Course c1 = new Course("Java Programming", 6, 30000);
        Course c2 = new Course("Data Science", 8, 50000);

        c1.displayCourseDetails();
        c2.displayCourseDetails();

        Course.updateInstituteName("Global Tech Institute");

        System.out.println("After updating institute name:");

        c1.displayCourseDetails();
        c2.displayCourseDetails();
    }
}