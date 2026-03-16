package com;

import java.util.Scanner;
public class Add {
    public static void main(){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter number 1 :- ");
        int num1=s.nextInt();
        System.out.print("Enter number 2 :- ");
        int num2=s.nextInt();
        System.out.println("Sum is :- "+(num2+num1));
    }
}
