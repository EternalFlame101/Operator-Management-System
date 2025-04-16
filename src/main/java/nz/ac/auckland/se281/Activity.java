package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;
import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {

  // Fields to store the activity's name, type, ID, location name, reviews, and review counter
  private String name;
  private ActivityType type;
  private String id;
  private String locationName;
  private List<Review> reviews;
  private int reviewCounter;

  // Constructor to initialize the activity with a name, type, ID, and location name
  public Activity(String name, ActivityType type, String id, String locationName) {
    this.name = name; // Set the activity's name
    this.type = type; // Set the activity's type
    this.id = id; // Set the activity's ID
    this.locationName = locationName; // Set the activity's location name
    this.reviews = new ArrayList<>(); // Initialize the list of reviews
    this.reviewCounter = 0; // Initialize the review counter
  }

  // Getter method to retrieve the activity's name
  public String getName() {
    return name;
  }

  // Getter method to retrieve the activity's type
  public ActivityType getType() {
    return type;
  }

  // Getter method to retrieve the activity's ID
  public String getId() {
    return id;
  }

  // Getter method to retrieve the activity's location name
  public String getLocationName() {
    return locationName;
  }

  // Getter method to retrieve the list of reviews associated with the activity
  public List<Review> getReviews() {
    return reviews;
  }

  // Method to add a review to the activity's list of reviews
  public void addReview(Review review) {
    reviews.add(review); // Add the review to the list
  }

  // Method to increment and retrieve the review counter
  public int getReviewCounter() {
    return ++reviewCounter; // Increment and return the review counter
  }
}
