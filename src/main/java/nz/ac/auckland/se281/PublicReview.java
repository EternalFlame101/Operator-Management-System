package nz.ac.auckland.se281;

public class PublicReview extends Review {
  private boolean isAnonymous;

  public PublicReview(String id, String reviewerName, boolean isAnonymous, int rating, String reviewText) {
    super(id, reviewerName, rating, reviewText);
    this.isAnonymous = isAnonymous;
  }

  public boolean isAnonymous() {
    return isAnonymous;
  }
}