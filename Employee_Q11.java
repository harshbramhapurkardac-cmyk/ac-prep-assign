package com.basic;

public class Employee_Q11 {
    
    private String firstName;
    private String lastName;
    private float monthlySalary;
    
    String getFirstName() { return this.firstName;}
    String getLastName() { return this.lastName;}
    float getMonthlySalary() { return this.monthlySalary;}
    
    void setFirstName(String fName) {this.firstName=fName;}
    void setLastName(String lName) {this.lastName=lName;}
    void setMonthlySalary(float mSalary) {this.monthlySalary=mSalary;}
    
    void calculateYearlySalary() {
         System.out.println("Yearly Salary of "+this.firstName+" "+this.lastName+" is = "+this.monthlySalary*12);
    }
    
    void giveBonus(int raiseInPercentage) {
        float yearlySalary = this.monthlySalary*12;
        System.out.println("After raise of "+raiseInPercentage+" % in Yearly Salary will be "+((yearlySalary*raiseInPercentage/100)+yearlySalary));
    }
    
    @Override
    public String toString() {
        return("First Name: "+firstName+"\nLast Name: "+lastName+"\nMonthly Salary: "+monthlySalary);
    }
    
    public static void main(String[] args) {
    	Employee_Q11 emp1 = new Employee_Q11();
    	Employee_Q11 emp2 = new Employee_Q11();
        emp1.setMonthlySalary(10000);
        emp2.setMonthlySalary(15000);
        emp1.calculateYearlySalary();
        emp2.calculateYearlySalary();
        emp1.giveBonus(10);
        emp2.giveBonus(12);
    }
}