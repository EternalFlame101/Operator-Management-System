package nz.ac.auckland.se281;

// Class representing a private review, extending the abstract Review class
public class PrivateReview extends Review {
  // Fields to store the reviewer's email, follow-up request status, and operator's response
  private String email;
  private boolean followUpRequested;
  private String operatorResponse;

  // Constructor to initialize the private review with its details
  public PrivateReview(
      String id,
      String reviewerName,
      String email,
      int rating,
      String reviewText,
      boolean followUpRequested) {
    super(id, reviewerName, rating, reviewText); // Call the superclass constructor
    this.email = email; // Set the reviewer's email
    this.followUpRequested = followUpRequested; // Set the follow-up request status
    this.operatorResponse = "-"; // Initialize the operator's response as "-"
  }

  // Getter method to retrieve the reviewer's email
  public String getEmail() {
    return email;
  }

  // Getter method to check if follow-up is requested
  public boolean isFollowUpRequested() {
    return followUpRequested;
  }

  // Getter method to retrieve the operator's response
  public String getOperatorResponse() {
    return operatorResponse;
  }

  // Setter method to update the operator's response
  public void setOperatorResponse(String operatorResponse) {
    this.operatorResponse = operatorResponse;
  }

  // Override the toString method to provide a custom string representation of the review
  @Override
  public String toString() {
    if (followUpRequested && operatorResponse.equals("-")) {
      return super.toString() + " Need to email '" + email + "' for follow-up.";
    } else {
      return super.toString() + " Response: " + operatorResponse;
    }
  }
}
