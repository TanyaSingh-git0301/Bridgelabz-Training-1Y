package JavaConstructorsAndInstance.Level2;

public class ProductRunner {

    public static void main(String[] args) {

        Product p1 = new Product("Laptop", 60000);
        Product p2 = new Product("Mobile", 25000);
        Product p3 = new Product("Headphones", 3000);

        p1.displayProductDetails();
        p2.displayProductDetails();
        p3.displayProductDetails();

        Product.displayTotalProducts();
    }
}