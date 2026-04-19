package com.airline.service;

import com.airline.dao.BookingDAO;
import com.airline.model.Booking;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.opencsv.CSVWriter;

import java.io.*;
import java.util.List;

public class BookingService implements Exportable {

    private final BookingDAO dao = new BookingDAO();

    public boolean addBooking(Booking b)      { return dao.addBooking(b); }
    public List<Booking> getAllBookings()      { return dao.getAllBookings(); }
    public Booking getBookingById(int id)     { return dao.getBookingById(id); }
    public boolean cancelBooking(int id)      { return dao.cancelBooking(id); }
    public boolean deleteBooking(int id)      { return dao.deleteBooking(id); }

    @Override
    public void exportToCSV(String filePath) {
        List<Booking> bookings = dao.getAllBookings();
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            writer.writeNext(new String[]{"ID","FlightNo","PassengerName","BookingDate","Status"});
            for (Booking b : bookings) {
                writer.writeNext(new String[]{
                    String.valueOf(b.getId()),
                    b.getFlight().getFlightNo(),
                    b.getPassenger().getName(),
                    b.getBookingDate().toString(),
                    b.getStatus().name()
                });
            }
            System.out.println("Bookings exported to " + filePath);
        } catch (IOException e) {
            System.err.println("Export error: " + e.getMessage());
        }
    }

    @Override
    public void exportToJSON(String filePath) {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), dao.getAllBookings());
        } catch (IOException e) {
            System.err.println("Export error: " + e.getMessage());
        }
    }

    @Override
    public void importFromCSV(String filePath) {
        System.out.println("Booking import from CSV not supported (requires flight and passenger IDs).");
    }
}
