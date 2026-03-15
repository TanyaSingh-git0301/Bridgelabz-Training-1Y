package com.gla.Level1;
import java.util.Scanner;
public class AthleteRun {


        static double calculateRounds(double a, double b, double c) {
            double perimeter = a + b + c;
            double rounds = 5000 / perimeter;
            return rounds;
        }

        // Method to take input and display result
        static void findRounds() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter side 1 of triangle (in meters): ");
            double side1 = sc.nextDouble();

            System.out.print("Enter side 2 of triangle (in meters): ");
            double side2 = sc.nextDouble();

            System.out.print("Enter side 3 of triangle (in meters): ");
            double side3 = sc.nextDouble();

            double result = calculateRounds(side1, side2, side3);

            System.out.println("Number of rounds required to complete 5 km run: " + result);

            sc.close();
        }

        public static void main(String[] args) {
            findRounds();
        }
    }

