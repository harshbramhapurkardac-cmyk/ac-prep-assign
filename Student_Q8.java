package com.basic;

import java.util.Scanner;

public class Student_Q8 {
    private String name;
    private String rollno;
    private int totalMarks;
    
    Student_Q8(){
        this.name="";
        rollno="";
        totalMarks=0;
    }
    
    Student_Q8(String name,String rollno,int totalMarks){
        this.name=name;
        this.rollno=rollno;
        this.totalMarks=totalMarks;
    }
    
    public String getName() {return this.name;}
    public String getRollno() {return this.rollno;}
    public int getTotalMarks() {return this.totalMarks;}
    
    @Override
    public String toString() {
        return String.format("Name: %-15s \nRoll No: %-6s \nTotal Marks: %d",name,rollno,totalMarks);
    }
    
    public void setName(String name){
        this.name=name;
    }
    public void setRollno(String rollno) {
        this.rollno=rollno;
    }
    public void setTotalMarks(int totalMarks) {
        this.totalMarks=totalMarks;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student_Q8 st1 = new Student_Q8();
        
        System.out.print("Enter student name : ");
        st1.setName(sc.nextLine());
        System.out.println("Enter student rollno: ");
        st1.setRollno(sc.nextLine());
        System.out.println("Enter student total marks: ");
        st1.setTotalMarks(sc.nextInt());
        sc.nextLine();
        
//      System.out.println("Student's details");
//      System.out.println("Name: "+st1.getName());
//      System.out.println("Rollno: "+st1.getRollno());
//      System.out.println("Total Marks: "+st1.getTotalMarks());
        System.out.println(st1.toString());
        sc.close();
    }
}