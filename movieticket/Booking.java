
package movieticket;

import java.util.Date;

class Booking {
    private int bookingId;
    private int customerId;
    private int showId;
    private int numberOfSeats;
    private double totalAmount;
    private String bookingDate;
    private String bookingStatus;

    // ✅ NEW: store seat numbers
    private int[] seatNumbers;

    public Booking(int id, int customerId, int showId, int seats, double amount) {
        this.bookingId = id;
        this.customerId = customerId;
        this.showId = showId;
        this.numberOfSeats = seats;
        this.totalAmount = amount;
        this.bookingDate = new Date().toString();
        this.bookingStatus = "Confirmed";

        // ✅ Initialize seat numbers
        seatNumbers = new int[seats];
        for (int i = 0; i < seats; i++) {
            seatNumbers[i] = -1; // default (not assigned)
        }
    }

    // ✅ Assign seat numbers
    public void setSeatNumbers(int[] seats) {
        this.seatNumbers = seats;
    }

    // ✅ Cancel booking
    public void cancelBooking() {
        this.bookingStatus = "Cancelled";
    }

    public void displayBooking() {
        System.out.println("\n== BOOKING DETAILS ==");
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Show ID: " + showId);
        System.out.println("Number of Seats: " + numberOfSeats);
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("Booking Date: " + bookingDate);
        System.out.println("Status: " + bookingStatus);

        // ✅ Show seat numbers
        System.out.print("Seats: ");
        if (seatNumbers != null) {
            for (int s : seatNumbers) {
                if (s != -1)
                    System.out.print(s + " ");
            }
        }
        System.out.println();
    }

    // ---------------- GETTERS ----------------

    public int getBookingId() { return bookingId; }
    public int getCustomerId() { return customerId; }
    public int getShowId() { return showId; }
    public double getTotalAmount() { return totalAmount; }
    public String getBookingStatus() { return bookingStatus; }
    public int getNumberOfSeats() { return numberOfSeats; }

    public int[] getSeatNumbers() {
        return seatNumbers;
    }
}

