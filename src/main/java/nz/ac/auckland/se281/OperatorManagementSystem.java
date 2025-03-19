package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.regex.Matcher;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  private ArrayList<Operator> operators;

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {
    this.operators = new ArrayList<>();
  }

  public void searchOperators(String keyword) {
    keyword = keyword.replaceAll("\\s+", " ").trim();

    boolean operatorFound = false;
    ArrayList<Operator> matchingOperators = new ArrayList<>();
    for (Operator operator : operators) {
      if (keyword.equals("*")) {
        matchingOperators.add(operator);
        operatorFound = true;
      } else if (operator.getName().toLowerCase().contains(keyword.toLowerCase())
          || operator.getLocation().toLowerCase().contains(keyword.toLowerCase())
          || operator.getId().toLowerCase().contains(keyword.toLowerCase())) {
        matchingOperators.add(operator);
        operatorFound = true;
      }
    }

    if (operatorFound == false && !keyword.equals("*")) {
      MessageCli.OPERATOR_NOT_FOUND.printMessage(keyword);
      return;
    } else if (matchingOperators.isEmpty()) {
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

    String operatorNameForAbbreviation = operatorName.replaceAll(
        "[^a-zA-Z' ]", "").trim().replaceAll("\\s+", " ");
    if (operatorNameForAbbreviation.isEmpty()
        || operatorNameForAbbreviation.length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(
          operatorName);
      return;
    }

    String locationAsString = locationFound.getFullName();
    String normalizedOperatorName = operatorName.toLowerCase();
    if (operators.stream().anyMatch(operator -> operator.getName()
            .toLowerCase().equals(normalizedOperatorName)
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

    for (String word : operatorNameForAbbreviation.split(" ")) {
      char firstLetter = word.charAt(0);
      locationAbbreviation += firstLetter;
    }

    locationAbbreviation += "-" + locationFound.getLocationAbbreviation()
        + "-00" + threeDigitNumberBase;

    Operator operator = new Operator(operatorName, locationAsString,
        locationAbbreviation);
    operators.add(operator);

    String escapedOperatorName = Matcher.quoteReplacement(operatorName);
    MessageCli.OPERATOR_CREATED.printMessage(
        escapedOperatorName, locationAbbreviation, locationAsString);
  }

  public void viewActivities(String operatorId) {
    // TODO implement
  }

  public void createActivity(String activityName, String activityType,
      String operatorId) {
    // TODO implement
  }

  public void searchActivities(String keyword) {
    // TODO implement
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
