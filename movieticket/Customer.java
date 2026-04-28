


package movieticket;

import java.util.ArrayList;

class Customer extends User {

    private double walletBalance;
    private int totalBookings;
    private String membershipType;
    private String favoriteGenre;
    private double loyaltyPoints;

    private ArrayList<String> bookingHistory;

    public Customer(int userId, String username, String password, String email) {
        super(userId, username, password, email);
        this.userType = "Customer";
        this.walletBalance = 1000.00;
        this.totalBookings = 0;
        this.membershipType = "Regular";
        this.loyaltyPoints = 0;
        this.bookingHistory = new ArrayList<>();
    }

    // ---------------- PROFILE ----------------
    @Override
    public void displayProfile() {
        System.out.println("\n== CUSTOMER PROFILE ==");
        System.out.println("User ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Email: " + email);
        System.out.println("Wallet Balance: $" + walletBalance);
        System.out.println("Total Bookings: " + totalBookings);
        System.out.println("Loyalty Points: " + loyaltyPoints);
        System.out.println("Membership: " + membershipType);
    }

    // ---------------- LOGIN ----------------
    @Override
    public boolean validateLogin() {
        if (isActive) {
            updateLastLogin();
            return true;
        }
        return false;
    }

    // ---------------- PAYMENT ----------------
    public boolean makePayment(double amount) {
        if (walletBalance >= amount) {
            walletBalance -= amount;
            loyaltyPoints += amount * 0.05;
            return true;
        }
        System.out.println("❌ Insufficient balance!");
        return false;
    }

    public void addToWallet(double amount) {
        walletBalance += amount;
        System.out.println("Added $" + amount + " | Balance: $" + walletBalance);
    }

    // ---------------- BOOKING FEATURES ----------------

    // Add booking to history
    public void addBookingToHistory(String details) {
        bookingHistory.add(details);
        totalBookings++;
    }

    // View booking history
    public void viewBookingHistory() {
        System.out.println("\n== BOOKING HISTORY ==");
        if (bookingHistory.isEmpty()) {
            System.out.println("No bookings yet.");
        } else {
            for (String b : bookingHistory) {
                System.out.println(b);
            }
        }
    }

    // Cancel booking (connects with app)
    public void cancelBooking(MovieTicketApp app, int bookingId) {
        app.cancelBooking(bookingId);
        bookingHistory.add("Cancelled Booking ID: " + bookingId);
    }

    // ---------------- GETTERS ----------------
    public double getWalletBalance() { return walletBalance; }
    public int getTotalBookings() { return totalBookings; }

    // ---------------- SETTERS ----------------
    public void setFavoriteGenre(String genre) { 
        this.favoriteGenre = genre; 
    }
}

