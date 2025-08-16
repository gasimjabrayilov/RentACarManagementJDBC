import model.Car;
import model.Customer;
import model.Rental;
import service.BusinessService;
import service.CarService;
import service.CustomerService;
import service.RentalService;
import ui.CarConsoleUI;
import ui.CustomerConsoleUI;
import ui.RentalConsoleUI;
import util.Printer;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CustomerConsoleUI customerConsoleUI = new CustomerConsoleUI();
        CustomerService customerService = new CustomerService();

        CarConsoleUI carConsoleUI = new CarConsoleUI();
        CarService carService = new CarService();

        RentalConsoleUI rentalConsoleUI = new RentalConsoleUI();
        RentalService rentalService = new RentalService();

        BusinessService businessService = new BusinessService();

        Printer printer = new Printer();

        while (true) {
            System.out.println("Rent A Car Management System");

            System.out.println("1. Customer Management");
            System.out.println("2. Car Management");
            System.out.println("3. Rental Management");
            System.out.println("4. Business Logic");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choiceManagement = sc.nextInt();
            sc.nextLine();
            switch (choiceManagement) {
                case 1:
                    boolean backToMainFromCar = false;
                    while (!backToMainFromCar) {
                        System.out.println("****** Customer Management ******");
                        System.out.println("1. Add a new customer");
                        System.out.println("2. Update customer details");
                        System.out.println("3. Get customer details");
                        System.out.println("4. Unactivate customer");
                        System.out.println("5. Activate customer");
                        System.out.println("6. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        int choice = sc.nextInt();
                        sc.nextLine();


                        switch (choice) {
                            case 1:
                                Customer customer = customerConsoleUI.collectData();
                                customerService.addCustomer(customer);
                                break;
                            case 2:
                                System.out.print("Enter customer ID to update: ");
                                Long id = readLongSafe(sc);
                                Customer updated = customerConsoleUI.collectData();
                                customerService.updateCustomer(updated, id);
                                break;
                            case 3:
                                printer.printCustomers(customerService.getAllCustomers(), "Customer Details");
                                break;
                            case 4:
                                // Unactivating customer
                                System.out.print("Enter customer ID to deactivate: ");
                                Long id2 = readLongSafe(sc);
                                customerService.unActivateCustomer(id2);
                                break;
                            case 5:
                                System.out.print("Enter customer ID to activate: ");
                                Long id3 = readLongSafe(sc);
                                customerService.activateCustomer(id3);
                                break;
                            case 6:
                                System.out.println("Returning to Main Menu...");
                                backToMainFromCar = true;
                            default:
                                System.out.println("Invalid choice");
                        }
                    }
                    break;
                case 2:
                    boolean backToMainFromCustomer = false;
                    while (!backToMainFromCustomer) {
                        System.out.println("****** Car Management ******");
                        System.out.println("1. Add a new car");
                        System.out.println("2. Update car details");
                        System.out.println("3. Get car details");
                        System.out.println("4. Change car status");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        int choice = sc.nextInt();
                        sc.nextLine();


                        switch (choice) {
                            case 1:
                                Car car = carConsoleUI.collectData();
                                carService.addCar(car);
                                break;
                            case 2:
                                System.out.print("Enter car ID to update: ");
                                Long id = readLongSafe(sc);
                                Car updated = carConsoleUI.collectData();
                                carService.updateCar(updated, id);
                                break;
                            case 3:
                                System.out.println(carService.getAllCars());
                                break;
                            case 4:
                                // Change status of car
                                System.out.print("Enter car ID to change status of: ");
                                Long id2 = readLongSafe(sc);
                                System.out.print("Enter new status (ACTIVE, MAINTENANCE, RETIRED): ");
                                String status = sc.nextLine();
                                carService.changeStatus(id2, status);
                                break;
                            case 5:
                                System.out.println("Returning to Main Menu...");
                                backToMainFromCustomer = true;
                            default:
                                System.out.println("Invalid choice");
                        }
                    }
                    break;
                case 3:
                    boolean backToMainFromRental = false;
                    while (!backToMainFromRental) {
                        System.out.println("****** Rental Management ******");
                        System.out.println("1. Add a new rental details");
                        System.out.println("2. Update rental details");
                        System.out.println("3. Get rental details");
                        System.out.println("4. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int choice = sc.nextInt();
                        sc.nextLine();


                        switch (choice) {
                            case 1:
                                Rental rental = rentalConsoleUI.collectData();
                                rentalService.addRental(rental);
                                break;
                            case 2:
                                System.out.print("Enter rental ID to update: ");
                                Long id = readLongSafe(sc);
                                Rental updated = rentalConsoleUI.collectData();
                                rentalService.updateRental(updated, id);
                                break;
                            case 3:
                                System.out.println(rentalService.getAllRentals());
                                break;

                            case 4:
                                System.out.println("Returning to Main Menu...");
                                backToMainFromRental = true;
                            default:
                                System.out.println("Invalid choice");
                        }
                    }
                    break;
                case 4:
                    boolean backToMainFromBusinessL = false;
                    while (!backToMainFromBusinessL) {
                        System.out.println("****** Business Logic ******");
                        System.out.println("1. Get available cars");
                        System.out.println("2. Get unavailable cars");
                        System.out.println("3. Show currently used cars with customers name and phone number");
                        System.out.println("4. Customers with returns due today");
                        System.out.println("5. Customers with returns during X days");
                        System.out.println("6. Checking available cars between dates (start, due)");

                        System.out.println("7. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        int choice = sc.nextInt();
                        sc.nextLine();


                        switch (choice) {
                            case 1:
                                printer.printCars(businessService.getAvailableCars(), "Available Cars");
                                break;
                            case 2:
                                printer.printCars(businessService.getUnAvailableCars(), "Unavailable Cars");
                                break;
                            case 3:
                                printer.printCurrentlyUsedCars(businessService.getInfoCurrentlyUsedCarAndCustomer());
                                break;
                            case 4:
                                printer.printCustomersReturnToday(businessService.getCustomersReturnToday());
                                break;
                            case 5:
                                System.out.print("Number of days: ");
                                int days = sc.nextInt();
                                sc.nextLine();
                                printer.printCustomersReturnToday(businessService.getCustomersReturnDuringXDays(days));
                                break;
                            case 6:
                                LocalDate start = readLocalDate(sc, "Enter start date (YYYY-MM-DD): ");
                                LocalDate due   = readLocalDate(sc, "Enter due date   (YYYY-MM-DD): ");

                                if (due.isBefore(start)) {
                                    System.out.println("Due date must be on/after start date.");
                                    break;
                                }

                                List<Car> cars = businessService.getAvailableCarsBetweenDates(start, due);
                                printer.printCars(cars, "Available cars between those dates");
                            case 7:
                                System.out.println("Returning to Main Menu...");
                                backToMainFromBusinessL = true;  // break inner loop
                            default:
                                System.out.println("Invalid choice");
                        }
                    }
                    break;
                case 5:
                    System.out.println("GoodBye!");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }

    }

    private static long readLongSafe(Scanner sc) {
        while (true) {
            try {
                long val = sc.nextLong();
                sc.nextLine();
                return val;
            } catch (InputMismatchException e) {
                sc.nextLine();
                System.out.println("Please enter a valid ID: ");
            }
        }
    }

    private static LocalDate readLocalDate(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return LocalDate.parse(s); // expects YYYY-MM-DD
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use YYYY-MM-DD.");
            }
        }
    }
}