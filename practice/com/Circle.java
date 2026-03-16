package com;

import java.util.Scanner;
public class Circle {
    public static void main(){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the radius :- ");
        int num=s.nextInt();
        System.out.println("Enter the height :- ");
        int num1=s.nextInt();
        System.out.println("Area of teh circle is :- "+(3.14* num*num * num1));
    }
}
