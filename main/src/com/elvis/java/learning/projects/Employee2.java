package com.elvis.java.learning.projects;

public class Employee2 {
    private static double salary;
    public static final String DEPARTMENT = "Development";//DEPARTMENT is the final variable that does not change
    public static void main(String[]args){
        salary=1000;
        System.out.println(DEPARTMENT+"averageSalary:"+ salary);
    }
}
