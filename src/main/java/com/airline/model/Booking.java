package com.airline.model;

import java.time.LocalDateTime;

public class Booking {

    public enum Status { CONFIRMED, CANCELLED }

    private int id;
    private Flight flight;
    private Passenger passenger;
    private LocalDateTime bookingDate;
    private Status status;

    public Booking() {}

    public Booking(Flight flight, Passenger passenger) {
        this.flight      = flight;
        this.passenger   = passenger;
        this.bookingDate = LocalDateTime.now();
        this.status      = Status.CONFIRMED;
    }

    public int getId()                       { return id; }
    public void setId(int id)                { this.id = id; }
    public Flight getFlight()                { return flight; }
    public void setFlight(Flight f)          { this.flight = f; }
    public Passenger getPassenger()          { return passenger; }
    public void setPassenger(Passenger p)    { this.passenger = p; }
    public LocalDateTime getBookingDate()    { return bookingDate; }
    public void setBookingDate(LocalDateTime d) { this.bookingDate = d; }
    public Status getStatus()                { return status; }
    public void setStatus(Status s)          { this.status = s; }

    @Override
    public String toString() {
        return "Booking #" + id + " | " + flight.getFlightNo() +
               " | " + passenger.getName() + " | " + status;
    }
}
