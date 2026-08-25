package com.basic;
import java.util.Arrays;
import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter rowA: ");
        int rowA = sc.nextInt();
        System.out.print("Enter colA: ");
        int colA = sc.nextInt();
        System.out.print("Enter rowB: ");
        int rowB = sc.nextInt();
        System.out.print("Enter colB: ");
        int colB = sc.nextInt();
        
        int[][] A = new int[rowA][colA];
        int[][] B = new int[rowB][colB];
        
        System.out.println("Enter Values for matrix A: ");
        for (int i = 0; i < rowA; i++) {
            for (int j = 0; j < colA; j++) {
                A[i][j] = sc.nextInt();
            }
        }
        
        System.out.println("Enter Values for matrix B: "); 
        for (int i = 0; i < rowB; i++) {
            for (int j = 0; j < colB; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        int[][] result = matrixMultiplication(A, B);
        
        if (result != null) {
            System.out.println(Arrays.deepToString(result));
        }
        sc.close();
    }

    public static int[][] matrixMultiplication(int[][] A, int[][] B) {
        int rowA = A.length;
        int colA = A[0].length;
        int rowB = B.length;
        int colB = B[0].length;
        if(colA != rowB) {
            System.out.println("The matrix multiplication is not possible");
            return null;
        }
        int[][] result = new int[rowA][colB];
        for(int i=0; i<rowA; i++) {
            for(int j=0; j<colB; j++) {
                int x=0;
                for(int k=0; k<colA; k++) {
                    x += A[i][k] * B[k][j];
                }
                result[i][j] = x;
            }
        }
        return result;
    }
}