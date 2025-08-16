package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Rental {
    private Long rentalId;
    private Long carId;
    private Long customerId;
    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private LocalDateTime createdAt;

    public Rental() {
    }

    public Rental(Long rentalId, Long carId, Long customerId, LocalDate startDate,
                  LocalDate dueDate, LocalDate returnDate, LocalDateTime createdAt) {
        this.rentalId = rentalId;
        this.carId = carId;
        this.customerId = customerId;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.createdAt = createdAt;
        validateDates();
    }

    public Rental(Long carId, Long customerId, LocalDate startDate, LocalDate dueDate) {
        this(null, carId, customerId, startDate, dueDate, null, null);
    }

    private void validateDates() {
        if (startDate == null || dueDate == null) {
            throw new IllegalArgumentException("startDate and dueDate must not be null");
        }
        if (dueDate.isBefore(startDate)) {
            throw new IllegalArgumentException("dueDate must be on/after startDate");
        }
        if (returnDate != null && returnDate.isBefore(startDate)) {
            throw new IllegalArgumentException("returnDate cannot be before startDate");
        }
    }

    public Long getRentalId() {
        return rentalId;
    }

    public void setRentalId(Long rentalId) {
        this.rentalId = rentalId;
    }

    public Long getCarId() {
        return carId;
    }

    public void setCarId(Long carId) {
        this.carId = carId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Rental{" +
                "rentalId=" + rentalId +
                ", carId=" + carId +
                ", customerId=" + customerId +
                ", startDate=" + startDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                ", createdAt=" + createdAt +
                '}';
    }
}
