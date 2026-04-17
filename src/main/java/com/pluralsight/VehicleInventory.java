package com.pluralsight;

import java.util.Scanner;

public class VehicleInventory {
    // makes everything in vehicle global / available to methods n such
    private static Vehicle[] vehicles = new Vehicle[20];

    private static int numVehicles = 6;

    public static void main(String[] args) {
        vehicles[0] = new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500.00f);
        vehicles[1] = new Vehicle(101122, "Toyota Camry", "Red", 60000, 11000.00f);
        vehicles[2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700.00f);
        vehicles[3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500.00f);
        vehicles[4] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500.00f);
        vehicles[5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000.00f);

        Scanner scanner = new Scanner(System.in);

        boolean isDone = false;

        while (!isDone) {
            System.out.println("What do you want to do? ");
            System.out.println(" 1 - List all vehicles");
            System.out.println(" 2 - Search by make / model");
            System.out.println(" 3 - Search by price range");
            System.out.println(" 4 - Search by color");
            System.out.println(" 5 - Add a vehicle");
            System.out.println(" 6 - Quit");

            int command = scanner.nextInt();
            scanner.nextLine();

            switch (command) {
                case 1:
                    listAllVehicles();
                    break;
                case 2:
                    findVehiclesByMakeAndModel(scanner);
                    break;
                case 3:
                    findVehiclesByPrice(scanner);
                    break;
                case 4:
                    findVehiclesByColor(scanner);
                    break;
                case 5:
                    addVehicle(scanner);
                    break;
                case 6:
                    isDone = true;
                    System.out.println("goodbye!");
                    break;
                default:
                    System.out.println("Invalid command.");
                    break;
            }
        }

    }

    public static void listAllVehicles() {
        System.out.println("Vehicle Inventory:");

        for (int i = 0; i < numVehicles; i++) {
            System.out.println(vehicles[i]);
        }
    }

    public static void findVehiclesByMakeAndModel(Scanner scanner) {

        System.out.println("Enter make and model:");
        String makeModel = scanner.nextLine();

        boolean found = false;

        for (int i = 0; i < numVehicles; i++) {
            if (vehicles[i].getMakeModel().equalsIgnoreCase(makeModel)) {
                System.out.println(vehicles[i]);
                found = true;
            }

            if (!found) {
                System.out.println("No vehicles found");
            }
        }
    }

    public static void findVehiclesByPrice(Scanner scanner) {

        System.out.println("Enter minimum price:");
        float minPrice = scanner.nextFloat();

        System.out.println("Enter maximum price:");
        float maxPrice = scanner.nextFloat();

        boolean found = false;

        for (int i = 0; i < numVehicles; i++) {
            if (vehicles[i].getPrice() >= minPrice && vehicles[i].getPrice() <= maxPrice) {
                System.out.println(vehicles[i]);
                found = true;
            }

            if (!found) {
                System.out.println("No vehicles found");
            }
        }
    }

    public static void findVehiclesByColor(Scanner scanner) {

        System.out.println("Enter Color:");
        String color = scanner.nextLine();

        boolean found = false;

        for (int i = 0; i < numVehicles; i++) {
            if (vehicles[i].getColor().equalsIgnoreCase(color)) {
                System.out.println(vehicles[i]);
                found = true;
            }

            if (!found) {
                System.out.println("No vehicles found");
            }
        }
    }

    public static void addVehicle(Scanner scanner) {
        if (numVehicles < vehicles.length) {
            System.out.println("Enter vehicle id: ");
            long id = scanner.nextLong();
            scanner.nextLine();

            System.out.println("Enter make and model: ");
            String makeModel = scanner.nextLine();

            System.out.println("Enter color: ");
            String color = scanner.nextLine();

            System.out.println("Enter odometer reading: ");
            int odometerReading = scanner.nextInt();

            System.out.println("Enter price:");
            float price = scanner.nextFloat();

            Vehicle newVehicle = new Vehicle(id, makeModel, color, odometerReading, price);

            vehicles[numVehicles] = newVehicle;
            numVehicles++;

            System.out.println("Vehicle added");
        } else {
            System.out.println("You cannot add any more vehicles.");
        }
    }

}