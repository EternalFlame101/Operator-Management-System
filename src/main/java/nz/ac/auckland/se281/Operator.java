package nz.ac.auckland.se281;

public class Operator {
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
