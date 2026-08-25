package com.basic;
import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int num = sc.nextInt();
        fibonacci(num);
        sc.close();
    }

    public static void fibonacci(int num) {
        int first=0, second=1;
        for(int i=1; i<=num; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }
}