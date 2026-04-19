package com.airline.service;

import com.airline.dao.FlightDAO;
import com.airline.model.Flight;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import java.io.*;
import java.time.LocalDateTime;
import java.util.List;

public class FlightService implements Exportable {

    private final FlightDAO dao = new FlightDAO();

    public boolean addFlight(Flight f)        { return dao.addFlight(f); }
    public List<Flight> getAllFlights()        { return dao.getAllFlights(); }
    public Flight getFlightById(int id)       { return dao.getFlightById(id); }
    public List<Flight> search(String kw)     { return dao.searchFlights(kw); }
    public boolean updateFlight(Flight f)     { return dao.updateFlight(f); }
    public boolean deleteFlight(int id)       { return dao.deleteFlight(id); }

    @Override
    public void exportToCSV(String filePath) {
        List<Flight> flights = dao.getAllFlights();
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            writer.writeNext(new String[]{"ID","FlightNo","Origin","Destination","Departure","TotalSeats","AvailableSeats"});
            for (Flight f : flights) {
                writer.writeNext(new String[]{
                    String.valueOf(f.getId()), f.getFlightNo(), f.getOrigin(),
                    f.getDestination(), f.getDeparture().toString(),
                    String.valueOf(f.getTotalSeats()), String.valueOf(f.getAvailableSeats())
                });
            }
            System.out.println("Flights exported to " + filePath);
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
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), dao.getAllFlights());
            System.out.println("Flights exported to " + filePath);
        } catch (IOException e) {
            System.err.println("Export error: " + e.getMessage());
        }
    }

    @Override
    public void importFromCSV(String filePath) {
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            String[] line;
            boolean header = true;
            while ((line = reader.readNext()) != null) {
                if (header) { header = false; continue; }
                Flight f = new Flight();
                f.setFlightNo(line[1]);
                f.setOrigin(line[2]);
                f.setDestination(line[3]);
                f.setDeparture(LocalDateTime.parse(line[4]));
                f.setTotalSeats(Integer.parseInt(line[5]));
                f.setAvailableSeats(Integer.parseInt(line[6]));
                dao.addFlight(f);
            }
            System.out.println("Flights imported from " + filePath);
        } catch (Exception e) {
            System.err.println("Import error: " + e.getMessage());
        }
    }
}
