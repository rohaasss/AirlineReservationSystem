package com.airline.dao;

import com.airline.model.Passenger;
import com.airline.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {

    public boolean addPassenger(Passenger p) {
        String sql = "INSERT INTO passengers (name, email, phone, passport_no, nationality) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getPhone());
            ps.setString(4, p.getPassportNo());
            ps.setString(5, p.getNationality());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) p.setId(keys.getInt(1));
            }
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("Error adding passenger: " + e.getMessage());
            return false;
        }
    }

    public List<Passenger> getAllPassengers() {
        List<Passenger> list = new ArrayList<>();
        String sql = "SELECT * FROM passengers";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("Error getting passengers: " + e.getMessage());
        }
        return list;
    }

    public Passenger getPassengerById(int id) {
        String sql = "SELECT * FROM passengers WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            System.err.println("Error getting passenger: " + e.getMessage());
        }
        return null;
    }

    public List<Passenger> searchPassengers(String keyword) {
        List<Passenger> list = new ArrayList<>();
        String sql = "SELECT * FROM passengers WHERE name LIKE ? OR email LIKE ? OR passport_no LIKE ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw); ps.setString(2, kw); ps.setString(3, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            System.err.println("Error searching passengers: " + e.getMessage());
        }
        return list;
    }

    public boolean updatePassenger(Passenger p) {
        String sql = "UPDATE passengers SET name=?, email=?, phone=?, passport_no=?, nationality=? WHERE id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getPhone());
            ps.setString(4, p.getPassportNo());
            ps.setString(5, p.getNationality());
            ps.setInt(6, p.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating passenger: " + e.getMessage());
            return false;
        }
    }

    public boolean deletePassenger(int id) {
        String sql = "DELETE FROM passengers WHERE id = ?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting passenger: " + e.getMessage());
            return false;
        }
    }

    private Passenger mapRow(ResultSet rs) throws SQLException {
        Passenger p = new Passenger();
        p.setId(rs.getInt("id"));
        p.setName(rs.getString("name"));
        p.setEmail(rs.getString("email"));
        p.setPhone(rs.getString("phone"));
        p.setPassportNo(rs.getString("passport_no"));
        p.setNationality(rs.getString("nationality"));
        return p;
    }
}
