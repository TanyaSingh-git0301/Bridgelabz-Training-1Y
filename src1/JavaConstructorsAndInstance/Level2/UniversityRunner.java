package JavaConstructorsAndInstance.Level2;

public class UniversityRunner {

    public static void main(String[] args) {

        PostgraduateStudent pg = new PostgraduateStudent(
                101, "Rahul", 8.5, "Data Science");

        pg.displayPostgraduateDetails();

        pg.setCGPA(9.0);

        System.out.println("Updated CGPA: " + pg.getCGPA());
    }
}