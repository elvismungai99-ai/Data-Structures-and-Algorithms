package com.elvis.java.learning.projects;

public class Employee {
    public String name;
    private double salary;//visible to any child class

    public Employee(String empName) {
        name = empName;
    }
        public void setSalary (double empSal){
            salary = empSal;
        }
        public void printEmp() {
            System.out.println("name:" + name);
            System.out.println("salary:" + salary);
        }
            public static void main(String[]args){
                Employee empOne= new Employee("Elvis");
                empOne.setSalary (10000);
                empOne.printEmp();
            }
        }


