package com.airline.ui.controller;

import com.airline.model.Booking;
import com.airline.model.Flight;
import com.airline.model.Passenger;
import com.airline.service.BookingService;
import com.airline.service.FlightService;
import com.airline.service.PassengerService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.format.DateTimeFormatter;

public class BookingController {

    @FXML private TableView<Booking>             bookingTable;
    @FXML private TableColumn<Booking,Integer>   colId;
    @FXML private TableColumn<Booking,String>    colFlight;
    @FXML private TableColumn<Booking,String>    colPassenger;
    @FXML private TableColumn<Booking,String>    colDate;
    @FXML private TableColumn<Booking,String>    colStatus;

    @FXML private ComboBox<Flight>    flightCombo;
    @FXML private ComboBox<Passenger> passengerCombo;
    @FXML private Label               statusLabel;

    private final BookingService   bookingService   = new BookingService();
    private final FlightService    flightService    = new FlightService();
    private final PassengerService passengerService = new PassengerService();

    private final ObservableList<Booking> data = FXCollections.observableArrayList();
    private static final DateTimeFormatter FMT  = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colFlight.setCellValueFactory(cd ->
            new javafx.beans.property.SimpleStringProperty(cd.getValue().getFlight().getFlightNo()));
        colPassenger.setCellValueFactory(cd ->
            new javafx.beans.property.SimpleStringProperty(cd.getValue().getPassenger().getName()));
        colDate.setCellValueFactory(cd ->
            new javafx.beans.property.SimpleStringProperty(cd.getValue().getBookingDate().format(FMT)));
        colStatus.setCellValueFactory(cd ->
            new javafx.beans.property.SimpleStringProperty(cd.getValue().getStatus().name()));

        bookingTable.setItems(data);

        flightCombo.setItems(FXCollections.observableArrayList(flightService.getAllFlights()));
        passengerCombo.setItems(FXCollections.observableArrayList(passengerService.getAllPassengers()));

        loadAll();
    }

    @FXML
    private void handleBook() {
        Flight flight       = flightCombo.getValue();
        Passenger passenger = passengerCombo.getValue();

        if (flight == null || passenger == null) {
            setStatus("Select both a flight and a passenger.", false); return;
        }
        if (flight.getAvailableSeats() <= 0) {
            setStatus("No seats available on this flight.", false); return;
        }

        Booking b = new Booking(flight, passenger);
        if (bookingService.addBooking(b)) {
            setStatus("Booking confirmed! ID: " + b.getId(), true);
            loadAll();
            flightCombo.setItems(FXCollections.observableArrayList(flightService.getAllFlights()));
        } else {
            setStatus("Booking failed.", false);
        }
    }

    @FXML
    private void handleCancel() {
        Booking sel = bookingTable.getSelectionModel().getSelectedItem();
        if (sel == null) { setStatus("Select a booking to cancel.", false); return; }
        if (sel.getStatus() == Booking.Status.CANCELLED) {
            setStatus("Already cancelled.", false); return;
        }
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, "Cancel booking #" + sel.getId() + "?");
        a.showAndWait().ifPresent(r -> {
            if (r == ButtonType.OK) {
                bookingService.cancelBooking(sel.getId());
                setStatus("Booking cancelled.", true); loadAll();
            }
        });
    }

    @FXML
    private void handleDelete() {
        Booking sel = bookingTable.getSelectionModel().getSelectedItem();
        if (sel == null) { setStatus("Select a booking to delete.", false); return; }
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, "Delete booking #" + sel.getId() + "?");
        a.showAndWait().ifPresent(r -> {
            if (r == ButtonType.OK) {
                bookingService.deleteBooking(sel.getId());
                setStatus("Booking deleted.", true); loadAll();
            }
        });
    }

    @FXML private void handleExportCSV()  { bookingService.exportToCSV("bookings_export.csv");  setStatus("Exported to bookings_export.csv", true); }
    @FXML private void handleExportJSON() { bookingService.exportToJSON("bookings_export.json"); setStatus("Exported to bookings_export.json", true); }

    private void loadAll() { data.setAll(bookingService.getAllBookings()); }

    private void setStatus(String msg, boolean ok) {
        statusLabel.setText(msg);
        statusLabel.setStyle(ok ? "-fx-text-fill: #27ae60;" : "-fx-text-fill: #e74c3c;");
    }
}
