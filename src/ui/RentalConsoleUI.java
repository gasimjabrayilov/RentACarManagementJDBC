package ui;

import model.Rental;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class RentalConsoleUI {
    private final Scanner scanner = new Scanner(System.in);

    public Rental collectData() {
        Rental rental = new Rental();

        System.out.print("Enter car ID: ");
        rental.setCarId(Long.parseLong(scanner.nextLine().trim()));

        System.out.print("Enter customer ID: ");
        rental.setCustomerId(Long.parseLong(scanner.nextLine().trim()));

        rental.setStartDate(readLocalDate("Enter start date (YYYY-MM-DD): "));
        rental.setDueDate(readLocalDate("Enter due date (YYYY-MM-DD): "));

        // optional return date
        LocalDate ret = readOptionalLocalDate("Enter return date (YYYY-MM-DD) (optional): ");
        rental.setReturnDate(ret);

        // basic validation: due >= start
        if (rental.getDueDate().isBefore(rental.getStartDate())) {
            throw new IllegalArgumentException("Due date must be on/after start date.");
        }
        // if provided, return >= start
        if (rental.getReturnDate() != null && rental.getReturnDate().isBefore(rental.getStartDate())) {
            throw new IllegalArgumentException("Return date cannot be before start date.");
        }

        return rental;
    }

    private LocalDate readLocalDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            try {
                return LocalDate.parse(s); // expects YYYY-MM-DD
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use YYYY-MM-DD.");
            }
        }
    }

    private LocalDate readOptionalLocalDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if (s.isEmpty()) return null;           // <-- key fix
            try {
                return LocalDate.parse(s);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Use YYYY-MM-DD or leave blank.");
            }
        }
    }
}
