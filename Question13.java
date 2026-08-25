package com.basic;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Question13 {
    public static void main(String[] args){
        ArrayList<String> xyz = new ArrayList<>(List.of("Apple", "Banana", "Mango", "Orange", "Apple", "Orange"));
        System.out.print("Duplicate strings: ");
        displayDuplicateStrings(xyz);
    }

    public static void displayDuplicateStrings(ArrayList<String> list) {
        Map<String,Integer> map = new HashMap<>();
        for(String s : list) {
            map.put(s, map.getOrDefault(s, 0)+1);
        }
        for(Map.Entry<String, Integer> entry : map.entrySet()) {
            if(entry.getValue() >= 2) {
                System.out.print(entry.getKey() + " ");
            }
        }
        System.out.println();
    }
}