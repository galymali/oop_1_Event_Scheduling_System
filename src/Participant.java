public class Participant {

    private String name;
    private String email;

    // Constructor
    public Participant(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Method
    public void printInfo() {
        System.out.println("Participant: " + name + ", Email: " + email);
    }

    @Override
    public String toString() {
        return "Participant{name='" + name + "', email='" + email + "'}";
    }
}