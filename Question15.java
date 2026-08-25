package com.basic;
import java.util.HashMap;
import java.util.Map;

public class Question15 {
    public static void main(String[] args){
        countOccurances("Welcome to SunBeam");
    }

    public static void countOccurances(String str) {
//      int[] arr = new int[26];
//      for(int i=0;i<str.length();i++) {
//          char c = str.charAt(i);
//          if(Character.isLetter(c)) {
//              arr[(Character.toUpperCase(c))-'A']++;
//          }
//      }
//      for(int i=0;i<arr.length;i++) {
//          if(arr[i]==0) {
//              continue;
//          }else {
//              char c = (char)(i+'A');
//              System.out.println(c+" : "+arr[i]);
//          }
//      }

        HashMap<Character, Integer> counts = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if(Character.isLetter(c)){ // Added simple check to ignore spaces/special chars based on Q15 requirements
                c = Character.toUpperCase(c);
                counts.put(c, counts.getOrDefault(c, 0) + 1);
            }
        }
        
//      counts.forEach((character, count) -> {
//          System.out.println(character + " : " + count);
//      });
        
        for(Map.Entry<Character, Integer> entry : counts.entrySet()) {
            System.out.println(entry.getKey()+" : "+entry.getValue());
        }
    }
}