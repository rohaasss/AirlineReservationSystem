package com.airline.model;

import java.time.LocalDateTime;

public class Flight {

    private int id;
    private String flightNo;
    private String origin;
    private String destination;
    private LocalDateTime departure;
    private int totalSeats;
    private int availableSeats;

    public Flight() {}

    public Flight(String flightNo, String origin, String destination,
                  LocalDateTime departure, int totalSeats) {
        this.flightNo       = flightNo;
        this.origin         = origin;
        this.destination    = destination;
        this.departure      = departure;
        this.totalSeats     = totalSeats;
        this.availableSeats = totalSeats;
    }

    public int getId()                          { return id; }
    public void setId(int id)                   { this.id = id; }
    public String getFlightNo()                 { return flightNo; }
    public void setFlightNo(String f)           { this.flightNo = f; }
    public String getOrigin()                   { return origin; }
    public void setOrigin(String o)             { this.origin = o; }
    public String getDestination()              { return destination; }
    public void setDestination(String d)        { this.destination = d; }
    public LocalDateTime getDeparture()         { return departure; }
    public void setDeparture(LocalDateTime d)   { this.departure = d; }
    public int getTotalSeats()                  { return totalSeats; }
    public void setTotalSeats(int t)            { this.totalSeats = t; }
    public int getAvailableSeats()              { return availableSeats; }
    public void setAvailableSeats(int a)        { this.availableSeats = a; }

    @Override
    public String toString() {
        return flightNo + " | " + origin + " -> " + destination +
               " | " + departure + " | Seats: " + availableSeats + "/" + totalSeats;
    }
}
