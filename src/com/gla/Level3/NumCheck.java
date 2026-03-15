package com.gla.Level3;

import java.util.Scanner;
public class NumCheck {

        public static int countDigits(int number) {
            int count = 0;

            while (number != 0) {
                count++;
                number /= 10;
            }

            return count;
        }

        public static int[] getDigitsArray(int number) {

            int count = countDigits(number);
            int[] digits = new int[count];

            for (int i = count - 1; i >= 0; i--) {
                digits[i] = number % 10;
                number /= 10;
            }

            return digits;
        }

        public static int[] reverseArray(int[] digits) {

            int[] reversed = new int[digits.length];

            for (int i = 0; i < digits.length; i++) {
                reversed[i] = digits[digits.length - 1 - i];
            }

            return reversed;
        }

        public static boolean compareArrays(int[] arr1, int[] arr2) {

            if (arr1.length != arr2.length)
                return false;

            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i])
                    return false;
            }

            return true;
        }

        public static boolean isPalindrome(int[] digits) {

            int[] reversed = reverseArray(digits);
            return compareArrays(digits, reversed);
        }

        public static boolean isDuckNumber(int[] digits) {

            for (int d : digits) {
                if (d == 0)
                    return true;
            }

            return false;
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a number: ");
            int number = sc.nextInt();

            int digitCount = countDigits(number);
            int[] digits = getDigitsArray(number);

            System.out.println("Number of digits: " + digitCount);

            System.out.print("Digits: ");
            for (int d : digits)
                System.out.print(d + " ");

            System.out.println("\nPalindrome Number: " + isPalindrome(digits));
            System.out.println("Duck Number: " + isDuckNumber(digits));

            sc.close();
        }
    }

