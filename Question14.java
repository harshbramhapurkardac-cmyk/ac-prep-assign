package com.basic;

public class Question14 {
    public static void main(String[] args){
        System.out.println("Testing HELLO:");
        palindrome("HELLO");
        System.out.println("Testing MADAM:");
        palindrome("MADAM");
    }

    public static void palindrome(String str) {
        int n = str.length();
        int left=0, right=n-1;
        while(left < right) {
            if(str.charAt(left) != str.charAt(right)) {
                System.out.println("Not a Palindrome");
                return;
            }
            left++;
            right--;
        }
        System.out.println("Palindrome");
    }
}