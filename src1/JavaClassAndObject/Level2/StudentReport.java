package JavaClassAndObject.Level2;

import java.util.Scanner;

public class StudentReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();

        System.out.print("Enter Student Name: ");
        s1.name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        s1.rollNumber = sc.nextInt();

        System.out.print("Enter Marks: ");
        s1.marks = sc.nextInt();

        System.out.println("\nStudent Report:");
        s1.displayDetails();

        sc.close();
    }
}