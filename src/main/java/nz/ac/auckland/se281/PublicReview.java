package nz.ac.auckland.se281;

public class PublicReview extends Review {
  private boolean isAnonymous;
  private boolean isEndorsed;

  public PublicReview(String id, String reviewerName, boolean isAnonymous, 
      int rating, String reviewText) {
    super(id, reviewerName, rating, reviewText);
    this.isAnonymous = isAnonymous;
    this.isEndorsed = false;
  }

  public boolean isAnonymous() {
    return isAnonymous;
  }

  public boolean isEndorsed() {
    return isEndorsed;
  }

  public void setEndorsed(boolean endorsed) {
    isEndorsed = endorsed;
  }
}