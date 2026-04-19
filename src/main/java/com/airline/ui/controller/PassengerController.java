package com.airline.ui.controller;

import com.airline.model.Passenger;
import com.airline.service.PassengerService;
import com.airline.util.InputValidator;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PassengerController {

    @FXML private TableView<Passenger>            passengerTable;
    @FXML private TableColumn<Passenger,Integer>  colId;
    @FXML private TableColumn<Passenger,String>   colName;
    @FXML private TableColumn<Passenger,String>   colEmail;
    @FXML private TableColumn<Passenger,String>   colPhone;
    @FXML private TableColumn<Passenger,String>   colPassport;
    @FXML private TableColumn<Passenger,String>   colNationality;

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TextField passportField;
    @FXML private TextField nationalityField;
    @FXML private TextField searchField;
    @FXML private Label     statusLabel;

    private final PassengerService service = new PassengerService();
    private final ObservableList<Passenger> data = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colPassport.setCellValueFactory(new PropertyValueFactory<>("passportNo"));
        colNationality.setCellValueFactory(new PropertyValueFactory<>("nationality"));

        passengerTable.setItems(data);
        loadAll();

        passengerTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, old, sel) -> { if (sel != null) fillForm(sel); }
        );
    }

    @FXML
    private void handleAdd() {
        Passenger p = buildFromForm();
        if (p == null) return;
        if (service.addPassenger(p)) {
            setStatus("Passenger added.", true); loadAll(); clearForm();
        } else {
            setStatus("Failed to add (duplicate email/passport?).", false);
        }
    }

    @FXML
    private void handleUpdate() {
        Passenger sel = passengerTable.getSelectionModel().getSelectedItem();
        if (sel == null) { setStatus("Select a passenger first.", false); return; }
        Passenger p = buildFromForm();
        if (p == null) return;
        p.setId(sel.getId());
        if (service.updatePassenger(p)) {
            setStatus("Passenger updated.", true); loadAll(); clearForm();
        } else {
            setStatus("Update failed.", false);
        }
    }

    @FXML
    private void handleDelete() {
        Passenger sel = passengerTable.getSelectionModel().getSelectedItem();
        if (sel == null) { setStatus("Select a passenger first.", false); return; }
        Alert a = new Alert(Alert.AlertType.CONFIRMATION, "Delete " + sel.getName() + "?");
        a.showAndWait().ifPresent(r -> {
            if (r == ButtonType.OK) {
                service.deletePassenger(sel.getId());
                setStatus("Passenger deleted.", true); loadAll(); clearForm();
            }
        });
    }

    @FXML
    private void handleSearch() {
        String kw = searchField.getText().trim();
        data.setAll(kw.isEmpty() ? service.getAllPassengers() : service.search(kw));
    }

    @FXML private void handleExportCSV()  { service.exportToCSV("passengers_export.csv");  setStatus("Exported CSV.", true); }
    @FXML private void handleExportJSON() { service.exportToJSON("passengers_export.json"); setStatus("Exported JSON.", true); }
    @FXML private void handleImportCSV()  { service.importFromCSV("passengers_export.csv"); loadAll(); setStatus("Imported CSV.", true); }

    private void loadAll() { data.setAll(service.getAllPassengers()); }

    private Passenger buildFromForm() {
        String name        = nameField.getText().trim();
        String email       = emailField.getText().trim();
        String phone       = phoneField.getText().trim();
        String passport    = passportField.getText().trim();
        String nationality = nationalityField.getText().trim();

        if (!InputValidator.isNotEmpty(name))      { setStatus("Name required.", false); return null; }
        if (!InputValidator.isValidEmail(email))   { setStatus("Invalid email.", false); return null; }
        if (!InputValidator.isValidPhone(phone))   { setStatus("Invalid phone.", false); return null; }
        if (!InputValidator.isNotEmpty(passport))  { setStatus("Passport required.", false); return null; }
        if (!InputValidator.isNotEmpty(nationality)){ setStatus("Nationality required.", false); return null; }

        return new Passenger(name, email, phone, passport, nationality);
    }

    private void fillForm(Passenger p) {
        nameField.setText(p.getName());
        emailField.setText(p.getEmail());
        phoneField.setText(p.getPhone());
        passportField.setText(p.getPassportNo());
        nationalityField.setText(p.getNationality());
    }

    private void clearForm() {
        nameField.clear(); emailField.clear(); phoneField.clear();
        passportField.clear(); nationalityField.clear();
        passengerTable.getSelectionModel().clearSelection();
    }

    private void setStatus(String msg, boolean ok) {
        statusLabel.setText(msg);
        statusLabel.setStyle(ok ? "-fx-text-fill: #27ae60;" : "-fx-text-fill: #e74c3c;");
    }
}
