package com;

import java.util.Scanner;
public class Rectangle {
    public static void main(){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the length :- ");
        int l=s.nextInt();
        System.out.println("Enter the width :- ");
        int r=s.nextInt();
        System.out.println("Area of the perimeter :- " +(2*(l+r)));
    }
}
