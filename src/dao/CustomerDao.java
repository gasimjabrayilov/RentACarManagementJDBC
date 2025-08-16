package dao;

import config.DatabaseConnectionConfig;
import model.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDao {

    public void insert(Customer customer) {
        String sql = "insert into customer (first_name, last_name, age, phone_number, driving_license_number ) values (?,?,?,?,?)";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getLastName());
            ps.setInt(3, customer.getAge());
            ps.setString(4, customer.getPhoneNumber());
            ps.setString(5, customer.getDrivingLicenseNumber());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Customer added successfully.");
            } else {
                System.out.println("Failed to add customer.");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Customer customer, Long customerId) {
        String sql = "update customer set first_name=?, last_name=?, age=?, phone_number=?, driving_license_number=? where customer_id=?";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, customer.getFirstName());
            ps.setString(2, customer.getLastName());
            ps.setInt(3, customer.getAge());
            ps.setString(4, customer.getPhoneNumber());
            ps.setString(5, customer.getDrivingLicenseNumber());
            ps.setLong(6, customerId);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Customer updated successfully.");
            } else {
                System.out.println("Failed to update customer.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void unActivate(Long id2) {
        String sql = "update customer set is_active = false where customer_id = ?";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id2);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Customer unactivated successfully.");
            } else {
                System.out.println("Failed to unactivate customer.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Customer> selectAll() {
        List<Customer> customers = new ArrayList<>();
        String sql = "select * from customer";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql))
        {
            while (rs.next()) {
                Customer customer = new Customer(rs.getLong("customer_id"), rs.getString("first_name"),
                        rs.getString("last_name"), rs.getInt("age"),
                        rs.getString("phone_number"), rs.getString("driving_license_number"),
                        rs.getBoolean("is_active"), rs.getTimestamp("created_at").toLocalDateTime());
                customers.add(customer);            }

            return customers;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void activate(Long id) {
        String sql = "update customer set is_active = true where customer_id = ?";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Customer activated successfully.");
            } else {
                System.out.println("Failed to activate customer.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
