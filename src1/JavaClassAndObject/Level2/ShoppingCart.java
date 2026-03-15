package JavaClassAndObject.Level2;

import java.util.Scanner;

public class ShoppingCart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CartItem cart = new CartItem();

        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Item Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = sc.nextInt();

        cart.addItem(name, price, quantity);

        System.out.print("Enter quantity to remove: ");
        int removeQty = sc.nextInt();

        cart.removeItem(removeQty);

        cart.displayTotalCost();

        sc.close();
    }
}