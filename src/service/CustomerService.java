package service;

import dao.CustomerDao;
import model.Car;
import model.Customer;

import java.util.List;

public class CustomerService {
    private final CustomerDao customerDao = new CustomerDao();

    public void addCustomer(Customer customer) {
        customerDao.insert(customer);
    }

    public void updateCustomer(Customer customer, Long customerId) {
        customerDao.update(customer, customerId);
    }

    public List<Customer> getAllCustomers() {
        return customerDao.selectAll();
    }

    public void unActivateCustomer(Long id2) {
        customerDao.unActivate(id2);
    }

    public void activateCustomer(Long customerId) {
        customerDao.activate(customerId);
    }
}
