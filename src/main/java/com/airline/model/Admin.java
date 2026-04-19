package com.airline.model;


public class Admin extends Person {

    public enum Role { ADMIN, USER }

    private Role role;
    private String username;
    private String passwordHash;

    public Admin() {}

    public Admin(String name, String email, String phone,
                 String username, String passwordHash, Role role) {
        super(name, email, phone);
        this.username     = username;
        this.passwordHash = passwordHash;
        this.role         = role;
    }

    public Role getRole()                       { return role; }
    public void setRole(Role role)              { this.role = role; }
    public String getUsername()                 { return username; }
    public void setUsername(String u)           { this.username = u; }
    public String getPasswordHash()             { return passwordHash; }
    public void setPasswordHash(String p)       { this.passwordHash = p; }

    public boolean isAdmin() {
        return role == Role.ADMIN;
    }

    @Override
    public String toString() {
        return username + " [" + role + "]";
    }
}
