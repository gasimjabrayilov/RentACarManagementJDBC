package dto;

import java.time.LocalDate;

public record CustomerReturnToday(
        long rentalId,
        long customerId,
        String firstName,
        String lastName,
        String phoneNumber,
        String drivingLicenseNumber,
        long carId,
        LocalDate startDate,
        LocalDate dueDate
) {}