import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


abstract class Employee {
    private String name;
    private int Id;

    public Employee (String name, int id) {
        this.name = name;
        this.Id = id;
    }

    public abstract double calculateSalary();
    public void displayInfo() {
        System.out.println(getName() + "(ID: " + ") - total pay: " + calculateSalary());
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return Id;
    }
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary () {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public PartTimeEmployee (String name, int id, double hourlyRate, double hoursWorked){
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary () {
        return hourlyRate * hoursWorked ;
    }
}

// MAIN METHOD



public class EmployeePayroll {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Employee> staffList = new ArrayList<>();

        while (true) {
            System.out.print("select type: 1- fulltime, 2- parttime, 0-exit");
            int type = scanner.nextInt();
            scanner.nextLine();

            if (type == 0) break;
            System.out.print("Enter Name");
            String name = scanner.nextLine();

            System.out.print("Enter Id");
            int id = scanner.nextInt();

            if (type == 1) {
                System.out.print("Enter monthly salary: ");
                double salary = scanner.nextDouble();
                double annualSalary = salary * 12;
                System.out.println("Monthly Salary : $" + salary);        // ✅ CHANGE 2: Shows monthly breakdown
                System.out.println("Annual  Salary : $" + annualSalary);
                staffList.add(new FullTimeEmployee(name, id, annualSalary));
            } else if (type == 2) {
                System.out.print("enter hourly rate");
                double rate = scanner.nextDouble();
                System.out.print("Enter Hours Worked: ");
                double hours = scanner.nextDouble();

                System.out.println("Hourly Rate  : $" + rate);
                System.out.println("Hours Worked : " + hours + " hrs");
                System.out.println("Total Pay    : $" + (rate * hours));
                staffList.add(new PartTimeEmployee(name, id, rate, hours));

            }else {
                System.out.println("invalid option: please try again");

            }
        }

        System.out.println("final payroll report");
        for (Employee emp : staffList) {
            emp.displayInfo();
        }
        scanner.close();
    }
}
