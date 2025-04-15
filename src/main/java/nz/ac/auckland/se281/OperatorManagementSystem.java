package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;
import nz.ac.auckland.se281.Types.ActivityType;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  private ArrayList<Operator> operators;
  private ArrayList<Activity> activities;
  
  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {
    this.operators = new ArrayList<>();
    this.activities = new ArrayList<>();
  }

  public void searchOperators(String keyword) {
    keyword = keyword.replaceAll("\\s+", " ").trim();

    ArrayList<Operator> matchingOperators = new ArrayList<>();
    for (Operator operator : operators) {
      if (keyword.equals("*")) {
        matchingOperators.add(operator);
      } else if (operator.getName().toLowerCase().contains(keyword.toLowerCase())
          || operator.getLocation().toLowerCase().contains(keyword.toLowerCase())
          || operator.getId().toLowerCase().contains(keyword.toLowerCase())) {
        matchingOperators.add(operator);
      }
    }

    if (matchingOperators.isEmpty()) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    } else if (matchingOperators.size() == 1) {
      MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
      Operator operator = matchingOperators.get(0);
      MessageCli.OPERATOR_ENTRY.printMessage(
          operator.getName(), operator.getId(), operator.getLocation());
    } else if (matchingOperators.size() > 1) {
      MessageCli.OPERATORS_FOUND.printMessage(
          "are", String.valueOf(matchingOperators.size()), "s", ":");
      for (Operator operator : matchingOperators) {
        MessageCli.OPERATOR_ENTRY.printMessage(
            operator.getName(), operator.getId(), operator.getLocation());
      }
    }
  }

  public void createOperator(String operatorName, String location) {
    Location locationFound = Location.fromString(location);
    String locationAbbreviation = "";

    if (operatorName.trim().length() < 3 || operatorName == null) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(
          operatorName);
      return;
    }

    if (location.length() == 0 || location == null
        || Location.fromString(location) == null) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
      return;
    }

    if (operatorName.isEmpty()
        || operatorName.length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(
          operatorName);
      return;
    }

    String locationAsString = locationFound.getFullName();
    if (operators.stream().anyMatch(operator -> operator.getName()
            .toLowerCase().equals(operatorName.toLowerCase())
        && operator.getLocation().equals(locationAsString))) {
      MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION
          .printMessage(operatorName, locationAsString);
      return;
    }

    int threeDigitNumberBase = 1;
    for (Operator operator : operators) {
      if (operator.getLocation().contains(locationAsString)) {
        threeDigitNumberBase++;
      }
    }

    for (String word : operatorName.split(" ")) {
      char firstLetter = word.charAt(0);
      locationAbbreviation += firstLetter;
    }

    locationAbbreviation += "-" + locationFound.getLocationAbbreviation()
        + "-" + String.format("%03d", threeDigitNumberBase);

    Operator operator = new Operator(operatorName, locationAsString,
        locationAbbreviation);
    operators.add(operator);

    MessageCli.OPERATOR_CREATED.printMessage(
        operatorName, locationAbbreviation, locationAsString);
  }

  public void viewActivities(String operatorId) {
    Operator activityOperator = null;

    for (Operator operator : operators) {
      if (operator.getId().equals(operatorId)) {
        activityOperator = operator;
        break;
      }
    }

    if (activityOperator == null) {
      MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
      return;
    }

    ArrayList<Activity> matchingActivities = new ArrayList<>();
    for (Activity activity : activities) {
        if (activity.getId().startsWith(operatorId)) {
            matchingActivities.add(activity);
        }
    }

    if (matchingActivities.isEmpty()) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else {
      String verb;
      String plural;

      if (matchingActivities.size() == 1) {
        verb = "is";
        plural = "y";
      } else {
        verb = "are";
        plural = "ies";
      }

      MessageCli.ACTIVITIES_FOUND.printMessage(
          verb, String.valueOf(matchingActivities.size()), plural, ":"
      );

      for (Activity activity : matchingActivities) {
          MessageCli.ACTIVITY_ENTRY.printMessage(
              activity.getName(),
              activity.getId(),
              activity.getType().getName(),
              activity.getLocationName()
          );
      }
    }
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    if (activityName == null || activityName.trim().length() < 3) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
      return;
    }

    Operator activityOperator = null;
    for (Operator operator : operators) {
      if (operator.getId().equals(operatorId)) {
        activityOperator = operator;
        break;
      }
    }

    if (activityOperator == null) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
      return;
    }

    ActivityType type = ActivityType.fromString(activityType);

    int activityCount = activityOperator.getActivities().size() + 1;
    String activityId = operatorId + "-" + String.format("%03d", activityCount);

    Activity activity = new Activity(activityName, type, activityId, 
        activityOperator.getName());
    activityOperator.addActivity(activity);
    activities.add(activity);

    MessageCli.ACTIVITY_CREATED.printMessage(
        activityName,
        activityId,
        activityType,
        activityOperator.getName()
    );
  }

  public void searchActivities(String keyword) {
    keyword = keyword.replaceAll("\\s+", " ").trim();
    ArrayList<Activity> matchingActivities = new ArrayList<>();

    for (Activity activity : activities) {
      String[] parts = activity.getId().split("-");
      String locationAbbreviation = parts[1];

      Location location = Location.fromString(locationAbbreviation);
      if (location == null) {
        continue;
      }

      String locationEnglish = location.getNameEnglish().toLowerCase();
      String locationTeReo = location.getNameTeReo().toLowerCase();
      String locationAbbreviationLower = location.getLocationAbbreviation().toLowerCase();

      if (keyword.equals("*")
          || activity.getType() == ActivityType.fromString(keyword)
          || activity.getName().toLowerCase().contains(keyword.toLowerCase())
          || activity.getId().toLowerCase().contains(keyword.toLowerCase())
          || locationEnglish.contains(keyword.toLowerCase())
          || locationTeReo.contains(keyword.toLowerCase())
          || locationAbbreviationLower.contains(keyword.toLowerCase())) {
          matchingActivities.add(activity);
      }
    }

    if (matchingActivities.isEmpty()) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else {
      String verb;
      String plural;

      if (matchingActivities.size() == 1) {
        verb = "is";
        plural = "y";
      } else {
        verb = "are";
        plural = "ies";
      }

      MessageCli.ACTIVITIES_FOUND.printMessage(
          verb, String.valueOf(matchingActivities.size()), plural, ":");

      for (Activity activity : matchingActivities) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            activity.getName(),
            activity.getId(),
            activity.getType().getName(),
            activity.getLocationName()
        );
      }
    }
  }

  public void addPublicReview(String activityId, String[] options) {
    Activity activity = null;

    for (Activity act : activities) {
      if (act.getId().equals(activityId)) {
        activity = act;
        break;
      }
    }

    if (activity == null) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    String reviewerName = options[0];
    boolean isAnonymous = options[1].equals("y");
    int rating = Integer.parseInt(options[2]);
    String reviewText = options[3];

    if (rating < 1) {
      rating = 1;
    } else if (rating > 5) {
      rating = 5;
    }

    String reviewId = activityId + "-R" + activity.getReviewCounter();

    PublicReview review = new PublicReview(reviewId, reviewerName, isAnonymous, 
        rating, reviewText);
    activity.addReview(review);

    MessageCli.REVIEW_ADDED.printMessage("Public", reviewId, activity.getName());
  }

  public void addPrivateReview(String activityId, String[] options) {
    Activity activity = null;

    for (Activity act : activities) {
      if (act.getId().equals(activityId)) {
        activity = act;
        break;
      }
    }

    if (activity == null) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    String reviewerName = options[0];
    String email = options[1];
    int rating = Integer.parseInt(options[2]);
    String reviewText = options[3];
    boolean followUpRequested = options[4].equals("y");

    if (rating < 1) {
      rating = 1;
    } else if (rating > 5) {
      rating = 5;
    }

    String reviewId = activityId + "-R" + activity.getReviewCounter();

    PrivateReview review = new PrivateReview(reviewId, reviewerName, email, 
        rating, reviewText, followUpRequested);
    activity.addReview(review);

    MessageCli.REVIEW_ADDED.printMessage("Private", reviewId, activity.getName());
  }

  public void addExpertReview(String activityId, String[] options) {
    Activity activity = null;

    for (Activity act : activities) {
      if (act.getId().equals(activityId)) {
        activity = act;
        break;
      }
    }

    if (activity == null) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    String reviewerName = options[0];
    int rating = Integer.parseInt(options[1]);
    String reviewText = options[2];
    boolean recommended = options[3].equals("y");

    if (rating < 1) {
      rating = 1;
    } else if (rating > 5) {
      rating = 5;
    }

    String reviewId = activityId + "-R" + activity.getReviewCounter();

    ExpertReview review = new ExpertReview(reviewId, reviewerName, rating, 
        reviewText, recommended);
    activity.addReview(review);

    MessageCli.REVIEW_ADDED.printMessage("Expert", reviewId, activity.getName());
  }

  public void displayReviews(String activityId) {
    Activity activity = null;

    for (Activity act : activities) {
      if (act.getId().equals(activityId)) {
        activity = act;
        break;
      }
    }

    if (activity == null) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(activityId);
      return;
    }

    List<Review> reviews = activity.getReviews();
    int reviewCount = reviews.size();

    if (reviewCount == 0) {
      MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", activity.getName());
    } else {
      String verb;
      String plural = "";
      
      if (reviewCount == 1) {
        verb = "is";
      } else {
        verb = "are";
        plural = "ies";
      }

      MessageCli.REVIEWS_FOUND.printMessage(verb, String.valueOf(reviewCount), 
          plural, activity.getName());

      for (Review review : reviews) {
        String reviewerName = review.getReviewerName();

        if (review instanceof PublicReview) {
          PublicReview publicReview = (PublicReview) review;
          if (publicReview.isAnonymous()) {
            reviewerName = "Anonymous";
          }
        }

        String reviewType = "";

        if (review instanceof PublicReview) {
          reviewType = "Public";
        } else if (review instanceof PrivateReview) {
          reviewType = "Private";
        } else if (review instanceof ExpertReview) {
          reviewType = "Expert";
        }

        MessageCli.REVIEW_ENTRY_HEADER.printMessage(
            String.valueOf(review.getRating()),
            "5", 
            reviewType,
            review.getId(),
            reviewerName
        );

        MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(review.getReviewText());

        if (review instanceof PublicReview) {
          PublicReview publicReview = (PublicReview) review;
          if (publicReview.isEndorsed()) {
            MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
          }
        } else if (review instanceof PrivateReview) {
          PrivateReview privateReview = (PrivateReview) review;
          if (privateReview.isFollowUpRequested() 
              && privateReview.getOperatorResponse().equals("-")) {
            MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(privateReview.getEmail());
          } else {
            MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(
                privateReview.getOperatorResponse());
          }
        } else if (review instanceof ExpertReview) {
            ExpertReview expertReview = (ExpertReview) review;
            if (expertReview.isRecommended()) {
              MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
            }
            if (!expertReview.getImages().isEmpty()) {
              MessageCli.REVIEW_ENTRY_IMAGES.printMessage(String.join(",", 
                  expertReview.getImages()));
            }
        }
      }
    }
  }

  public void endorseReview(String reviewId) {
    Review targetReview = null;

    for (Activity activity : activities) {
      for (Review review : activity.getReviews()) {
        if (review.getId().equals(reviewId)) {
          targetReview = review;
          break;
        }
      }

      if (targetReview != null) {
        break;
      }
    }

    if (targetReview == null) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    if (!(targetReview instanceof PublicReview)) {
      MessageCli.REVIEW_NOT_ENDORSED.printMessage(reviewId);
      return;
    }

    PublicReview publicReview = (PublicReview) targetReview;
    publicReview.setEndorsed(true);

    MessageCli.REVIEW_ENDORSED.printMessage(reviewId);
  }

  public void resolveReview(String reviewId, String response) {
    Review targetReview = null;

    for (Activity activity : activities) {
      for (Review review : activity.getReviews()) {
        if (review.getId().equals(reviewId)) {
          targetReview = review;
          break;
        }
      }

      if (targetReview != null) {
        break;
      }
    }

    if (targetReview == null) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    if (!(targetReview instanceof PrivateReview)) {
      MessageCli.REVIEW_NOT_RESOLVED.printMessage(reviewId);
      return;
    }

    PrivateReview privateReview = (PrivateReview) targetReview;
    privateReview.setOperatorResponse(response);

    MessageCli.REVIEW_RESOLVED.printMessage(reviewId);
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    Activity activity = null;
    Review review = null;

    for (Activity act : activities) {
      for (Review rev : act.getReviews()) {
        if (rev.getId().equals(reviewId)) {
          activity = act;
          review = rev;
          break;
        }
      }
    }

    if (activity == null || review == null) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    if (!(review instanceof ExpertReview)) {
      MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(reviewId);
      return;
    }

    ExpertReview privateReview = (ExpertReview) review;
    privateReview.addImage(imageName);

    MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId);
  }

  public void displayTopActivities() {
    for (Types.Location location : Types.Location.values()) {
      Activity topActivity = null;
      double highestAverageRating = 0;

      for (Activity activity : activities) {
        String[] parts = activity.getId().split("-");
        String locationAbbreviation = parts[1];
        if (locationAbbreviation.equals(location.getLocationAbbreviation())) {
          double totalRating = 0;
          int reviewCount = 0;

          for (Review review : activity.getReviews()) {
            if (review instanceof PublicReview || review instanceof ExpertReview) {
              totalRating += review.getRating();
              reviewCount++;
            }
          }

          double averageRating;
          if (reviewCount > 0) {
              averageRating = totalRating / reviewCount;
          } else {
              averageRating = 0;
          }

          if (averageRating > highestAverageRating) {
            highestAverageRating = averageRating;
            topActivity = activity;
          }
        }
      }

      if (topActivity == null) {
        MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.getFullName());
      } else {
        MessageCli.TOP_ACTIVITY.printMessage(
            location.getFullName(), topActivity.getName(), 
            String.format("%.1f", highestAverageRating)
        );
      }
    }
  }
}
