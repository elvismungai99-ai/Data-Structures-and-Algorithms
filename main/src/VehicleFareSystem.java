import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Vehicle{
    protected double distance;

    public Vehicle(double dist){
        distance = dist;
    }
    public double calculateFare() {
        return 0.0;
    }
}

class Taxi extends Vehicle {
    private double ratePerMile;
    private double bookingFee;

    public Taxi(double dist, double rate, double fee) {
        super(dist);
        ratePerMile = rate;
        bookingFee = fee;
    }

    @Override
    public double calculateFare() {
        return (distance * ratePerMile) + bookingFee;
    }
}

class Bus extends Vehicle {
    private double flatFare;

    public Bus(double dist, double fare) {
        super(dist);
        flatFare = fare;
    }

    @Override
    public double calculateFare() {
        return flatFare;
    }
}

// main method

public class VehicleFareSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter distance in miles");
        double userDistance = scanner.nextDouble();

        System.out.print("Enter taxi rate per mile");
        double taxiRate = scanner.nextDouble();

        System.out.print("Enter taxi booking fee");
        double taxiFare = scanner.nextDouble();

        System.out.print("Enter bus flat fare");
        double busFlatRate = scanner.nextDouble();

        Taxi myTaxi = new Taxi(userDistance, taxiRate, taxiFare);
        Bus myBus = new Bus(userDistance, busFlatRate);

        List<Vehicle> fleet = new ArrayList<>();

        fleet.add(myTaxi);
        fleet.add(myBus);

        for (Vehicle vehicle : fleet) {
            System.out.println("vahicle fare: " + vehicle.calculateFare());
        }
        scanner.close();
    }
}
