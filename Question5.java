package com.basic;
import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        caseCount(str);
        sc.close();
    }

    public static void caseCount(String str) {
        int upperCase=0, lowerCase=0, digits=0, otherChars=0;
        for(char c : str.toCharArray()) {
            if(Character.isLowerCase(c)) {
                lowerCase++;
            } else if(Character.isUpperCase(c)) {
                upperCase++;
            } else if(Character.isDigit(c)) {
                digits++;
            } else {
                otherChars++;
            }
        }
        System.out.println("Uppercase Letters:" + upperCase);
        System.out.println("Lowercase Letters:" + lowerCase);
        System.out.println("Digit Letters:" + digits);
        System.out.println("Other Char Letters:" + otherChars);
    }
}