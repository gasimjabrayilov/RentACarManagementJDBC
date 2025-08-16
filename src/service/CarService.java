package service;

import dao.CarDao;
import enums.CarStatus;
import model.Car;

import java.util.List;
import java.util.Locale;

public class CarService {
    private final CarDao carDao = new CarDao();

    public void addCar(Car car) {
        carDao.insert(car);
    }


    public void updateCar(Car updated, Long id) {
        carDao.update(updated, id);
    }

    public List<Car> getAllCars() {
        return carDao.selectAll();
    }

    public void changeStatus(Long carId, String statusText) {
        if (carId == null) throw new IllegalArgumentException("carId cannot be null");
        if (statusText == null || statusText.isBlank())
            throw new IllegalArgumentException("status cannot be empty");

        CarStatus status;
        try {
            status = CarStatus.valueOf(statusText.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(
                    "Invalid status: " + statusText + ". Allowed: ACTIVE, MAINTENANCE, RETIRED");
        }
        carDao.updateStatus(carId, status);
    }
}
