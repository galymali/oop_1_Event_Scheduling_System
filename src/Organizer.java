public class Organizer {

    private String name;
    private String phone;

    // Constructor
    public Organizer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Method
    public void printInfo() {
        System.out.println("Organizer: " + name + ", Phone: " + phone);
    }

    @Override
    public String toString() {
        return "Organizer{name='" + name + "', phone='" + phone + "'}";
    }
}