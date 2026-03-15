package com.gla.Level1;
import java.util.Scanner;
public class SimpleInterest {


        static double calculateSI(double p, double r, double t) {
            return (p * r * t) / 100;
        }


        static void findSimpleInterest() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Principal: ");
            double principal = sc.nextDouble();

            System.out.print("Enter Rate: ");
            double rate = sc.nextDouble();

            System.out.print("Enter Time: ");
            double time = sc.nextDouble();

            double si = calculateSI(principal, rate, time);

            System.out.println("The Simple Interest is " + si +
                    " for Principal " + principal +
                    ", Rate of Interest " + rate +
                    " and Time " + time);

            sc.close();
        }

        public static void main(String[] args) {
            findSimpleInterest();
        }
    }
