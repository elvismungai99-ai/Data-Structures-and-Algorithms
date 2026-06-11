package com.elvis.java.learning.projects;

import java.util.Scanner;
public class Distance {
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Distance covered in (kms):");
        double distance=scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter time of day(day/night):");
        String time=scanner.nextLine();
        System.out.println("Customer in premium?(yes/no):");
        String premiumInput= scanner.nextLine();
        if(distance <=0) {
            System.out.println("invalid");
        }else {
        double baseFare=100;
        double distanceCharge=distance*40;
        double totalFare=baseFare+distanceCharge;
        System.out.println("baseFare:"+baseFare);
        System.out.println("distanceCharge:"+distanceCharge);

                if("night".equalsIgnoreCase(time)) {
                    double nightSurcharge=totalFare*0.2;
                    totalFare+=nightSurcharge;
                    System.out.println("nightSurcharge:"+nightSurcharge);
                }else if("day".equalsIgnoreCase(time)){
                    System.out.println("invalid time");
                    if(premiumInput.equalsIgnoreCase("yes")){
                        double discount=totalFare*0.10;
                        totalFare-=discount;
                        System.out.println("discount: "+discount);
                        System.out.println("FinalFare:"+totalFare);
                    }
                    System.out.println("FinalFare: "+ totalFare);

                }

            }
        scanner.close();
        }

    }
