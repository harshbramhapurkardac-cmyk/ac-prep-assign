package com.basic;
import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        grader();
    }

    public static void grader() {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];
        int totalMarks = 0;
        
        System.out.println("Enter marks for 5 subjects (0-20 for each subject):");
        for(int i=0; i<5; i++) {
            int input = sc.nextInt();
            if(input<0 || input>20) {
                System.out.println("Invalid input! Please enter a value between 0 and 20");
                i--;
                continue;
            }
            marks[i] = input;
            totalMarks += input; 
        }
        
        String grade;
        if(totalMarks>=90) grade="Ex";
        else if(totalMarks>=80) grade="A";
        else if(totalMarks>=70) grade="B";
        else if(totalMarks>=60) grade="C";
        else grade="F";
        
        System.out.println("\nTotal Marks: " + totalMarks + "/100");
        System.out.println("Grade: " + grade);
        
        sc.close();
    }
}