package com.elvis.java.learning.projects;

import java.util.Scanner;
public class StudentPerformance {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Attendance percentage");
        double attendancePercentage = scanner.nextDouble();
        System.out.println("StudentMarks");
        double StudentMarks = scanner.nextDouble();

        if (attendancePercentage < 0.75) {
            System.out.println("award grade F");
        } else if(attendancePercentage>0.75){
                if (StudentMarks > 0.90) {
                    System.out.println("award grade A");
                    if (StudentMarks >= 0.80) {
                        System.out.println("award grade B");
                        if (!(StudentMarks >= 0.70)) {
                            System.out.println("award grade C");
                            if (!(StudentMarks >= 0.60)) {
                                System.out.println("award grade D");
                                if (!(StudentMarks < 0.60)) {
                                    System.out.println("award grade F");
                                }
                            }

                        }
                    }
                }
            }
        }
    }
