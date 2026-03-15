package JavaClassAndObject.Level1;

import java.util.Scanner;

public class ItemTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Item item1 = new Item();

        System.out.print("Enter Item Code: ");
        item1.itemCode = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Item Name: ");
        item1.itemName = sc.nextLine();

        System.out.print("Enter Item Price: ");
        item1.price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        System.out.println("\nItem Details:");
        item1.displayDetails();

        double total = item1.calculateTotalCost(quantity);

        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + total);

        sc.close();
    }
}
