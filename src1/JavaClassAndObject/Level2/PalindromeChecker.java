package JavaClassAndObject.Level2;

import java.util.Scanner;

class PalindromeChecker {

    String text;

    boolean checkPalindrome() {

        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed = reversed + text.charAt(i);
        }

        if (text.equalsIgnoreCase(reversed))
            return true;
        else
            return false;
    }

    void displayResult() {

        if (checkPalindrome())
            System.out.println("The text is a Palindrome.");
        else
            System.out.println("The text is NOT a Palindrome.");
    }
}

