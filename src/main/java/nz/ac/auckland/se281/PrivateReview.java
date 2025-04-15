package nz.ac.auckland.se281;

public class PrivateReview extends Review {
  private String email;
  private boolean followUpRequested;
  private String operatorResponse;

  public PrivateReview(String id, String reviewerName, String email, 
      int rating, String reviewText, boolean followUpRequested) {
    super(id, reviewerName, rating, reviewText);
    this.email = email;
    this.followUpRequested = followUpRequested;
    this.operatorResponse = "-";
  }

  public String getEmail() {
    return email;
  }

  public boolean isFollowUpRequested() {
    return followUpRequested;
  }

  public String getOperatorResponse() {
    return operatorResponse;
  }

  public void setOperatorResponse(String operatorResponse) {
    this.operatorResponse = operatorResponse;
  }

  @Override
  public String toString() {
    if (followUpRequested && operatorResponse.equals("-")) {
      return super.toString() + " Need to email '" + email + "' for follow-up.";
    } else {
      return super.toString() + " Response: " + operatorResponse;
    }
  }
}