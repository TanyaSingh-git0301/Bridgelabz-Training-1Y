package com.gla.Level2;

    import java.util.Scanner;

    public class LeapYearProgram {

        public static boolean isLeapYear(int year) {

            if (year < 1582) {
                return false;
            }

            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                return true;
            }

            return false;
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter a year: ");
            int year = sc.nextInt();

            boolean result = isLeapYear(year);

            if (result)
                System.out.println("Year is a Leap Year");
            else
                System.out.println("Year is not a Leap Year");

            sc.close();
        }
    }

