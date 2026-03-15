package JavaClassAndObject.Level2;

import java.util.Scanner;

public class PalindromeTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PalindromeChecker pc = new PalindromeChecker();

        System.out.print("Enter a text: ");
        pc.text = sc.nextLine();

        pc.displayResult();

        sc.close();
    }
}