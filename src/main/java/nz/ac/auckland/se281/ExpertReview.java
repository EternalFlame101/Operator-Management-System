package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

// Class representing an expert review, extending the abstract Review class
public class ExpertReview extends Review {
  // Fields to store whether the review is recommended and the list of associated images
  private boolean recommended;
  private List<String> images;

  // Constructor to initialize the expert review with its details
  public ExpertReview(
      String id, String reviewerName, int rating, String reviewText, boolean recommended) {
    super(id, reviewerName, rating, reviewText); // Call the superclass constructor
    this.recommended = recommended; // Set whether the review is recommended
    this.images = new ArrayList<>(); // Initialize the list of images
  }

  // Getter method to check if the review is recommended
  public boolean isRecommended() {
    return recommended;
  }

  // Getter method to retrieve the list of images associated with the review
  public List<String> getImages() {
    return images;
  }

  // Method to add an image to the review's list of images
  public void addImage(String imageName) {
    images.add(imageName); // Add the image to the list
  }

  // Override the toString method to provide a custom string representation of the review
  @Override
  public String toString() {
    String result = super.toString() + " Recommended: ";
    if (recommended) {
      result += "Yes"; // Append "Yes" if the review is recommended
    } else {
      result += "No"; // Append "No" if the review is not recommended
    }
    if (!images.isEmpty()) {
      result += " Images: " + String.join(", ", images); // Append the list of images
    }
    return result; // Return the custom string representation
  }
}
