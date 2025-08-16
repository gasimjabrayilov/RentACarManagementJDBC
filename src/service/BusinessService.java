package service;

import dao.BusinessDao;
import dto.CurrentlyUsedCarDto;
import dto.CustomerReturnToday;
import model.Car;
import model.Customer;

import java.time.LocalDate;
import java.util.List;


public class BusinessService {
    private final BusinessDao businessDao = new BusinessDao();

    public List<Car> getAvailableCars() {
        return businessDao.selectAvailableCars();
    }

    public List<Car>  getUnAvailableCars() {
        return businessDao.selectUnAvailableCars();
    }

    public List<CustomerReturnToday> getCustomersReturnToday() {
        return businessDao.selectCustomersReturnToday();
    }

    public List<CustomerReturnToday> getCustomersReturnDuringXDays(int days ) {
        return businessDao.selectCustomersDueInNextDays(days);
    }

    public List<Car> getAvailableCarsBetweenDates(LocalDate start, LocalDate due) {
        return businessDao.selectAvailableCarsBetween(start, due);
    }

    public List<CurrentlyUsedCarDto> getInfoCurrentlyUsedCarAndCustomer() {
        return businessDao.selectCurrentlyUsedCars();
    }
}
