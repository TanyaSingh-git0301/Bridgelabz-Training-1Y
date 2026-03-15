package com.gla.Level1;

import java.util.Scanner;
public class HandshakeProgram {

        static int calculateHandshakes(int n) {
            return (n * (n - 1)) / 2;
        }


        static void findHandshakes() {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number of students: ");
            int numberOfStudents = sc.nextInt();

            int handshakes = calculateHandshakes(numberOfStudents);

            System.out.println("Maximum number of possible handshakes is: " + handshakes);

            sc.close();
        }

        public static void main(String[] args) {
            findHandshakes();
        }
    }
