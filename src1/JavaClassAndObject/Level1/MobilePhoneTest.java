package JavaClassAndObject.Level1;

import java.util.Scanner;

public class MobilePhoneTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MobilePhone phone1 = new MobilePhone();

        System.out.print("Enter Phone Brand: ");
        phone1.brand = sc.nextLine();

        System.out.print("Enter Phone Model: ");
        phone1.model = sc.nextLine();

        System.out.print("Enter Phone Price: ");
        phone1.price = sc.nextDouble();

        System.out.println("\nMobile Phone Details:");
        phone1.displayDetails();

        sc.close();
    }
}