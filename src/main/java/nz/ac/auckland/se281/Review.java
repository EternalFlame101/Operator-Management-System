package nz.ac.auckland.se281;

public abstract class Review {
  private String id;
  private String reviewerName;
  private int rating;
  private String reviewText;

  public Review(String id, String reviewerName, int rating, String reviewText) {
    this.id = id;
    this.reviewerName = reviewerName;
    this.rating = rating;
    this.reviewText = reviewText;
  }

  public String getId() {
    return id;
  }

  public String getReviewerName() {
    return reviewerName;
  }

  public int getRating() {
    return rating;
  }

  public String getReviewText() {
    return reviewText;
  }
}