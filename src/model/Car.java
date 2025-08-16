package model;

import enums.CarStatus;

import java.time.Year;

public class Car {
    private Long carId;
    private String brand;
    private String modelVersion;
    private String licensePlate;
    private Integer modelYear;
    private CarStatus status;


    @Override
    public String toString() {
        return "Car{" +
                "carId=" + carId +
                ", brand='" + brand + '\'' +
                ", modelVersion='" + modelVersion + '\'' +
                ", licensePlate='" + licensePlate + '\'' +
                ", modelYear=" + modelYear +
                ", status=" + status +
                '}';
    }

    public Car(Long carId, String brand, String modelVersion, String licensePlate, Integer modelYear, CarStatus status) {
        this.carId = carId;
        this.brand = brand;
        this.modelVersion = modelVersion;
        this.licensePlate = licensePlate;
        this.modelYear = modelYear;
        this.status = status;
    }

    public Car() {
    }

    public Long getCarId() {
        return carId;
    }

    public void setCarId(Long carId) {
        this.carId = carId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModelVersion() {
        return modelVersion;
    }

    public void setModelVersion(String modelVersion) {
        this.modelVersion = modelVersion;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public Integer getModelYear() {
        return modelYear;
    }

    public void setModelYear(Integer modelYear) {
        if (modelYear < 1950 || modelYear > Year.now().getValue()+1) {
            throw new IllegalArgumentException("Invalid model year");
        }
        this.modelYear = modelYear;
    }

    public CarStatus getStatus() {
        return status;
    }

    public void setStatus(CarStatus status) {
        this.status = status;
    }
}
