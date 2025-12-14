public class Event {

    private String name;
    private String date;
    private String location;

    // Constructor
    public Event(String name, String date, String location) {
        this.name = name;
        this.date = date;
        this.location = location;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    // Method
    public void printInfo() {
        System.out.println("Event: " + name + ", Date: " + date + ", Location: " + location);
    }

    @Override
    public String toString() {
        return "Event{name='" + name + "', date='" + date + "', location='" + location + "'}";
    }
}