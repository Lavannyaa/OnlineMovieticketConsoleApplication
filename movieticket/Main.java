package movieticket;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MovieTicketApp app = new MovieTicketApp();

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Register");
            System.out.println("2. Login as User");
            System.out.println("3. Login as Admin");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // ✅ REGISTER
                case 1:
                    app.registerUser(scanner);
                    break;

                // ✅ USER LOGIN
                case 2:
                    app.userLogin(scanner);

                    while (true) {
                        System.out.println("\n===== USER MENU =====");
                        System.out.println("4. View Movies");
                        System.out.println("5. View Theatres");
                        System.out.println("6. View Shows");
                        System.out.println("7. Book Tickets");
                        System.out.println("8. View Booking History");
                        System.out.println("9. Make Payment");
                        System.out.println("10. Add Review");
                        System.out.println("11. Logout");
                        System.out.print("Enter choice: ");

                        int userChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (userChoice) {
                            case 4: app.viewMovies(); break;
                            case 5: app.viewTheatres(); break;
                            case 6: app.viewShows(); break;
                            case 7: app.bookTickets(scanner); break;
                            case 8: app.viewBookingHistory(); break;
                            case 9: app.makePayment(scanner); break;
                            case 10: app.addReview(scanner); break;
                            case 11:
                                System.out.println("User Logged out!");
                                break;
                            default:
                                System.out.println("Invalid choice!");
                        }

                        if (userChoice == 11) break;
                    }
                    break;

                // ✅ ADMIN LOGIN (FIXED)
                case 3:
    System.out.print("Admin Username: ");
    String aUser = scanner.nextLine();

    System.out.print("Admin Password: ");
    String aPass = scanner.nextLine();

    if (aUser.equals("admin") && aPass.equals("admin123")) {

        System.out.println("Admin Login Successful!");

        Admin admin = new Admin(1, "admin", "admin123", "admin@gmail.com");
        admin.adminMenu(app, scanner);

    } else {
        System.out.println("❌ Invalid Admin Credentials!");
    }
    break;
                   
                // ✅ EXIT
                case 4:
                    System.out.println("Thank you for using Movie Ticket System!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
