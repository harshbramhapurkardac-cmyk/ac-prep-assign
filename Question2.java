package com.basic;
import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("Factorial: " + factorial(num));
        sc.close();
    }

    public static int factorial(int num) {
        if(num==0 || num==1) return 1;
        int fact=1;
        for(int i=num; i>1; i--) {
            fact = fact * i;
        }
        return fact;
    }
}