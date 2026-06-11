package com.elvis.java.learning.projects;

public class Car {
    private String model;
    private final int year;

    public Car(String Model, int year) {
        this.year = year;
    }
        public void displayInfo() {
            System.out.println("Model:" + model + ",Year:" + year);
        }
            public static void main(String[] args){
                Car car1 = new Car("Tesla Model", 2021);
                Car car2 = new Car("Bmw X2", 2022);
                car1.displayInfo();
                car2.displayInfo();
            }
        }

