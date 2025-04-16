package nz.ac.auckland.se281;

// Abstract class representing a review
public abstract class Review {
  // Fields to store the review's ID, reviewer's name, rating, and review text
  private String id;
  private String reviewerName;
  private int rating;
  private String reviewText;

  // Constructor to initialize the review with its details
  public Review(String id, String reviewerName, int rating, String reviewText) {
    this.id = id; // Set the review's ID
    this.reviewerName = reviewerName; // Set the reviewer's name
    this.rating = rating; // Set the review's rating
    this.reviewText = reviewText; // Set the review's text
  }

  // Getter method to retrieve the review's ID
  public String getId() {
    return id;
  }

  // Getter method to retrieve the reviewer's name
  public String getReviewerName() {
    return reviewerName;
  }

  // Getter method to retrieve the review's rating
  public int getRating() {
    return rating;
  }

  // Getter method to retrieve the review's text
  public String getReviewText() {
    return reviewText;
  }
}
