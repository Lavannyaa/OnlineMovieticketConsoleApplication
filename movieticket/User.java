
package movieticket;

import java.util.Date;

abstract class User {

    protected int userId;
    protected String username;
    protected String password;
    protected String email;
    protected String phoneNumber;
    protected String address;
    protected String userType;
    protected boolean isActive;
    protected String registrationDate;
    protected String lastLoginDate;

    public User(int userId, String username, String password, String email) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.isActive = true;
        this.registrationDate = new Date().toString();
    }

    // ---------------- ABSTRACT METHODS ----------------
    public abstract void displayProfile();
    public abstract boolean validateLogin();

    // ---------------- COMMON METHODS ----------------

    public void updateLastLogin() {
        this.lastLoginDate = new Date().toString();
    }

    public void deactivateUser() {
        this.isActive = false;
    }

    public void activateUser() {
        this.isActive = true;
    }

    // ---------------- GETTERS ----------------

    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getAddress() { return address; }
    public boolean isActive() { return isActive; }

    // ---------------- SETTERS ----------------

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

