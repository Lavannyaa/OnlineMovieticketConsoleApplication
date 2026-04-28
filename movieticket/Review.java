package movieticket;
import java.util.Date;   
class Review {
    private int reviewId;
    private int customerId;
    private int movieId;
    private int rating;
    private String comment;
    private String reviewDate;
    
    public Review(int reviewId, int customerId, int movieId, int rating) {
        this.reviewId = reviewId;
        this.customerId = customerId;
        this.movieId = movieId;
        this.rating = rating;
        this.reviewDate = new Date().toString();
    }
    
    public void displayReview() {
        System.out.println("\n== MOVIE REVIEW ==");
        System.out.println("Review ID: " + reviewId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Movie ID: " + movieId);
        System.out.println("Rating: " + rating + "/10");
        System.out.println("Comment: " + comment);
        System.out.println("Date: " + reviewDate);
    }
    
    public void addComment(String comment) {
        this.comment = comment;
    }
    
    public int getReviewId() { return reviewId; }
    public int getCustomerId() { return customerId; }
    public int getMovieId() { return movieId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }
}
