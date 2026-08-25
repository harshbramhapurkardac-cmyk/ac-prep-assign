package com.basic;

public class Question12 {
    public static void main(String[] args){
        String abc = "jackma";
        String rev = reverseStringWithBuilder(abc);
        System.out.println("Original: " + abc);
        System.out.println("Reversed (Builder): " + rev);
        System.out.println("Reversed (Two Pointer): " + reverseStringTwoPointer(abc));
    }

    public static String reverseStringWithBuilder(String str) {
        StringBuilder sb = new StringBuilder();
        for(int i=str.length()-1; i>=0; i--) {
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }

    public static String reverseStringTwoPointer(String str) {
        char[] chars = str.toCharArray();
        int left=0, right=str.length()-1;
        while(left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        return new String(chars);
    }
}