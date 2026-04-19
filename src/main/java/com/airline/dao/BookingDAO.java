package com.airline.dao;

import com.airline.model.Booking;
import com.airline.model.Flight;
import com.airline.model.Passenger;
import com.airline.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    private final FlightDAO flightDAO       = new FlightDAO();
    private final PassengerDAO passengerDAO = new PassengerDAO();

    public boolean addBooking(Booking b) {
        String sql = "INSERT INTO bookings (flight_id, passenger_id, booking_date, status) VALUES (?,?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, b.getFlight().getId());
            ps.setInt(2, b.getPassenger().getId());
            ps.setTimestamp(3, Timestamp.valueOf(b.getBookingDate()));
            ps.setString(4, b.getStatus().name());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) b.setId(keys.getInt(1));
                // reduce available seats
                String upd = "UPDATE flights SET available_seats = available_seats - 1 WHERE id = ?";
                PreparedStatement upd_ps = DBConnection.getConnection().prepareStatement(upd);
                upd_ps.setInt(1, b.getFlight().getId());
                upd_ps.executeUpdate();
            }
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error adding booking: " + e.getMessage());
            return false;
        }
    }

    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("Error getting bookings: " + e.getMessage());
        }
        return list;
    }

    public Booking getBookingById(int id) {
        String sql = "SELECT * FROM bookings WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.err.println("Error getting booking: " + e.getMessage());
        }
        return null;
    }

    public boolean cancelBooking(int id) {
        String sql = "UPDATE bookings SET status = 'CANCELLED' WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            boolean ok = ps.executeUpdate() > 0;
            if (ok) {
                // restore seat
                Booking b = getBookingById(id);
                if (b != null) {
                    String upd = "UPDATE flights SET available_seats = available_seats + 1 WHERE id = ?";
                    PreparedStatement up = DBConnection.getConnection().prepareStatement(upd);
                    up.setInt(1, b.getFlight().getId());
                    up.executeUpdate();
                }
            }
            return ok;
        } catch (SQLException e) {
            System.err.println("Error cancelling booking: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteBooking(int id) {
        String sql = "DELETE FROM bookings WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting booking: " + e.getMessage());
            return false;
        }
    }

    private Booking mapRow(ResultSet rs) throws SQLException {
        Booking b = new Booking();
        b.setId(rs.getInt("id"));
        b.setFlight(flightDAO.getFlightById(rs.getInt("flight_id")));
        b.setPassenger(passengerDAO.getPassengerById(rs.getInt("passenger_id")));
        b.setBookingDate(rs.getTimestamp("booking_date").toLocalDateTime());
        b.setStatus(Booking.Status.valueOf(rs.getString("status")));
        return b;
    }
}
