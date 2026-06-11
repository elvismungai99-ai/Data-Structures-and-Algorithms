package com.elvis.java.learning.projects;

import java.util.Scanner;
public class LoanEmployee {
    public static void main(String[] args) {
        String loanType = "";
        Scanner scanner = new Scanner(System.in);
        System.out.println("age");
        int Age = scanner.nextInt();
        if (Age < 20 || Age > 60) {
            System.out.println("age not eligible: " + Age);
            return;
        }
        System.out.println("EmployeeSalary");
        double employeeSalary = scanner.nextDouble();
        System.out.println("CreditScore");
        int creditScore = scanner.nextInt();
        System.out.println("EmploymentType.equals(PERMANENT or CONTRACT):");
        scanner.nextLine();
        String EmploymentType = scanner.nextLine();
        System.out.println("ExistingLoan (yes or no):");
        String existingInput = scanner.nextLine();
        boolean existingLoan = existingInput.equalsIgnoreCase("yes");
        System.out.println("enter years of Experience");
        int experience = scanner.nextInt();
        if (experience <= 2) {
            System.out.println("out of experience");
            return;
        }
            if (EmploymentType.equalsIgnoreCase("PERMANENT")) {
                    if (employeeSalary >= 50000) {
                        if (creditScore >= 700) {
                            if (existingLoan) {
                                System.out.println("reject loan");
                            } else {
                                System.out.println("approve loan");
                            }
                        } else {
                            System.out.println("reject creditScore");
                        }
                    } else {
                        System.out.println("employeeSalary");
                    }
                } else if (EmploymentType.equalsIgnoreCase("CONTRACT")) {
                    if (employeeSalary >= 70000) {
                        System.out.println("approve employeeSalary");
                        if (creditScore >= 720) {
                            System.out.println("approve creditScore");
                        }
                    } else {
                        System.out.println("reject employeeSalary");
                    }

                }else{
                    System.out.println("invalid employment type");
                }

        }
    }

