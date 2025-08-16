package dao;

import config.DatabaseConnectionConfig;
import dto.CurrentlyUsedCarDto;
import dto.CustomerReturnToday;
import enums.CarStatus;
import model.Car;
import model.Customer;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BusinessDao {

    public List<Car> selectAvailableCars() {
        final String sql = """
        SELECT c.car_id, c.brand, c.model_version, c.license_plate, c.model_year, c.status
        FROM car c
        LEFT JOIN rental r ON r.car_id = c.car_id AND r.return_date IS NULL
        WHERE c.status ILIKE 'ACTIVE'
          AND r.car_id IS NULL
        ORDER BY c.brand, c.model_version
        """;

        List<Car> cars = new ArrayList<>();

        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String statusStr = rs.getString("status");
                CarStatus status = (statusStr == null) ? null
                        : CarStatus.valueOf(statusStr.toUpperCase(Locale.ROOT));

                Car car = new Car(
                        rs.getLong("car_id"),
                        rs.getString("brand"),
                        rs.getString("model_version"),
                        rs.getString("license_plate"),
                        (Integer) rs.getObject("model_year"),
                        status
                );
                cars.add(car);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error selecting available cars", e);
        }

        return cars;
    }

    public List<Car> selectUnAvailableCars() {
        final String sql = """
                SELECT c.*
                FROM car c
                WHERE EXISTS (
                  SELECT 1 FROM rental r
                  WHERE r.car_id = c.car_id AND r.return_date IS NULL
                );
        """;

        List<Car> cars = new ArrayList<>();

        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String statusStr = rs.getString("status");
                CarStatus status = (statusStr == null) ? null
                        : CarStatus.valueOf(statusStr.toUpperCase(Locale.ROOT));

                Car car = new Car(
                        rs.getLong("car_id"),
                        rs.getString("brand"),
                        rs.getString("model_version"),
                        rs.getString("license_plate"),
                        (Integer) rs.getObject("model_year"),
                        status
                );
                cars.add(car);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error selecting available cars", e);
        }

        return cars;
    }

    public List<CustomerReturnToday> selectCustomersReturnToday() {
        final String sql = """
        SELECT r.rental_id,
               cu.customer_id, cu.first_name, cu.last_name, cu.phone_number, cu.driving_license_number,
               r.car_id, r.start_date, r.due_date
        FROM rental r
        JOIN customer cu ON cu.customer_id = r.customer_id
        WHERE r.return_date IS NULL
          AND r.due_date = CURRENT_DATE
        ORDER BY cu.last_name, cu.first_name
        """;

        List<CustomerReturnToday> list = new ArrayList<>();

        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                CustomerReturnToday row = new CustomerReturnToday(
                        rs.getLong("rental_id"),
                        rs.getLong("customer_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("phone_number"),
                        rs.getString("driving_license_number"),
                        rs.getLong("car_id"),
                        rs.getObject("start_date", java.time.LocalDate.class), // JDBC 4.2
                        rs.getObject("due_date",   java.time.LocalDate.class)
                );
                list.add(row);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error selecting customers with returns due today", e);
        }
        return list;
    }

    public List<CustomerReturnToday> selectCustomersDueInNextDays(int days) {
        final String sql = """
        SELECT r.rental_id,
               cu.customer_id, cu.first_name, cu.last_name, cu.phone_number, cu.driving_license_number,
               r.car_id, r.start_date, r.due_date
        FROM rental r
        JOIN customer cu ON cu.customer_id = r.customer_id
        WHERE r.return_date IS NULL
          AND r.due_date BETWEEN CURRENT_DATE AND CURRENT_DATE + (? * INTERVAL '1 day')
        ORDER BY cu.last_name, cu.first_name
        """;

        List<CustomerReturnToday> list = new ArrayList<>();
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, days);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new CustomerReturnToday(
                            rs.getLong("rental_id"),
                            rs.getLong("customer_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getString("phone_number"),
                            rs.getString("driving_license_number"),
                            rs.getLong("car_id"),
                            rs.getObject("start_date", java.time.LocalDate.class),
                            rs.getObject("due_date", java.time.LocalDate.class)
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error selecting customers due in next " + days + " days", e);
        }
        return list;
    }

    public List<Car> selectAvailableCarsBetween(LocalDate startDate, LocalDate dueDate) {
        final String sql = """
        SELECT c.*
        FROM car c
        WHERE NOT EXISTS (
            SELECT 1
            FROM rental r
            WHERE r.car_id = c.car_id
              AND (r.start_date <= ? AND (r.return_date >= ?))
        )
        """;
//        r.return_date IS NULL OR

        List<Car> cars = new ArrayList<>();

        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setObject(1, dueDate);   // ? = due_date
            ps.setObject(2, startDate); // ? = start_date

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String statusStr = rs.getString("status");
                    CarStatus status = (statusStr == null) ? null
                            : CarStatus.valueOf(statusStr.toUpperCase(Locale.ROOT));

                    Car car = new Car(
                            rs.getLong("car_id"),
                            rs.getString("brand"),
                            rs.getString("model_version"),
                            rs.getString("license_plate"),
                            (Integer) rs.getObject("model_year"),
                            status
                    );
                    cars.add(car);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error selecting available cars", e);
        }
        return cars;
    }

    public List<CurrentlyUsedCarDto> selectCurrentlyUsedCars() {
        final String sql = """
        SELECT r.rental_id,
               c.car_id, c.brand, c.model_version, c.license_plate, c.model_year, c.status,
               cu.customer_id, cu.first_name, cu.last_name, cu.phone_number,
               r.start_date, r.due_date
        FROM rental r
        JOIN car c      ON c.car_id = r.car_id
        JOIN customer cu ON cu.customer_id = r.customer_id
        WHERE r.return_date IS NULL
        ORDER BY r.start_date, c.brand, c.model_version
        """;

        List<CurrentlyUsedCarDto> list = new ArrayList<>();

        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                CurrentlyUsedCarDto row = new CurrentlyUsedCarDto(
                        rs.getLong("rental_id"),
                        rs.getLong("car_id"),
                        rs.getString("brand"),
                        rs.getString("model_version"),
                        rs.getString("license_plate"),
                        (Integer) rs.getObject("model_year"),
                        enums.CarStatus.valueOf(rs.getString("status").toUpperCase(java.util.Locale.ROOT)),
                        rs.getLong("customer_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("phone_number"),
                        rs.getObject("start_date", java.time.LocalDate.class),
                        rs.getObject("due_date",   java.time.LocalDate.class)
                );
                list.add(row);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error selecting currently used cars", e);
        }
        return list;
    }

}
