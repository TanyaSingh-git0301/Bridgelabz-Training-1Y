package JavaConstructorsAndInstance.Level1;

public class CircleTest {

    public static void main(String[] args) {

        Circle c1 = new Circle();
        System.out.println("Circle 1:");
        c1.display();

        System.out.println();

        Circle c2 = new Circle(7);
        System.out.println("Circle 2:");
        c2.display();
    }
}