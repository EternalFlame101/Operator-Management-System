package nz.ac.auckland.se281;

import java.util.ArrayList;

import nz.ac.auckland.se281.Types.ActivityType;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  private ArrayList<Operator> operators;
  
  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {
    this.operators = new ArrayList<>();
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
    Operator ActivityOperator = null;
    for (Operator operator : operators) {
        if (operator.getId().equals(operatorId)) {
            ActivityOperator = operator;
            break;
        }
    }

    if (ActivityOperator == null) {
      MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
      return;
    }

    if (ActivityOperator.getActivities().isEmpty()) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else if (ActivityOperator.getActivities().size() == 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage(
        "are", String.valueOf(ActivityOperator.getActivities().size()), "y", ":");
      for (Activity activity : ActivityOperator.getActivities()) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            activity.getName(), activity.getId(), activity.getType().getName(),
            activity.getLocationName());
      } 
    } else if (ActivityOperator.getActivities().size() > 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage(
          "are", String.valueOf(ActivityOperator.getActivities().size()), "ies", ":");
      for (Activity activity : ActivityOperator.getActivities()) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            activity.getName(), activity.getId(), activity.getType().getName(),
            activity.getLocationName());
      }
    }
  }

  public void createActivity(String activityName, String activityType,
      String operatorId) {
    
    if (activityName == null || activityName.trim().length() < 3) {
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(
          activityName);
      return;
    }

    Operator ActivityOperator = null;
    for (Operator operator : operators) {
        if (operator.getId().equals(operatorId)) {
            ActivityOperator = operator;
            break;
        }
    }

    if (ActivityOperator == null) {
        MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
        return;
    }

    ActivityType type = ActivityType.fromString(activityType);

    int threeDigitNumberBase = 1;
    for (Operator operator : operators) {
      if (operator.getId().contains(operatorId)) {
        threeDigitNumberBase = operator.getActivities().size() + 1;
        break;
      }
    }

    String activityId = operatorId + "-" + String.format("%03d", threeDigitNumberBase);

    Activity activity = new Activity(activityName, type, activityId, ActivityOperator.getName(), ActivityOperator.getLocation());
    ActivityOperator.addActivity(activity);

    MessageCli.ACTIVITY_CREATED.printMessage(
        activityName, activityId, activityType, ActivityOperator.getName());
  }

  public void searchActivities(String keyword) {
    keyword = keyword.replaceAll("\\s+", " ").trim();

    ArrayList<Activity> matchingActivities = new ArrayList<>();

    for (Operator operator : operators) {
      for (Activity activity : operator.getActivities()) {

          String locationName = activity.getId();
          String[] parts = locationName.split("-"); 
          String locationAbb = parts[1];

          Location location = Location.fromString(locationAbb);

          if (location == null) {
              continue; // Skip this activity if the location is invalid
          }

          String locationEnglish = location.getNameEnglish().toLowerCase();
          String locationTeReo = location.getNameTeReo().toLowerCase();
          String locationAbbreviation = location.getLocationAbbreviation().toLowerCase();

          if (keyword.equals("*")) {
              matchingActivities.add(activity);
          } else if (activity.getType() == ActivityType.fromString(keyword)
                  || activity.getName().toLowerCase().contains(keyword.toLowerCase())
                  || activity.getId().toLowerCase().contains(keyword.toLowerCase())
                  || locationEnglish.contains(keyword.toLowerCase())
                  || locationTeReo.contains(keyword.toLowerCase())
                  || locationAbbreviation.contains(keyword.toLowerCase())) {
              matchingActivities.add(activity);
          }
      }
  }

    if (matchingActivities.isEmpty()) {
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    } else if (matchingActivities.size() == 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage(
          "is", String.valueOf(matchingActivities.size()), "y", ":");
      Activity activity = matchingActivities.get(0);
      MessageCli.ACTIVITY_ENTRY.printMessage(
          activity.getName(), activity.getId(), activity.getType().getName(), 
          activity.getLocationName());
    } else if (matchingActivities.size() > 1) {
      MessageCli.ACTIVITIES_FOUND.printMessage(
          "are", String.valueOf(matchingActivities.size()), "ies", ":");
      for (Activity activity : matchingActivities) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            activity.getName(), activity.getId(), activity.getType().getName(), 
            activity.getLocationName());
      }
    }
  }

  public void addPublicReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addPrivateReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addExpertReview(String activityId, String[] options) {
    // TODO implement
  }

  public void displayReviews(String activityId) {
    // TODO implement
  }

  public void endorseReview(String reviewId) {
    // TODO implement
  }

  public void resolveReview(String reviewId, String response) {
    // TODO implement
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // TODO implement
  }

  public void displayTopActivities() {
    // TODO implement
  }
}
