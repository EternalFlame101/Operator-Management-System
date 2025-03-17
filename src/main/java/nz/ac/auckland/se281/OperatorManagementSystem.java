package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  private List<Operator> operators;

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {
    this.operators = new ArrayList<>();
  }

  private class Operator {
    private String name;
    private String location;
    private String id;

    public Operator(String name, String location, String id) {
      this.name = name;
      this.location = location;
      this.id = id;
    }

    public String getName() {
      return name;
    }

    public String getLocation() {
      return location;
    }

    public String getId() {
      return id;
    }
  }

  public void searchOperators(String keyword) {
    List<Operator> matchingOperators = new ArrayList<>();
    for (Operator operator : operators) {
      if (keyword.equals("*")) {
        matchingOperators.add(operator);
      } else if (operator.getName().contains(keyword) || operator.getLocation().contains(keyword)) {
        matchingOperators.add(operator);
      }
    }

    if (matchingOperators.isEmpty()) {
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    } else if (matchingOperators.size() == 1) {
      MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
      Operator operator = matchingOperators.get(0);
      MessageCli.OPERATOR_ENTRY.printMessage(operator.getName(), operator.getId(), operator.getLocation());
    } else {
      MessageCli.OPERATORS_FOUND.printMessage("are", String.valueOf(matchingOperators.size()), "s", ":");
      for (Operator operator : matchingOperators) {
        MessageCli.OPERATOR_ENTRY.printMessage(operator.getName(), operator.getId(), operator.getLocation());
      }
    }
  }

  public void createOperator(String operatorName, String location) {
    Location locationFound = Location.fromString(location);
    String locationAbbreviation = "";

    for (String word : operatorName.split(" ")) {
      char firstLetter = word.charAt(0);
      locationAbbreviation += firstLetter;
    }

    String locationAsString = locationFound.getFullName();

    int three_digit_number_base = 1;
    for (Operator operator : operators) {
      if (operator.getLocation().contains(locationAsString)) {
        three_digit_number_base++;
      }
    }

    locationAbbreviation += "-" + locationFound.getLocationAbbreviation() + "-00" + three_digit_number_base;

    if (operators.stream().anyMatch(operator -> operator.getName().equals(operatorName) && operator.getLocation().equals(locationAsString))) {
      MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(operatorName, locationAsString);
      return;
    }

    Operator operator = new Operator(operatorName, locationAsString, locationAbbreviation);
    operators.add(operator);
    MessageCli.OPERATOR_CREATED.printMessage(operatorName, locationAbbreviation, locationAsString);
  }

  public void viewActivities(String operatorId) {
    // TODO implement
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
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
