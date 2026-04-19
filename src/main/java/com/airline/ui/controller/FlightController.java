package com.airline.ui.controller;

import com.airline.model.Flight;
import com.airline.service.FlightService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class FlightController {

    @FXML private TableView<Flight>          flightTable;
    @FXML private TableColumn<Flight,Integer> colId;
    @FXML private TableColumn<Flight,String>  colFlightNo;
    @FXML private TableColumn<Flight,String>  colOrigin;
    @FXML private TableColumn<Flight,String>  colDest;
    @FXML private TableColumn<Flight,String>  colDeparture;
    @FXML private TableColumn<Flight,Integer> colTotal;
    @FXML private TableColumn<Flight,Integer> colAvail;

    @FXML private TextField flightNoField;
    @FXML private TextField originField;
    @FXML private TextField destField;
    @FXML private TextField departureField;
    @FXML private TextField totalSeatsField;
    @FXML private TextField searchField;
    @FXML private Label     statusLabel;

    private final FlightService service = new FlightService();
    private final ObservableList<Flight> data = FXCollections.observableArrayList();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFlightNo.setCellValueFactory(new PropertyValueFactory<>("flightNo"));
        colOrigin.setCellValueFactory(new PropertyValueFactory<>("origin"));
        colDest.setCellValueFactory(new PropertyValueFactory<>("destination"));
        colDeparture.setCellValueFactory(cd ->
            new javafx.beans.property.SimpleStringProperty(
                cd.getValue().getDeparture().format(FMT)));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalSeats"));
        colAvail.setCellValueFactory(new PropertyValueFactory<>("availableSeats"));

        flightTable.setItems(data);
        loadAllFlights();

        // Click row -> fill form
        flightTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, old, selected) -> { if (selected != null) fillForm(selected); }
        );
    }

    @FXML
    private void handleAdd() {
        Flight f = buildFlightFromForm();
        if (f == null) return;
        if (service.addFlight(f)) {
            setStatus("Flight added successfully.", true);
            loadAllFlights();
            clearForm();
        } else {
            setStatus("Failed to add flight.", false);
        }
    }

    @FXML
    private void handleUpdate() {
        Flight selected = flightTable.getSelectionModel().getSelectedItem();
        if (selected == null) { setStatus("Select a flight to update.", false); return; }
        Flight f = buildFlightFromForm();
        if (f == null) return;
        f.setId(selected.getId());
        if (service.updateFlight(f)) {
            setStatus("Flight updated.", true);
            loadAllFlights();
            clearForm();
        } else {
            setStatus("Failed to update flight.", false);
        }
    }

    @FXML
    private void handleDelete() {
        Flight selected = flightTable.getSelectionModel().getSelectedItem();
        if (selected == null) { setStatus("Select a flight to delete.", false); return; }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Delete flight " + selected.getFlightNo() + "?");
        alert.showAndWait().ifPresent(r -> {
            if (r == ButtonType.OK) {
                if (service.deleteFlight(selected.getId())) {
                    setStatus("Flight deleted.", true);
                    loadAllFlights();
                    clearForm();
                } else {
                    setStatus("Failed to delete (may have bookings).", false);
                }
            }
        });
    }

    @FXML
    private void handleSearch() {
        String kw = searchField.getText().trim();
        List<Flight> results = kw.isEmpty() ? service.getAllFlights() : service.search(kw);
        data.setAll(results);
    }

    @FXML
    private void handleExportCSV() {
        service.exportToCSV("flights_export.csv");
        setStatus("Exported to flights_export.csv", true);
    }

    @FXML
    private void handleExportJSON() {
        service.exportToJSON("flights_export.json");
        setStatus("Exported to flights_export.json", true);
    }

    @FXML
    private void handleImportCSV() {
        service.importFromCSV("flights_export.csv");
        loadAllFlights();
        setStatus("Imported from flights_export.csv", true);
    }

    private void loadAllFlights() {
        data.setAll(service.getAllFlights());
    }

    private Flight buildFlightFromForm() {
        String flightNo    = flightNoField.getText().trim();
        String origin      = originField.getText().trim();
        String dest        = destField.getText().trim();
        String depStr      = departureField.getText().trim();
        String seatsStr    = totalSeatsField.getText().trim();

        if (flightNo.isEmpty() || origin.isEmpty() || dest.isEmpty() || depStr.isEmpty() || seatsStr.isEmpty()) {
            setStatus("All fields are required.", false); return null;
        }
        LocalDateTime dep;
        try { dep = LocalDateTime.parse(depStr, FMT); }
        catch (DateTimeParseException e) { setStatus("Date format: yyyy-MM-dd HH:mm", false); return null; }
        int seats;
        try { seats = Integer.parseInt(seatsStr); }
        catch (NumberFormatException e) { setStatus("Seats must be a number.", false); return null; }

        return new Flight(flightNo, origin, dest, dep, seats);
    }

    private void fillForm(Flight f) {
        flightNoField.setText(f.getFlightNo());
        originField.setText(f.getOrigin());
        destField.setText(f.getDestination());
        departureField.setText(f.getDeparture().format(FMT));
        totalSeatsField.setText(String.valueOf(f.getTotalSeats()));
    }

    private void clearForm() {
        flightNoField.clear(); originField.clear(); destField.clear();
        departureField.clear(); totalSeatsField.clear();
        flightTable.getSelectionModel().clearSelection();
    }

    private void setStatus(String msg, boolean ok) {
        statusLabel.setText(msg);
        statusLabel.setStyle(ok ? "-fx-text-fill: #27ae60;" : "-fx-text-fill: #e74c3c;");
    }
}
