package nz.ac.auckland.se281;

// Class representing a public review, extending the abstract Review class
public class PublicReview extends Review {
  // Fields to store whether the review is anonymous and whether it is endorsed
  private boolean isAnonymous;
  private boolean isEndorsed;

  // Constructor to initialize the public review with its details
  public PublicReview(
      String id, String reviewerName, boolean isAnonymous, int rating, String reviewText) {
    super(id, reviewerName, rating, reviewText); // Call the superclass constructor
    this.isAnonymous = isAnonymous; // Set whether the review is anonymous
    this.isEndorsed = false; // Initialize the review as not endorsed
  }

  // Getter method to check if the review is anonymous
  public boolean isAnonymous() {
    return isAnonymous;
  }

  // Getter method to check if the review is endorsed
  public boolean isEndorsed() {
    return isEndorsed;
  }

  // Setter method to update the endorsement status of the review
  public void setEndorsed(boolean endorsed) {
    isEndorsed = endorsed;
  }
}
