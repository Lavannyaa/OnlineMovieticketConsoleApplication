

package movieticket;

import java.util.Date;

public class Payment {

    private int paymentId;
    private int bookingId;
    private int customerId;
    private double amount;

    private String paymentMethod;   // Cash / Card / UPI / Wallet
    private String paymentStatus;   // Pending / Completed / Failed
    private String transactionId;
    private String paymentDate;

    public Payment(int paymentId, int bookingId, int customerId, double amount) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.amount = amount;
        this.paymentStatus = "Pending";
        this.paymentDate = new Date().toString();
    }

    // ---------------- PROCESS PAYMENT ----------------
    public boolean processPayment(Customer customer) {

        if (amount <= 0) {
            paymentStatus = "Failed";
            return false;
        }

        // ✅ Wallet payment support
        if (paymentMethod != null && paymentMethod.equalsIgnoreCase("Wallet")) {

            if (customer.makePayment(amount)) {
                paymentStatus = "Completed";
            } else {
                paymentStatus = "Failed";
                System.out.println("❌ Wallet payment failed!");
                return false;
            }

        } else {
            // ✅ Other methods (simulate success)
            paymentStatus = "Completed";
        }

        transactionId = "TXN" + System.currentTimeMillis();
        return true;
    }

    // ---------------- DISPLAY ----------------
    public void displayPayment() {
        System.out.println("\n== PAYMENT DETAILS ==");
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Amount: $" + amount);
        System.out.println("Method: " + paymentMethod);
        System.out.println("Status: " + paymentStatus);
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Date: " + paymentDate);
    }

    // ---------------- GETTERS ----------------
    public int getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public String getPaymentStatus() { return paymentStatus; }

    // ---------------- SETTERS ----------------
    public void setPaymentMethod(String method) {
        this.paymentMethod = method;
    }
}

