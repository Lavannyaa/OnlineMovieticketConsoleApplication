
package movieticket;

import java.util.Scanner;
import java.lang.reflect.Field;

class Admin extends User implements IAdminOperations {

    private String adminLevel;
    private String department;

    public Admin(int userId, String username, String password, String email) {
        super(userId, username, password, email);
        this.userType = "Admin";
        this.adminLevel = "Level 1";
        this.department = "General";
    }

    // ---------------- ADMIN MENU ----------------

    public void adminMenu(MovieTicketApp app, Scanner sc) {

        while (true) {
            System.out.println("\n===== ADMIN CONTROL PANEL =====");
            System.out.println("1. Add Movie");
            System.out.println("2. Add Theatre");
            System.out.println("3. Add Show");
            System.out.println("4. View Movies");
            System.out.println("5. View Shows");
            System.out.println("6. View Theatres");
            System.out.println("7. View Booking Reports");
            System.out.println("8. Logout");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Movie ID: ");
                    int mid = sc.nextInt(); sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Language: ");
                    String lang = sc.nextLine();

                    System.out.print("Genre: ");
                    String genre = sc.nextLine();

                    System.out.print("Duration: ");
                    int dur = sc.nextInt();

                    addMovie(app, new Movie(mid, name, lang, genre, dur));
                    break;

                case 2:
                    System.out.print("Theatre ID: ");
                    int tid = sc.nextInt(); sc.nextLine();

                    System.out.print("Name: ");
                    String tname = sc.nextLine();

                    System.out.print("Location: ");
                    String loc = sc.nextLine();

                    System.out.print("Address: ");
                    String addr = sc.nextLine();

                    System.out.print("Screens: ");
                    int screens = sc.nextInt();

                    addTheatre(app, new Theatre(tid, tname, loc, addr, screens));
                    break;

                case 3:
                    System.out.print("Show ID: ");
                    int sid = sc.nextInt();

                    System.out.print("Movie ID: ");
                    int smid = sc.nextInt();

                    System.out.print("Theatre ID: ");
                    int stid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Date: ");
                    String date = sc.nextLine();

                    System.out.print("Time: ");
                    String time = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Seats (Max 100): ");
                    int seats = sc.nextInt();

                    // ✅ Seat limit validation
                    if (seats <= 0 || seats > 100) {
                        System.out.println("❌ Invalid seat count! Max allowed is 100.");
                        break;
                    }

                    // ✅ Validate Movie & Theatre existence
                    if (!app.isValidMovie(smid)) {
                        System.out.println("❌ Movie ID not found!");
                        break;
                    }

                    if (!app.isValidTheatre(stid)) {
                        System.out.println("❌ Theatre ID not found!");
                        break;
                    }

                    addShow(app, new Show(sid, smid, stid, date, time, price, seats));
                    break;

                case 4:
                    viewMovies(app);
                    break;

                case 5:
                    viewShows(app);
                    break;

                case 6:
                    viewTheatres(app);
                    break;

                case 7:
                    viewReports();
                    break;

                case 8:
                    System.out.println("Admin Logged out!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- ADD METHODS ----------------

    public void addMovie(MovieTicketApp app, Movie movie) {
        try {
            Field f = MovieTicketApp.class.getDeclaredField("movies");
            Field c = MovieTicketApp.class.getDeclaredField("movieCount");

            f.setAccessible(true);
            c.setAccessible(true);

            Movie[] arr = (Movie[]) f.get(app);
            int count = c.getInt(app);

            if (count >= arr.length) {
                System.out.println("❌ Movie storage full!");
                return;
            }

            arr[count] = movie;
            c.setInt(app, count + 1);

            System.out.println("Movie Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void addTheatre(MovieTicketApp app, Theatre theatre) {
        try {
            Field f = MovieTicketApp.class.getDeclaredField("theatres");
            Field c = MovieTicketApp.class.getDeclaredField("theatreCount");

            f.setAccessible(true);
            c.setAccessible(true);

            Theatre[] arr = (Theatre[]) f.get(app);
            int count = c.getInt(app);

            if (count >= arr.length) {
                System.out.println("❌ Theatre storage full!");
                return;
            }

            arr[count] = theatre;
            c.setInt(app, count + 1);

            System.out.println("Theatre Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void addShow(MovieTicketApp app, Show show) {
        try {
            Field f = MovieTicketApp.class.getDeclaredField("shows");
            Field c = MovieTicketApp.class.getDeclaredField("showCount");

            f.setAccessible(true);
            c.setAccessible(true);

            Show[] arr = (Show[]) f.get(app);
            int count = c.getInt(app);

            if (count >= arr.length) {
                System.out.println("❌ Show storage full!");
                return;
            }

            arr[count] = show;
            c.setInt(app, count + 1);

            System.out.println("Show Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------- VIEW ----------------

    public void viewMovies(MovieTicketApp app) {
        app.viewMovies();
    }

    public void viewShows(MovieTicketApp app) {
        app.viewShows();
    }

    public void viewTheatres(MovieTicketApp app) {
        app.viewTheatres();
    }

    // ---------------- REPORT ----------------

    @Override
    public void viewReports() {
        System.out.println("\n===== BOOKING REPORT =====");
        MovieTicketApp.showBookingHistory();
    }

    // ---------------- REQUIRED METHODS ----------------

    @Override
    public void manageMovies() {
        System.out.println("Use Admin Menu to manage movies.");
    }

    @Override
    public void manageTheatres() {
        System.out.println("Use Admin Menu to manage theatres.");
    }

    @Override
    public void manageShows() {
        System.out.println("Use Admin Menu to manage shows.");
    }

    @Override
    public void displayProfile() {
        System.out.println("\n== ADMIN PROFILE ==");
        System.out.println("ID: " + userId);
        System.out.println("Username: " + username);
        System.out.println("Level: " + adminLevel);
    }

    @Override
    public boolean validateLogin() {
        return true;
    }

    public String getAdminLevel() {
        return adminLevel;
    }
}
