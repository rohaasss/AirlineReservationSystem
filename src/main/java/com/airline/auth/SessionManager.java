package com.airline.auth;

import com.airline.model.Admin;

public class SessionManager {

    private static Admin currentUser;

    private SessionManager() {}

    public static Admin getCurrentUser()          { return currentUser; }
    public static void setCurrentUser(Admin user) { currentUser = user; }
    public static void clear()                    { currentUser = null; }

    public static String getCurrentUsername() {
        return currentUser != null ? currentUser.getUsername() : "Guest";
    }

    public static boolean isAdmin() {
        return currentUser != null && currentUser.isAdmin();
    }
}
