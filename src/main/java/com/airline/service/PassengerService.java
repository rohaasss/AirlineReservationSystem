package com.airline.service;

import com.airline.dao.PassengerDAO;
import com.airline.model.Passenger;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.opencsv.CSVWriter;

import java.io.*;
import java.util.List;

public class PassengerService implements Exportable {

    private final PassengerDAO dao = new PassengerDAO();

    public boolean addPassenger(Passenger p)      { return dao.addPassenger(p); }
    public List<Passenger> getAllPassengers()      { return dao.getAllPassengers(); }
    public Passenger getPassengerById(int id)     { return dao.getPassengerById(id); }
    public List<Passenger> search(String kw)      { return dao.searchPassengers(kw); }
    public boolean updatePassenger(Passenger p)   { return dao.updatePassenger(p); }
    public boolean deletePassenger(int id)        { return dao.deletePassenger(id); }

    @Override
    public void exportToCSV(String filePath) {
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            writer.writeNext(new String[]{"ID","Name","Email","Phone","PassportNo","Nationality"});
            for (Passenger p : dao.getAllPassengers()) {
                writer.writeNext(new String[]{
                    String.valueOf(p.getId()), p.getName(), p.getEmail(),
                    p.getPhone(), p.getPassportNo(), p.getNationality()
                });
            }
        } catch (IOException e) {
            System.err.println("Export error: " + e.getMessage());
        }
    }

    @Override
    public void exportToJSON(String filePath) {
        try {
            new ObjectMapper().writerWithDefaultPrettyPrinter()
                .writeValue(new File(filePath), dao.getAllPassengers());
        } catch (IOException e) {
            System.err.println("Export error: " + e.getMessage());
        }
    }

    @Override
    public void importFromCSV(String filePath) {
        try (com.opencsv.CSVReader reader = new com.opencsv.CSVReader(new FileReader(filePath))) {
            String[] line;
            boolean header = true;
            while ((line = reader.readNext()) != null) {
                if (header) { header = false; continue; }
                Passenger p = new Passenger(line[1], line[2], line[3], line[4], line[5]);
                dao.addPassenger(p);
            }
        } catch (Exception e) {
            System.err.println("Import error: " + e.getMessage());
        }
    }
}
