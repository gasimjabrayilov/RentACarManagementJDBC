package ui;

import model.Customer;

import java.util.Scanner;

public class CustomerConsoleUI {
    private final Scanner scanner = new Scanner(System.in);


    public Customer collectData() {
        Customer customer = new Customer();
        System.out.print("Enter first name: ");
        customer.setFirstName(scanner.nextLine());
        System.out.print("Enter last name: ");
        customer.setLastName(scanner.nextLine());
        System.out.print("Enter age: ");
        customer.setAge(scanner.nextInt());
        scanner.nextLine(); // consume newline
        System.out.print("Enter phone number: ");
        customer.setPhoneNumber(scanner.nextLine());
        System.out.print("Enter driving license number: ");
        customer.setDrivingLicenseNumber(scanner.nextLine());
        return customer;
    }
}
