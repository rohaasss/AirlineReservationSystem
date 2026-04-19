package com.airline.dao;

import com.airline.model.Flight;
import com.airline.util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {

    // CREATE
    public boolean addFlight(Flight flight) {
        String sql = "INSERT INTO flights (flight_no, origin, destination, departure, total_seats, available_seats) VALUES (?,?,?,?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, flight.getFlightNo());
            ps.setString(2, flight.getOrigin());
            ps.setString(3, flight.getDestination());
            ps.setTimestamp(4, Timestamp.valueOf(flight.getDeparture()));
            ps.setInt(5, flight.getTotalSeats());
            ps.setInt(6, flight.getAvailableSeats());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding flight: " + e.getMessage());
            return false;
        }
    }

    // READ ALL
    public List<Flight> getAllFlights() {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flights";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                flights.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getting flights: " + e.getMessage());
        }
        return flights;
    }

    // READ BY ID
    public Flight getFlightById(int id) {
        String sql = "SELECT * FROM flights WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.err.println("Error getting flight by id: " + e.getMessage());
        }
        return null;
    }

    // SEARCH by origin or destination
    public List<Flight> searchFlights(String keyword) {
        List<Flight> flights = new ArrayList<>();
        String sql = "SELECT * FROM flights WHERE origin LIKE ? OR destination LIKE ? OR flight_no LIKE ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw);
            ps.setString(2, kw);
            ps.setString(3, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) flights.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("Error searching flights: " + e.getMessage());
        }
        return flights;
    }

    // UPDATE
    public boolean updateFlight(Flight flight) {
        String sql = "UPDATE flights SET flight_no=?, origin=?, destination=?, departure=?, total_seats=?, available_seats=? WHERE id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, flight.getFlightNo());
            ps.setString(2, flight.getOrigin());
            ps.setString(3, flight.getDestination());
            ps.setTimestamp(4, Timestamp.valueOf(flight.getDeparture()));
            ps.setInt(5, flight.getTotalSeats());
            ps.setInt(6, flight.getAvailableSeats());
            ps.setInt(7, flight.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating flight: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean deleteFlight(int id) {
        String sql = "DELETE FROM flights WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting flight: " + e.getMessage());
            return false;
        }
    }

    private Flight mapRow(ResultSet rs) throws SQLException {
        Flight f = new Flight();
        f.setId(rs.getInt("id"));
        f.setFlightNo(rs.getString("flight_no"));
        f.setOrigin(rs.getString("origin"));
        f.setDestination(rs.getString("destination"));
        f.setDeparture(rs.getTimestamp("departure").toLocalDateTime());
        f.setTotalSeats(rs.getInt("total_seats"));
        f.setAvailableSeats(rs.getInt("available_seats"));
        return f;
    }
}
