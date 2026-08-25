package com.basic;

import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number: ");
        int num = sc.nextInt();
        
        System.out.println("\nGiven Number: " + num);
        System.out.println("Binary equivalent: " + convertBase(num, 2));
        System.out.println("Octal equivalent: " + convertBase(num, 8));
        System.out.println("Hexadecimal equivalent: " + convertBase(num, 16));
        sc.close();
    }
    
    public static String convertBase(int num, int base) {
        if(num==0) return "0";
        StringBuilder sb = new StringBuilder();
        int temp=num;
        String lookup = "0123456789ABCDEF"; 
        while(temp!=0) {
            int rem = temp%base;
            sb.append(lookup.charAt(rem));//sb.append(rem);
            temp = temp/base;
        }
        return sb.reverse().toString();
    }
}