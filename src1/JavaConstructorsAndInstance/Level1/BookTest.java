package JavaConstructorsAndInstance.Level1;

public class BookTest {

    public static void main(String[] args) {

        Book b1 = new Book();
        System.out.println("Book 1 Details:");
        b1.displayDetails();

        System.out.println();

        Book b2 = new Book("Java Programming", "James Gosling", 499.99);
        System.out.println("Book 2 Details:");
        b2.displayDetails();
    }
}