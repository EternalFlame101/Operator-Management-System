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
    // Normalize the keyword by removing extra spaces and trimming
    keyword = keyword.replaceAll("\\s+", " ").trim();

    // Initialize a list to store matching operators
    ArrayList<Operator> matchingOperators = new ArrayList<>();
    
    // Iterate through all operators to find matches
    for (Operator operator : operators) {
        if (keyword.equals("*")) {
            // Add all operators if the keyword is "*"
            matchingOperators.add(operator);
        } else if (operator.getName().toLowerCase().contains(keyword.toLowerCase())
                || operator.getLocation().toLowerCase().contains(keyword.toLowerCase())
                || operator.getId().toLowerCase().contains(keyword.toLowerCase())) {
            // Add the operator if it matches the keyword
            matchingOperators.add(operator);
        }
    }

    // Check if no matching operators were found
    if (matchingOperators.isEmpty()) {
        // Print a message indicating no operators were found
        MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    } else if (matchingOperators.size() == 1) {
        // Print a message indicating one operator was found
        MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
        Operator operator = matchingOperators.get(0);
        // Print the details of the single matching operator
        MessageCli.OPERATOR_ENTRY.printMessage(
            operator.getName(), operator.getId(), operator.getLocation());
    } else {
        // Print a message indicating multiple operators were found
        MessageCli.OPERATORS_FOUND.printMessage(
            "are", String.valueOf(matchingOperators.size()), "s", ":");
        // Print the details of each matching operator
        for (Operator operator : matchingOperators) {
            MessageCli.OPERATOR_ENTRY.printMessage(
                operator.getName(), operator.getId(), operator.getLocation());
        }
    }
  }

  public void createOperator(String operatorName, String location) {
    // Convert the location string to a Location object
    Location locationFound = Location.fromString(location);
    String locationAbbreviation = "";

    // Validate the operator name
    if (operatorName.trim().length() < 3 || operatorName == null) {
        // Print a message indicating the operator name is invalid
        MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
        return; // Exit the method
    }

    // Validate the location
    if (location.length() == 0 || location == null || Location.fromString(location) == null) {
        // Print a message indicating the location is invalid
        MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
        return; // Exit the method
    }

    // Check if the operator name is empty or too short
    if (operatorName.isEmpty() || operatorName.length() < 3) {
        // Print a message indicating the operator name is invalid
        MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
        return; // Exit the method
    }

    // Get the full name of the location
    String locationAsString = locationFound.getFullName();

    // Check if an operator with the same name and location already exists
    if (operators.stream().anyMatch(operator -> operator.getName()
            .toLowerCase().equals(operatorName.toLowerCase())
        && operator.getLocation().equals(locationAsString))) {
        // Print a message indicating the operator already exists in the same location
        MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION
            .printMessage(operatorName, locationAsString);
        return; // Exit the method
    }

    // Generate a unique three-digit number for the operator based on the location
    int threeDigitNumberBase = 1;
    for (Operator operator : operators) {
        if (operator.getLocation().contains(locationAsString)) {
            threeDigitNumberBase++;
        }
    }

    // Generate the location abbreviation using the first letters of the operator name
    for (String word : operatorName.split(" ")) {
        char firstLetter = word.charAt(0);
        locationAbbreviation += firstLetter;
    }

    // Append the location abbreviation and the unique three-digit number
    locationAbbreviation += "-" + locationFound.getLocationAbbreviation()
        + "-" + String.format("%03d", threeDigitNumberBase);

    // Create a new Operator object with the provided details
    Operator operator = new Operator(operatorName, locationAsString, locationAbbreviation);
    operators.add(operator); // Add the operator to the list

    // Print a message indicating the operator has been created
    MessageCli.OPERATOR_CREATED.printMessage(
        operatorName, locationAbbreviation, locationAsString);
  }

  public void viewActivities(String operatorId) {
    // Initialize a variable to store the target operator
    Operator activityOperator = null;

    // Search for the operator by its ID
    for (Operator operator : operators) {
      if (operator.getId().equals(operatorId)) {
        activityOperator = operator; // Assign the operator
        break; // Exit the loop once the operator is found
      }
    }

    // Check if the operator was not found
    if (activityOperator == null) {
      // Print a message indicating the operator was not found
      MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
      return; // Exit the method
    }

    // Find all activities associated with the operator
    ArrayList<Activity> matchingActivities = new ArrayList<>();
    for (Activity activity : activities) {
      if (activity.getId().startsWith(operatorId)) {
        matchingActivities.add(activity); // Add matching activity to the list
      }
    }

    // Check if no activities were found
    if (matchingActivities.isEmpty()) {
      // Print a message indicating no activities were found
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else {
      // Determine the verb and pluralization based on the number of matches
      String verb;
      String plural;

      if (matchingActivities.size() == 1) {
        verb = "is";
        plural = "y";
      } else {
        verb = "are";
        plural = "ies";
      }

      // Print a message indicating the number of matching activities
      MessageCli.ACTIVITIES_FOUND.printMessage(
          verb, String.valueOf(matchingActivities.size()), plural, ":"
      );

      // Print details of each matching activity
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
    // Validate the activity name
    if (activityName == null || activityName.trim().length() < 3) {
        // Print a message indicating the activity name is invalid
        MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
        return; // Exit the method
    }

    // Find the operator by its ID
    Operator activityOperator = null;
    for (Operator operator : operators) {
        if (operator.getId().equals(operatorId)) {
            activityOperator = operator; // Assign the operator
            break; // Exit the loop once the operator is found
        }
    }

    // Check if the operator was not found
    if (activityOperator == null) {
        // Print a message indicating the operator ID is invalid
        MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
        return; // Exit the method
    }

    // Convert the activity type from string to enum
    ActivityType type = ActivityType.fromString(activityType);

    // Generate a unique activity ID based on the operator ID and activity count
    int activityCount = activityOperator.getActivities().size() + 1;
    String activityId = operatorId + "-" + String.format("%03d", activityCount);

    // Create a new Activity object with the provided details
    Activity activity = new Activity(activityName, type, activityId, 
        activityOperator.getName());

    // Add the activity to the operator and the global activities list
    activityOperator.addActivity(activity);
    activities.add(activity);

    // Print a message indicating the activity has been created
    MessageCli.ACTIVITY_CREATED.printMessage(
        activityName,
        activityId,
        type.toString(),
        activityOperator.getName()
    );
  }

  public void searchActivities(String keyword) {
    // Normalize the keyword by removing extra spaces and trimming
    keyword = keyword.replaceAll("\\s+", " ").trim();
    ArrayList<Activity> matchingActivities = new ArrayList<>();

    // Iterate through all activities to find matches
    for (Activity activity : activities) {
      // Split the activity ID to extract the location abbreviation
      String[] parts = activity.getId().split("-");
      String locationAbbreviation = parts[1];

      // Get the location object from the abbreviation
      Location location = Location.fromString(locationAbbreviation);
      if (location == null) {
        continue; // Skip if the location is invalid
      }

      // Convert location details to lowercase for case-insensitive comparison
      String locationEnglish = location.getNameEnglish().toLowerCase();
      String locationTeReo = location.getNameTeReo().toLowerCase();
      String locationAbbreviationLower = location.getLocationAbbreviation().toLowerCase();

      // Check if the activity matches the keyword
      if (keyword.equals("*")
          || activity.getType() == ActivityType.fromString(keyword)
          || activity.getName().toLowerCase().contains(keyword.toLowerCase())
          || activity.getId().toLowerCase().contains(keyword.toLowerCase())
          || locationEnglish.contains(keyword.toLowerCase())
          || locationTeReo.contains(keyword.toLowerCase())
          || locationAbbreviationLower.contains(keyword.toLowerCase())) {
        matchingActivities.add(activity); // Add matching activity to the list
      }
    }

    // Check if no matching activities were found
    if (matchingActivities.isEmpty()) {
      // Print a message indicating no activities were found
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else {
      // Determine the verb and pluralization based on the number of matches
      String verb;
      String plural;

      if (matchingActivities.size() == 1) {
        verb = "is";
        plural = "y";
      } else {
        verb = "are";
        plural = "ies";
      }

      // Print a message indicating the number of matching activities
      MessageCli.ACTIVITIES_FOUND.printMessage(
          verb, String.valueOf(matchingActivities.size()), plural, ":");

      // Print details of each matching activity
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
    // Initialize a variable to store the target activity
    Activity activity = null;

    // Search for the activity by its ID
    for (Activity act : activities) {
      if (act.getId().equals(activityId)) {
        activity = act; // Assign the activity
        break; // Exit the loop once the activity is found
      }
    }

    // Check if the activity was not found
    if (activity == null) {
      // Print a message indicating the activity ID is invalid
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return; // Exit the method
    }

    // Extract review details from the options array
    String reviewerName = options[0];
    boolean isAnonymous = options[1].equals("y");
    int rating = Integer.parseInt(options[2]);
    String reviewText = options[3];

    // Ensure the rating is within the valid range (1 to 5)
    if (rating < 1) {
      rating = 1;
    } else if (rating > 5) {
      rating = 5;
    }

    // Generate a unique review ID based on the activity ID and review counter
    String reviewId = activityId + "-R" + activity.getReviewCounter();

    // Create a new PublicReview object with the provided details
    PublicReview review = new PublicReview(reviewId, reviewerName, isAnonymous, 
        rating, reviewText);

    // Add the review to the activity
    activity.addReview(review);

    // Print a message indicating the public review has been added
    MessageCli.REVIEW_ADDED.printMessage("Public", reviewId, activity.getName());
  }

  public void addPrivateReview(String activityId, String[] options) {
    // Initialize a variable to store the target activity
    Activity activity = null;

    // Search for the activity by its ID
    for (Activity act : activities) {
      if (act.getId().equals(activityId)) {
        activity = act; // Assign the activity
        break; // Exit the loop once the activity is found
      }
    }

    // Check if the activity was not found
    if (activity == null) {
      // Print a message indicating the activity ID is invalid
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return; // Exit the method
    }

    // Extract review details from the options array
    String reviewerName = options[0];
    String email = options[1];
    int rating = Integer.parseInt(options[2]);
    String reviewText = options[3];
    boolean followUpRequested = options[4].equals("y");

    // Ensure the rating is within the valid range (1 to 5)
    if (rating < 1) {
      rating = 1;
    } else if (rating > 5) {
      rating = 5;
    }

    // Generate a unique review ID based on the activity ID and review counter
    String reviewId = activityId + "-R" + activity.getReviewCounter();

    // Create a new PrivateReview object with the provided details
    PrivateReview review = new PrivateReview(reviewId, reviewerName, email, 
        rating, reviewText, followUpRequested);

    // Add the review to the activity
    activity.addReview(review);

    // Print a message indicating the private review has been added
    MessageCli.REVIEW_ADDED.printMessage("Private", reviewId, activity.getName());
  }

  public void addExpertReview(String activityId, String[] options) {
    // Initialize a variable to store the target activity
    Activity activity = null;

    // Search for the activity by its ID
    for (Activity act : activities) {
      if (act.getId().equals(activityId)) {
        activity = act; // Assign the activity
        break; // Exit the loop once the activity is found
      }
    }

    // Check if the activity was not found
    if (activity == null) {
      // Print a message indicating the activity ID is invalid
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return; // Exit the method
    }

    // Extract review details from the options array
    String reviewerName = options[0];
    int rating = Integer.parseInt(options[1]);
    String reviewText = options[2];
    boolean recommended = options[3].equals("y");

    // Ensure the rating is within the valid range (1 to 5)
    if (rating < 1) {
      rating = 1;
    } else if (rating > 5) {
      rating = 5;
    }

    // Generate a unique review ID based on the activity ID and review counter
    String reviewId = activityId + "-R" + activity.getReviewCounter();

    // Create a new ExpertReview object with the provided details
    ExpertReview review = new ExpertReview(reviewId, reviewerName, rating, 
        reviewText, recommended);

    // Add the review to the activity
    activity.addReview(review);

    // Print a message indicating the expert review has been added
    MessageCli.REVIEW_ADDED.printMessage("Expert", reviewId, activity.getName());
  }

  public void displayReviews(String activityId) {
    // Initialize a variable to store the target activity
    Activity activity = null;

    // Search for the activity by its ID
    for (Activity act : activities) {
      if (act.getId().equals(activityId)) {
        activity = act; // Assign the activity
        break; // Exit the loop once the activity is found
      }
    }

    // Check if the activity was not found
    if (activity == null) {
      // Print a message indicating the activity was not found
      MessageCli.REVIEW_NOT_FOUND.printMessage(activityId);
      return; // Exit the method
    }

    // Retrieve the list of reviews for the activity
    List<Review> reviews = activity.getReviews();
    int reviewCount = reviews.size(); // Get the number of reviews

    // Check if there are no reviews for the activity
    if (reviewCount == 0) {
      // Print a message indicating no reviews were found
      MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", activity.getName());
    } else {
      // Determine the verb and pluralization based on the review count
      String verb;
      String plural = "";
      
      if (reviewCount == 1) {
        verb = "is";
      } else {
        verb = "are";
        plural = "ies";
      }

      // Print a message indicating the number of reviews found
      MessageCli.REVIEWS_FOUND.printMessage(verb, String.valueOf(reviewCount), 
          plural, activity.getName());

      // Iterate through each review and display its details
      for (Review review : reviews) {
        String reviewerName = review.getReviewerName();

        // Check if the review is a public review and if it is anonymous
        if (review instanceof PublicReview) {
          PublicReview publicReview = (PublicReview) review;
          if (publicReview.isAnonymous()) {
            reviewerName = "Anonymous"; // Set the reviewer name to "Anonymous"
          }
        }

        // Determine the type of the review
        String reviewType = "";

        if (review instanceof PublicReview) {
          reviewType = "Public";
        } else if (review instanceof PrivateReview) {
          reviewType = "Private";
        } else if (review instanceof ExpertReview) {
          reviewType = "Expert";
        }

        // Print the review's header information
        MessageCli.REVIEW_ENTRY_HEADER.printMessage(
            String.valueOf(review.getRating()),
            "5", 
            reviewType,
            review.getId(),
            reviewerName
        );

        // Print the review's text
        MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(review.getReviewText());

        // Handle additional details based on the review type
        if (review instanceof PublicReview) {
          PublicReview publicReview = (PublicReview) review;
          if (publicReview.isEndorsed()) {
            // Print a message indicating the review is endorsed
            MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
          }
        } else if (review instanceof PrivateReview) {
          PrivateReview privateReview = (PrivateReview) review;
          if (privateReview.isFollowUpRequested() 
              && privateReview.getOperatorResponse().equals("-")) {
            // Print a message indicating follow-up is requested
            MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(privateReview.getEmail());
          } else {
            // Print a message indicating the review has been resolved
            MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(
                privateReview.getOperatorResponse());
          }
        } else if (review instanceof ExpertReview) {
          ExpertReview expertReview = (ExpertReview) review;
          if (expertReview.isRecommended()) {
            // Print a message indicating the review is recommended
            MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
          }
          if (!expertReview.getImages().isEmpty()) {
            // Print a message listing the images associated with the review
            MessageCli.REVIEW_ENTRY_IMAGES.printMessage(String.join(",", 
                expertReview.getImages()));
          }
        }
      }
    }
  }

  public void endorseReview(String reviewId) {
    // Initialize a variable to store the target review
    Review targetReview = null;

    // Search for the review by iterating through all activities and their reviews
    for (Activity activity : activities) {
      for (Review review : activity.getReviews()) {
        if (review.getId().equals(reviewId)) {
          targetReview = review; // Assign the review to the target
          break; // Exit the loop once the review is found
        }
      }

      if (targetReview != null) {
        break; // Exit the outer loop if the review is found
      }
    }

    // Check if the review was not found
    if (targetReview == null) {
      // Print a message indicating the review was not found
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return; // Exit the method
    }

    // Check if the review is not a public review
    if (!(targetReview instanceof PublicReview)) {
      // Print a message indicating the review cannot be endorsed
      MessageCli.REVIEW_NOT_ENDORSED.printMessage(reviewId);
      return; // Exit the method
    }

    // Cast the target review to a PublicReview and set it as endorsed
    PublicReview publicReview = (PublicReview) targetReview;
    publicReview.setEndorsed(true);

    // Print a message indicating the review has been endorsed
    MessageCli.REVIEW_ENDORSED.printMessage(reviewId);
  }

  public void resolveReview(String reviewId, String response) {
    // Initialize a variable to store the target review
    Review targetReview = null;

    // Search for the review by iterating through all activities and their reviews
    for (Activity activity : activities) {
      for (Review review : activity.getReviews()) {
        if (review.getId().equals(reviewId)) {
          targetReview = review; // Assign the review to the target
          break; // Exit the loop once the review is found
        }
      }

      if (targetReview != null) {
        break; // Exit the outer loop if the review is found
      }
    }

    // Check if the review was not found
    if (targetReview == null) {
      // Print a message indicating the review was not found
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return; // Exit the method
    }

    // Check if the review is not a private review
    if (!(targetReview instanceof PrivateReview)) {
      // Print a message indicating the review cannot be resolved
      MessageCli.REVIEW_NOT_RESOLVED.printMessage(reviewId);
      return; // Exit the method
    }

    // Cast the target review to a PrivateReview and set the operator's response
    PrivateReview privateReview = (PrivateReview) targetReview;
    privateReview.setOperatorResponse(response);

    // Print a message indicating the review has been resolved
    MessageCli.REVIEW_RESOLVED.printMessage(reviewId);
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // Initialize variables to store the activity and review
    Activity activity = null;
    Review review = null;

    // Search for the activity and review by ID
    for (Activity act : activities) {
      for (Review rev : act.getReviews()) {
        if (rev.getId().equals(reviewId)) {
          activity = act; // Assign the activity
          review = rev;   // Assign the review
          break;          // Exit the loop once found
        }
      }
    }

    // Check if the activity or review was not found
    if (activity == null || review == null) {
      // Print a message indicating the review was not found
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return; // Exit the method
    }

    // Check if the review is not an expert review
    if (!(review instanceof ExpertReview)) {
      // Print a message indicating the review is not an expert review
      MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(reviewId);
      return; // Exit the method
    }

    // Cast the review to an ExpertReview and add the image
    ExpertReview privateReview = (ExpertReview) review;
    privateReview.addImage(imageName);

    // Print a message indicating the image has been added
    MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId);
  }

  public void displayTopActivities() {
    // Iterate through all locations defined in the `Types.Location` enum
    for (Types.Location location : Types.Location.values()) {
      // Initialize variables to track the top activity and its highest average rating for the current location
      Activity topActivity = null;
      double highestAverageRating = 0;

      // Iterate through all activities
      for (Activity activity : activities) {
        // Split the activity ID to extract the location abbreviation
        String[] parts = activity.getId().split("-");
        String locationAbbreviation = parts[1];

        // Check if the activity belongs to the current location
        if (locationAbbreviation.equals(location.getLocationAbbreviation())) {
          // Initialize variables to calculate the average rating
          double totalRating = 0;
          int reviewCount = 0;

          // Iterate through all reviews of the activity
          for (Review review : activity.getReviews()) {
            // Only consider public and expert reviews for the average rating
            if (review instanceof PublicReview || review instanceof ExpertReview) {
              totalRating += review.getRating(); // Add the review's rating to the total
              reviewCount++; // Increment the count of reviews
            }
          }

          // Calculate the average rating if there are reviews
          double averageRating;
          if (reviewCount > 0) {
            averageRating = totalRating / reviewCount;
          } else {
            averageRating = 0; // Default to 0 if there are no reviews
          }

          // Update the top activity if the current activity has a higher average rating
          if (averageRating > highestAverageRating) {
            highestAverageRating = averageRating;
            topActivity = activity;
          }
        }
      }

      // Check if no top activity was found for the current location
      if (topActivity == null) {
        // Print a message indicating no reviewed activities for the location
        MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.getFullName());
      } else {
        // Print the top activity's details, including its name and average rating
        MessageCli.TOP_ACTIVITY.printMessage(
            location.getFullName(), topActivity.getName(), 
            String.format("%.1f", highestAverageRating) // Format the average rating to one decimal place
        );
      }
    }
  }
}
