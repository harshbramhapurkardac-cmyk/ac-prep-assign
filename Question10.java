package com.basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Question10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter names (type 'x' or empty line to stop for respective methods):");
        takeNamesAndSort(sc);
        takeNamesAndSortWithArrayList(sc);
        sc.close();
    }
    
    public static void takeNamesAndSort(Scanner sc) {
        String[] names = new String[10];
        Arrays.fill(names,"");
        int count=0;
        for(int i=0; i<10; i++) {
            String name=sc.nextLine();
            if(name.equals("x")) {
                break;
            }
            names[i]=name;
            count++;
        }
        Arrays.sort(names,0,count);
        System.out.println(Arrays.toString(Arrays.copyOf(names,count)));
    }
    
    public static void takeNamesAndSortWithArrayList(Scanner sc) {
        List<String> list = new ArrayList<>();
        for(int i=0; i<10; i++) {
            if(!sc.hasNextLine()) {
                break;
            }
            String name = sc.nextLine().trim();
            if(name.isEmpty()) {
                break;
            }
            list.add(name);
        }
        Collections.sort(list);
        System.out.println(list);
    }
}