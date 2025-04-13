package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
    private String name;
    private ActivityType type;
    private String id;
    private String locationName;
    private String location;

    public Activity(String name, ActivityType type, String id, String locationName, String location) {
        this.name = name;
        this.type = type;
        this.id = id;
        this.locationName = locationName;
        this.location = location;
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

    public String getLocation() {
        return location;
    }
}