package com.elvis.java.learning.projects;

import java.util.Scanner;

public class LoanApproval {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();

        System.out.print("Enter credit score: ");
        int creditScore = scanner.nextInt();

        scanner.nextLine(); // clear buffer

        System.out.print("Enter employment type (PERMANENT or CONTRACT): ");
        String employmentType = scanner.nextLine().toUpperCase();

        System.out.print("Do you have an existing loan? (yes or no): ");
        String existingLoanInput = scanner.nextLine().toLowerCase();
        boolean hasExistingLoan = existingLoanInput.equals("yes");

        int experience = 0;
        if (employmentType.equals("CONTRACT")) {
            System.out.print("Enter years of experience: ");
            experience = scanner.nextInt();
        }

        String result = "Loan Rejected";

        // Age check
        if (age >= 20 && age <= 60) {

            // PERMANENT employee rules
            if (employmentType.equals("PERMANENT")) {

                if (creditScore >= 700 && salary >= 50000) {
                    if (!hasExistingLoan) {
                        result = "Approved: Premium Loan";
                    } else {
                        result = "Approved: Standard Loan";
                    }

                } else if (creditScore >= 600 && creditScore <= 699) {
                    if (salary >= 60000) {
                        result = "Approved: Standard Loan";
                    }
                }

            }
            // CONTRACT employee rules
            else if (employmentType.equals("CONTRACT")) {

                if (experience >= 2 && salary >= 70000 && creditScore >= 720) {
                    result = "Approved: Contract Employee Loan";
                }
            }
        }

        // Final single output
        System.out.println(result);

        scanner.close();
    }
}

