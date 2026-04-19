package com.airline.service;


public interface Exportable {
    void exportToCSV(String filePath);
    void exportToJSON(String filePath);
    void importFromCSV(String filePath);
}
