package JavaConstructorsAndInstance.Level1;

public class LibraryBookRunner {
    public static void main(String[] args) {

        LibraryBookSystem book1 = new LibraryBookSystem(
                "Java Programming", "James Gosling", 450.0, true);

        book1.displayBook();

        book1.borrowBook();

        book1.displayBook();
    }
}