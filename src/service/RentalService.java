package service;

import dao.CustomerDao;
import dao.RentalDao;
import model.Rental;

import java.util.List;

public class RentalService {
    private final RentalDao rentalDao = new RentalDao();

    public void addRental(Rental rental) {
        rentalDao.insert(rental);
    }

    public void updateRental(Rental updated, Long id) {
        rentalDao.update(updated, id);
    }



    public List<Rental> getAllRentals() {
        return rentalDao.selectAll();
    }
}
