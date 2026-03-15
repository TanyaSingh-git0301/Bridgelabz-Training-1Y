package JavaConstructorsAndInstance.Level2;

public class LibraryRunner {

    public static void main(String[] args) {

        EBook ebook = new EBook(
                "978-0134685991",
                "Effective Java",
                "Joshua Bloch",
                "PDF");

        ebook.displayEBookDetails();

        ebook.setAuthor("J. Bloch");

        System.out.println("Updated Author: " + ebook.getAuthor());
    }
}