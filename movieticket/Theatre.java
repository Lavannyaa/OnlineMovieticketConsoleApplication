package movieticket;

class Theatre {
    private int theatreId;
    private String theatreName;
    private String location;
    private String address;
    private String phoneNumber;
    private int totalScreens;

    // Constructor
    public Theatre(int id, String name, String location, String address, int screens) {
        this.theatreId = id;
        this.theatreName = name;
        this.location = location;
        this.address = address;
        this.totalScreens = screens;
    }

    // Display method
    public void displayTheatreInfo() {
        System.out.println("\n== THEATRE INFO ==");
        System.out.println("ID: " + theatreId);
        System.out.println("Name: " + theatreName);
        System.out.println("Location: " + location);
        System.out.println("Address: " + address);
        System.out.println("Screens: " + totalScreens);
        System.out.println("Phone: " + phoneNumber);
    }

    // Getters
    public int getTheatreId() { return theatreId; }
    public String getTheatreName() { return theatreName; }
    public String getLocation() { return location; }

    // Setter
    public void setPhoneNumber(String phone) { 
        this.phoneNumber = phone; 
    }
}