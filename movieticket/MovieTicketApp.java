
package movieticket;

import java.util.*;

class MovieTicketApp {

    private Customer[] customers = new Customer[100];
    private Movie[] movies = new Movie[50];
    private Theatre[] theatres = new Theatre[30];
    private Show[] shows = new Show[100];
    private Booking[] bookings = new Booking[200];

    private static List<String> bookingHistory = new ArrayList<>();

    private int customerCount = 0;
    private int movieCount = 0;
    private int theatreCount = 0;
    private int showCount = 0;
    private int bookingCount = 0;

    private Customer currentCustomer = null;

    public MovieTicketApp() {
        initializeData();
    }

    // ---------------- INITIAL DATA ----------------

    private void initializeData() {

        movies[0] = new Movie(1, "Avengers", "English", "Action", 180);
        movies[1] = new Movie(2, "Batman", "English", "Action", 150);
        movieCount = 2;

        theatres[0] = new Theatre(1, "PVR", "Chennai", "Anna Nagar", 5);
        theatres[1] = new Theatre(2, "INOX", "Bangalore", "MG Road", 4);
        theatreCount = 2;

        shows[0] = new Show(1, 1, 1, "2026-02-20", "10:00 AM", 250, 20);
        shows[1] = new Show(2, 2, 2, "2026-02-20", "02:00 PM", 220, 20);
        showCount = 2;
    }

    // ---------------- VALIDATION ----------------

    public boolean isValidMovie(int id) {
        for (int i = 0; i < movieCount; i++) {
            if (movies[i].getMovieId() == id)
                return true;
        }
        return false;
    }

    public boolean isValidTheatre(int id) {
        for (int i = 0; i < theatreCount; i++) {
            if (theatres[i].getTheatreId() == id)
                return true;
        }
        return false;
    }

    // ---------------- REGISTER ----------------

    public void registerUser(Scanner sc) {
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        customers[customerCount++] =
                new Customer(customerCount + 1, username, password, email);

        System.out.println("User Registered!");
    }

    // ---------------- LOGIN ----------------

    public void userLogin(Scanner sc) {
        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        for (int i = 0; i < customerCount; i++) {
            if (customers[i].getUsername().equals(username) &&
                customers[i].getPassword().equals(password)) {

                currentCustomer = customers[i];
                System.out.println("Login Successful!");
                return;
            }
        }
        System.out.println("Invalid login!");
    }

    // ---------------- VIEW ----------------

    public void viewMovies() {
        for (int i = 0; i < movieCount; i++)
            movies[i].displayMovieInfo();
    }

    public void viewTheatres() {
        for (int i = 0; i < theatreCount; i++)
            theatres[i].displayTheatreInfo();
    }

    public void viewShows() {
        for (int i = 0; i < showCount; i++) {
            shows[i].displayShowInfo();
            shows[i].displaySeats(); // ✅ seat map
        }
    }

    // ---------------- BOOK ----------------


public void bookTickets(Scanner sc) {

    if (currentCustomer == null) {
        System.out.println("Login first!");
        return;
    }

    viewShows();

    System.out.print("Enter Show ID: ");
    int showId = sc.nextInt();

    System.out.print("How many seats you want: ");
    int count = sc.nextInt();

    for (int i = 0; i < showCount; i++) {

        if (shows[i].getShowId() == showId) {

            shows[i].displaySeats();

            int[] bookedSeats = new int[count];
            int bookedCount = 0;

            for (int j = 0; j < count; j++) {

                System.out.print("Enter Row (1-5): ");
                int row = sc.nextInt() - 1;

                System.out.print("Enter Column (1-5): ");
                int col = sc.nextInt() - 1;

                if (shows[i].bookSeat(row, col)) {
                    bookedSeats[bookedCount++] = (row + 1) * 10 + (col + 1);
                } else {
                    System.out.println("❌ Seat already booked / invalid. Try again.");
                    j--; // retry
                }
            }

            double total = count * shows[i].getTicketPrice();

            bookings[bookingCount] =
                new Booking(bookingCount + 1,
                            currentCustomer.getUserId(),
                            showId,
                            count,
                            total);

            bookings[bookingCount].setSeatNumbers(bookedSeats);

            bookingHistory.add(currentCustomer.getUsername() +
                    " booked seats " + Arrays.toString(bookedSeats));

            bookingCount++;

            System.out.println("✅ Booking Successful!");
            System.out.println("Seats: " + Arrays.toString(bookedSeats));
            System.out.println("Total: $" + total);

            return;
        }
    }

    System.out.println("Invalid Show ID!");
}



    // ---------------- CANCEL ----------------

    public void cancelBooking(int id) {

        for (int i = 0; i < bookingCount; i++) {

            if (bookings[i].getBookingId() == id) {

                bookings[i].cancelBooking();
                bookingHistory.add("Booking " + id + " cancelled");

                System.out.println("Cancelled!");
                return;
            }
        }

        System.out.println("Invalid ID!");
    }

    // ---------------- HISTORY ----------------

    public void viewBookingHistory() {
        for (int i = 0; i < bookingCount; i++) {
            bookings[i].displayBooking();
        }
    }

    public static void showBookingHistory() {
        for (String s : bookingHistory)
            System.out.println(s);
    }

    // ---------------- DUMMY METHODS (NO ERROR) ----------------

   

public void makePayment(Scanner sc) {

    if (currentCustomer == null) {
        System.out.println("Login first!");
        return;
    }

    System.out.print("Enter Booking ID: ");
    int bookingId = sc.nextInt();
    sc.nextLine();

    for (int i = 0; i < bookingCount; i++) {

        if (bookings[i].getBookingId() == bookingId) {

            Payment payment = new Payment(
                    bookingId, // simple ID
                    bookingId,
                    currentCustomer.getUserId(),
                    bookings[i].getTotalAmount()
            );

            System.out.println("Select Payment Method:");
            System.out.println("1. Wallet");
            System.out.println("2. UPI");
            System.out.println("3. Card");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: payment.setPaymentMethod("Wallet"); break;
                case 2: payment.setPaymentMethod("UPI"); break;
                case 3: payment.setPaymentMethod("Card"); break;
                default: payment.setPaymentMethod("Cash");
            }

            if (payment.processPayment(currentCustomer)) {
                System.out.println("✅ Payment Successful!");
                payment.displayPayment();
            } else {
                System.out.println("❌ Payment Failed!");
            }

            return;
        }
    }

    System.out.println("Invalid Booking ID!");
}
//---------------Review---------------------

public void addReview(Scanner sc) {

    if (currentCustomer == null) {
        System.out.println("Login first!");
        return;
    }

    System.out.print("Enter Movie ID: ");
    int movieId = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Rating (1-5): ");
    int rating = sc.nextInt();
    sc.nextLine();

    System.out.print("Enter Comment: ");
    String comment = sc.nextLine();

    Review review = new Review(
            1, // simple id (or use counter if you want)
            currentCustomer.getUserId(),
            movieId,
            rating
    );

    review.addComment(comment);
    review.displayReview();

    System.out.println("✅ Review Added Successfully!");
}


}
