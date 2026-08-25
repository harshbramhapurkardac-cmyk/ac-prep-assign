package com.basic;

public class Question1 {
    public static void main(String[] args) {
        
        if (args.length == 0) {
            System.out.println("Please provide numbers as command-line arguments.");
            return;
        }
    
        int[] arr = new int[args.length];
        
        for(int i = 0; i < args.length; i++) {
            arr[i] = Integer.parseInt(args[i]);
        }
        
        maxInArray(arr);
    }

    public static void maxInArray(int[] arr) {
        int n = arr.length;
        if(n==1) System.out.println(arr[0]);
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        for(int i=0; i<n; i++) {
            int num = arr[i];
            if(num > max) {
                max = num;
            }
            if(num < min) {
                min = num;
            }
        }
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}