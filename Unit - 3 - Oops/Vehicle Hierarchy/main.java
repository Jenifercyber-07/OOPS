import java.io.*;
import java.util.*;

class Vehicle {
    String owner;
    String regNumber;
    int year;

    Vehicle(String owner, String regNumber, int year) {
        this.owner = owner;
        this.regNumber = regNumber;
        this.year = year;
    }

    public void displayVehicleInfo() {
        System.out.println("Vehicle Details:");
        System.out.println("Owner: " + owner);
        System.out.println("Registration Number: " + regNumber);
        System.out.println("Year: " + year);
    }
}

class Car extends Vehicle {
    int numberOfDoors;

    Car(String owner, String regNumber, int year, int numberOfDoors) {
        super(owner, regNumber, year);
        this.numberOfDoors = numberOfDoors;
    }

    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Vehicle Type: Car");
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

class Bike extends Vehicle {
    boolean hasGear;

    Bike(String owner, String regNumber, int year, boolean hasGear) {
        super(owner, regNumber, year);
        this.hasGear = hasGear;
    }

    public void displayVehicleInfo() {
        super.displayVehicleInfo();
        System.out.println("Vehicle Type: Bike");
        System.out.println("Has Gear: " + hasGear);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter vehicle type (Car/Bike):");
        String type = s.nextLine();

        System.out.println("Enter owner name:");
        String owner = s.nextLine();

        System.out.println("Enter registration number:");
        String reg = s.nextLine();

        System.out.println("Enter manufacturing year:");
        int year = s.nextInt();

        Vehicle vehicle = null;

        if (type.equals("Car")) {
            System.out.println("Enter number of doors:");
            int doors = s.nextInt();
            vehicle = new Car(owner, reg, year, doors);
        }
        else if (type.equals("Bike")) {
            System.out.println("Does it have gear? (true/false):");
            boolean gear = s.nextBoolean();
            vehicle = new Bike(owner, reg, year, gear);
        }
        else {
            System.out.println("Invalid vehicle type.");
        }

        System.out.println();
        if(vehicle != null) {
            vehicle.displayVehicleInfo();
        }
    }
}