package ui;

import model.Car;

public class CarConsoleUI {
    public Car collectData() {
        Car car = new Car();
        System.out.print("Enter brand: ");
        car.setBrand(System.console().readLine());
        System.out.print("Enter model version: ");
        car.setModelVersion(System.console().readLine());
        System.out.print("Enter license plate: ");
        car.setLicensePlate(System.console().readLine());
        System.out.print("Enter model year: ");
        car.setModelYear(Integer.parseInt(System.console().readLine()));
        return car;
    }
}
