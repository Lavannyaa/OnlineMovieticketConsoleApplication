package movieticket;

class Movie {
    private int movieId;
    private String movieName;
    private String language;
    private String genre;
    private String director;
    private int duration;
    private double rating;

    // Constructor
    public Movie(int id, String name, String language, String genre, int duration) {
        this.movieId = id;
        this.movieName = name;
        this.language = language;
        this.genre = genre;
        this.duration = duration;
        this.rating = 0.0;
    }

    // Display method
    public void displayMovieInfo() {
        System.out.println("\n== MOVIE INFO ==");
        System.out.println("ID: " + movieId);
        System.out.println("Name: " + movieName);
        System.out.println("Genre: " + genre);
        System.out.println("Language: " + language);
        System.out.println("Duration: " + duration + " mins");
        System.out.println("Rating: " + rating + "/10");
        System.out.println("Director: " + director);
    }

    // Getters
    public int getMovieId() { return movieId; }
    public String getMovieName() { return movieName; }
    public String getGenre() { return genre; }
    public String getLanguage() { return language; }
    public double getRating() { return rating; }

    // Setters
    public void setRating(double rating) { this.rating = rating; }
    public void setDirector(String director) { this.director = director; }
}