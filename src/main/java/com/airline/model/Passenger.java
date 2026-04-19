package com.airline.model;


public class Passenger extends Person {

    private String passportNo;
    private String nationality;

    public Passenger() {}

    public Passenger(String name, String email, String phone,
                     String passportNo, String nationality) {
        super(name, email, phone);
        this.passportNo  = passportNo;
        this.nationality = nationality;
    }

    public String getPassportNo()              { return passportNo; }
    public void setPassportNo(String p)        { this.passportNo = p; }
    public String getNationality()             { return nationality; }
    public void setNationality(String n)       { this.nationality = n; }

    @Override
    public String toString() {
        return getName() + " | Passport: " + passportNo + " | " + nationality;
    }
}
