package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class ExpertReview extends Review {
  private boolean recommended;
  private List<String> images;

  public ExpertReview(String id, String reviewerName, int rating, 
      String reviewText, boolean recommended) {
    super(id, reviewerName, rating, reviewText);
    this.recommended = recommended;
    this.images = new ArrayList<>();
  }

  public boolean isRecommended() {
    return recommended;
  }

  public List<String> getImages() {
    return images;
  }

  public void addImage(String imageName) {
    images.add(imageName);
  }

  @Override
  public String toString() {
    String result = super.toString() + " Recommended: ";
    if (recommended) {
      result += "Yes";
    } else {
      result += "No";
    }
    if (!images.isEmpty()) {
      result += " Images: " + String.join(", ", images);
    }
    return result;
  }
}