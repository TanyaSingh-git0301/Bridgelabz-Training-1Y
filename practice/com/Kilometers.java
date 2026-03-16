package com;

import java.sql.SQLOutput;
import java.util.Scanner;
public class Kilometers {
    public static void main(){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the distance :- ");
        int num=s.nextInt();
        System.out.println("Distance :- "+(num * 0.621371));
    }
}
