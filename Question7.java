package com.basic;
import java.util.Scanner;

public class Question7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        tables(a, b);
        sc.close();
    }

    public static void tables(int a, int b) {
        if(a<=0 || b<=0) return;
        int start = Math.min(a, b);
        int end = Math.max(a, b);
        
        for (int j = 1; j <= 10; j++) {
            for (int i = start; i <= end; i++) {
                System.out.printf("%-8d", i * j);
            }
            System.out.println();
        }
    }
}