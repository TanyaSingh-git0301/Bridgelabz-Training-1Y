package com;

import java.util.Scanner;
public class Fahrenheit {
    public static void main(){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the temperature :- ");
        int num=s.nextInt();
        System.out.println("Temperature is :- "+((num * 9/5) + 32.));
    }
}
