package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;
import java.util.ArrayList;
import java.util.List;

public class Activity {

  private String name;
  private ActivityType type;
  private String id;
  private String locationName;
  private List<Review> reviews;
  private int reviewCounter;

  public Activity(String name, ActivityType type, String id, String locationName) {
    this.name = name;
    this.type = type;
    this.id = id;
    this.locationName = locationName;
    this.reviews = new ArrayList<>();
    this.reviewCounter = 0;
  }

  public String getName() {
    return name;
  }

  public ActivityType getType() {
    return type;
  }

  public String getId() {
    return id;
  }

  public String getLocationName() {
    return locationName;
  }

  public List<Review> getReviews() {
    return reviews;
  }

  public void addReview(Review review) {
    reviews.add(review);
  }

  public int getReviewCounter() {
    return ++reviewCounter;
  }
}