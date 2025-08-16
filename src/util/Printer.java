package util;

import dto.CurrentlyUsedCarDto;
import dto.CustomerReturnToday;
import model.Car;
import model.Customer;

import java.util.List;

public class Printer {
    public void printCustomers(List<Customer> customers, String title) {
        System.out.println("===== " + title + " =====");
        System.out.printf("%-5s %-15s %-15s %-5s %-15s %-20s %-8s %-20s%n",
                "ID", "First Name", "Last Name", "Age", "Phone", "License", "Active", "Created At");
        System.out.println("---------------------------------------------------------------------------------------------------------------");

        for (Customer c : customers) {
            System.out.printf("%-5d %-15s %-15s %-5d %-15s %-20s %-8s %-20s%n",
                    c.getCustomerId(),
                    c.getFirstName(),
                    c.getLastName(),
                    c.getAge(),
                    c.getPhoneNumber(),
                    c.getDrivingLicenseNumber(),
                    c.isActive(),
                    c.getCreatedAt());
        }
        System.out.println();
    }

    public static void printCars(List<Car> cars, String title) {
        if (cars == null || cars.isEmpty()) {
            System.out.println(title + " - None found.");
            return;
        }

        System.out.println(title);
        System.out.printf("%-5s %-12s %-15s %-12s %-10s %-12s%n",
                "ID", "Brand", "Model", "Plate", "Year", "Status");
        System.out.println("-------------------------------------------------------------");

        for (Car car : cars) {
            System.out.printf("%-5d %-12s %-15s %-12s %-10s %-12s%n",
                    car.getCarId(),
                    car.getBrand(),
                    car.getModelVersion(),
                    car.getLicensePlate(),
                    car.getModelYear(),
                    car.getStatus());
        }
        System.out.println();
    }

    public static void printCustomersReturnToday(List<CustomerReturnToday> customers) {
        if (customers.isEmpty()) {
            System.out.println("No customers with returns due today.");
            return;
        }

        // Header
        System.out.printf("%-8s %-8s %-12s %-12s %-15s %-18s %-8s %-12s %-12s%n",
                "RentalID", "CustID", "FirstName", "LastName", "Phone", "LicenseNumber",
                "CarID", "StartDate", "DueDate");
        System.out.println("------------------------------------------------------------------------------------------------------------");

        // Rows
        for (CustomerReturnToday c : customers) {
            System.out.printf("%-8d %-8d %-12s %-12s %-15s %-18s %-8d %-12s %-12s%n",
                    c.rentalId(),
                    c.customerId(),
                    c.firstName(),
                    c.lastName(),
                    c.phoneNumber(),
                    c.drivingLicenseNumber(),
                    c.carId(),
                    c.startDate(),
                    c.dueDate()
            );
        }
    }

    public static void printCurrentlyUsedCars(List<CurrentlyUsedCarDto> rows) {
        if (rows.isEmpty()) {
            System.out.println("No cars are currently in use.");
            return;
        }
        System.out.printf("%-6s %-5s %-12s %-14s %-12s %-6s %-10s  %-6s %-12s %-12s %-14s %-12s %-12s%n",
                "RID","CID","Brand","Model","Plate","Year","Status","UID","First Name","Last Name",
                "Phone","Start","Due");
        System.out.println("----------------------------------------------------------------------------------------------------------------------");
        for (CurrentlyUsedCarDto r : rows) {
            System.out.printf("%-6d %-5d %-12s %-14s %-12s %-6s %-10s  %-6d %-12s %-12s %-14s %-12s %-12s%n",
                    r.rentalId(), r.carId(), r.brand(), r.modelVersion(), r.licensePlate(),
                    r.modelYear() == null ? "" : r.modelYear().toString(),
                    r.status(), r.customerId(), r.firstName(), r.lastName(),
                    r.phoneNumber(), r.startDate(), r.dueDate());
        }
    }

}
