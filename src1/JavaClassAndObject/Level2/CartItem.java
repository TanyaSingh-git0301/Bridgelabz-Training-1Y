package JavaClassAndObject.Level2;

import java.util.Scanner;

class CartItem {

    String itemName;
    double price;
    int quantity;

    void addItem(String name, double p, int q) {
        itemName = name;
        price = p;
        quantity += q;
        System.out.println("Item added to cart.");
    }

    void removeItem(int q) {
        if (q <= quantity) {
            quantity -= q;
            System.out.println(q + " item(s) removed from cart.");
        } else {
            System.out.println("Cannot remove more than available quantity.");
        }
    }

    void displayTotalCost() {
        double total = price * quantity;

        System.out.println("\n--- Cart Details ---");
        System.out.println("Item Name: " + itemName);
        System.out.println("Price per Item: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + total);
    }
}

