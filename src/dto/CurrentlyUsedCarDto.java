package dto;

import enums.CarStatus;
import java.time.LocalDate;

public record CurrentlyUsedCarDto(
        long   rentalId,
        long   carId,
        String brand,
        String modelVersion,
        String licensePlate,
        Integer modelYear,
        CarStatus status,
        long   customerId,
        String firstName,
        String lastName,
        String phoneNumber,
        LocalDate startDate,
        LocalDate dueDate
) {}
