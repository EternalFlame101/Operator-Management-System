package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class Operator {

  private String name;
  private String location;
  private String id;
  private List<Activity> activities;

  public Operator(String name, String location, String id) {
    this.name = name;
    this.location = location;
    this.id = id;
    this.activities = new ArrayList<>();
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

  public List<Activity> getActivities() {
    return activities;
  }

  public void addActivity(Activity activity) {
      activities.add(activity);
  }
}