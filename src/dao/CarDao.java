package dao;

import config.DatabaseConnectionConfig;
import enums.CarStatus;
import model.Car;
import model.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CarDao {
    public void insert(Car car) {
        String sql = "insert into car (brand, model_version, license_plate, model_year) values (?,?,?,?)";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModelVersion());
            ps.setString(3, car.getLicensePlate());
            ps.setInt(4, car.getModelYear());

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Car added successfully.");
            } else {
                System.out.println("Failed to add customer.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void update(Car updated, Long id) {
        String sql = "update car set brand=?, model_version=?, license_plate=?, model_year=? where car_id=?";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, updated.getBrand());
            ps.setString(2, updated.getModelVersion());
            ps.setString(3, updated.getLicensePlate());
            ps.setInt(4, updated.getModelYear());
            ps.setLong(5, id);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Car updated successfully.");
            } else {
                System.out.println("Failed to update car.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Car> selectAll() {
        List<Car> cars = new ArrayList<>();
        String sql = "select * from car";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql))
        {
            while (rs.next()) {
                String statusStr = rs.getString("status");
                CarStatus status = (statusStr == null) ? null : CarStatus.valueOf(statusStr.toUpperCase(Locale.ROOT));
                Car car = new Car(rs.getLong("car_id"), rs.getString("brand"),
                        rs.getString("model_version"), rs.getString("license_plate"),
                        (Integer) rs.getInt("model_year"), status);
                cars.add(car);
            }
            return cars;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateStatus(Long carId, CarStatus status) {
        String sql = "update car set status=? where car_id=?";

        try (Connection connection = DatabaseConnectionConfig.getConnection();
        PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setLong(2, carId);

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Car status change successfully.");
            } else {
                System.out.println("Failed to update car status.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
