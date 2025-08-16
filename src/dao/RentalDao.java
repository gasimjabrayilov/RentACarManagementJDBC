package dao;

import config.DatabaseConnectionConfig;
import model.Customer;
import model.Rental;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RentalDao {
    public void insert(Rental rental) {
        String sql = "insert into rental (car_id, customer_id, start_date, due_date, return_date ) values (?,?,?,?,?)";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setLong(1, rental.getCarId());
            ps.setLong(2, rental.getCustomerId());
            ps.setDate(3, java.sql.Date.valueOf(rental.getStartDate()));
            ps.setDate(4, java.sql.Date.valueOf(rental.getDueDate()));
            if (rental.getReturnDate() != null) {
                ps.setDate(5, java.sql.Date.valueOf(rental.getReturnDate()));
            } else {
                ps.setNull(5, java.sql.Types.DATE);
            }



            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Rental added successfully.");
            } else {
                System.out.println("Failed to add customer.");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public void update(Rental updated, Long id) {
        String sql = "update rental set car_id=?, customer_id=?, start_date=?, due_date=?, return_date=? where rental_id=?";

        try (Connection connection = DatabaseConnectionConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, updated.getCarId());
            ps.setLong(2, updated.getCustomerId());
            ps.setDate(3, java.sql.Date.valueOf(updated.getStartDate()));
            ps.setDate(4, java.sql.Date.valueOf(updated.getDueDate()));
            if (updated.getReturnDate() != null) {
                ps.setDate(5, java.sql.Date.valueOf(updated.getReturnDate()));
            } else {
                ps.setNull(5, java.sql.Types.DATE); // <-- bind param 5 even when null
            }
            ps.setLong(6, id);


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

    public List<Rental> selectAll() {
        List<Rental> rentals = new ArrayList<>();
        String sql = "select * from rental";
        try (Connection connection = DatabaseConnectionConfig.getConnection();
             Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql))
        {
            while (rs.next()) {// Non-null columns
                LocalDate start = rs.getDate("start_date").toLocalDate();
                LocalDate due   = rs.getDate("due_date").toLocalDate();

                // Nullable column
                Date retSql = rs.getDate("return_date");
                LocalDate ret = (retSql != null) ? retSql.toLocalDate() : null;

                // Timestamp -> LocalDateTime
                Timestamp ts = rs.getTimestamp("created_at");
                LocalDateTime createdAt = (ts != null) ? ts.toLocalDateTime() : null; // created_at is NOT NULL per schema

                Rental rental = new Rental(
                        rs.getLong("rental_id"),
                        rs.getLong("car_id"),
                        rs.getLong("customer_id"),
                        start,
                        due,
                        ret,
                        createdAt
                );
                rentals.add(rental);
            }
            return rentals;
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
