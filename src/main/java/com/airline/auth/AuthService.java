package com.airline.auth;

import com.airline.dao.UserDAO;
import com.airline.model.Admin;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {

    private final UserDAO userDAO = new UserDAO();

    public Admin login(String username, String password) {
        if (username == null || password == null) return null;
        Admin user = userDAO.findByUsername(username);
        if (user == null) return null;
        if (BCrypt.checkpw(password, user.getPasswordHash())) {
            SessionManager.setCurrentUser(user);
            return user;
        }
        return null;
    }

    public boolean register(String username, String password, String role) {
        if (userDAO.usernameExists(username)) return false;
        String hash = BCrypt.hashpw(password, BCrypt.gensalt());
        return userDAO.registerUser(username, hash, role);
    }

    public void logout() {
        SessionManager.clear();
    }

    public boolean isLoggedIn() {
        return SessionManager.getCurrentUser() != null;
    }

    public boolean isAdmin() {
        Admin u = SessionManager.getCurrentUser();
        return u != null && u.isAdmin();
    }
}
