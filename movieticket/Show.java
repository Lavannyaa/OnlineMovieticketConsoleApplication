
package movieticket;

class Show {

    private int showId;
    private int movieId;
    private int theatreId;
    private String showDate;
    private String showTime;
    private double ticketPrice;

    private int rows = 5;
    private int cols = 5;

    private boolean[][] seats; // 2D seat map

    public Show(int id, int movieId, int theatreId, String date, String time, double price, int totalSeats) {
        this.showId = id;
        this.movieId = movieId;
        this.theatreId = theatreId;
        this.showDate = date;
        this.showTime = time;
        this.ticketPrice = price;

        seats = new boolean[rows][cols];
    }

    // ---------------- DISPLAY SHOW ----------------
    public void displayShowInfo() {
        System.out.println("\n== SHOW INFO ==");
        System.out.println("Show ID: " + showId);
        System.out.println("Movie ID: " + movieId);
        System.out.println("Theatre ID: " + theatreId);
        System.out.println("Date: " + showDate);
        System.out.println("Time: " + showTime);
        System.out.println("Price: $" + ticketPrice);
    }

    // ---------------- DISPLAY SEATS ----------------
    public void displaySeats() {
        System.out.println("\nSeat Layout (O = Available, X = Booked)");
        for (int i = 0; i < rows; i++) {
            System.out.print("Row " + (i+1) + ": ");
            for (int j = 0; j < cols; j++) {
                if (seats[i][j])
                    System.out.print(" X ");
                else
                    System.out.print(" O ");
            }
            System.out.println();
        }
    }

    // ---------------- BOOK SPECIFIC SEAT ----------------
    public boolean bookSeat(int row, int col) {

        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            System.out.println("❌ Invalid seat position!");
            return false;
        }

        if (seats[row][col]) {
            System.out.println("❌ Seat already booked!");
            return false;
        }

        seats[row][col] = true;
        return true;
    }

    // ---------------- CANCEL SEAT ----------------
    public void cancelSeat(int row, int col) {
        if (seats[row][col]) {
            seats[row][col] = false;
            System.out.println("Seat cancelled!");
        }
    }

    // ---------------- GETTERS ----------------
    public int getShowId() { return showId; }
    public double getTicketPrice() { return ticketPrice; }
}

