package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
    private String name;
    private ActivityType type;
    private String id;

    public Activity(String name, ActivityType type, String id) {
        this.name = name;
        this.type = type;
        this.id = id;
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
}