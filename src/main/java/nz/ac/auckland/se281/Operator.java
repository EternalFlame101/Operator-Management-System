package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class Operator {

  // Fields to store the operator's name, location, ID, and associated activities
  private String name;
  private String location;
  private String id;
  private List<Activity> activities;

  // Constructor to initialize the operator with a name, location, and ID
  public Operator(String name, String location, String id) {
    this.name = name; // Set the operator's name
    this.location = location; // Set the operator's location
    this.id = id; // Set the operator's ID
    this.activities = new ArrayList<>(); // Initialize the list of activities
  }

  // Getter method to retrieve the operator's name
  public String getName() {
    return name;
  }

  // Getter method to retrieve the operator's location
  public String getLocation() {
    return location;
  }

  // Getter method to retrieve the operator's ID
  public String getId() {
    return id;
  }

  // Getter method to retrieve the list of activities associated with the operator
  public List<Activity> getActivities() {
    return activities;
  }

  // Method to add an activity to the operator's list of activities
  public void addActivity(Activity activity) {
    activities.add(activity); // Add the activity to the list
  }
}
