package com;

import java.util.Scanner;
public class SimpleInterest {
    public static void main(){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the rate");
        int rate=s.nextInt();
        System.out.print("Enter the time :- ");
        int time=s.nextInt();
        System.out.println("Enter the principal");
        int principal=s.nextInt();
        System.out.println((principal * rate * time) / 100);
    }
}
