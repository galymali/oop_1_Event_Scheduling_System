public class Main {

    public static void main(String[] args) {

        // Create objects
        Event event1 = new Event("Tech Conference", "15.03.2025", "Almaty");
        Event event2 = new Event("Tech Conference", "20.04.2025", "Astana");

        Participant participant1 = new Participant("Ali", "ali@mail.com");
        Participant participant2 = new Participant("Aruzhan", "aru@mail.com");

        Organizer organizer = new Organizer("IT Group", "+7 777 123 45 67");

        // Output objects
        event1.printInfo();
        event2.printInfo();

        participant1.printInfo();
        participant2.printInfo();

        organizer.printInfo();

        System.out.println();

        // Using toString()
        System.out.println(event1);
        System.out.println(participant1);
        System.out.println(organizer);

        System.out.println();

        // Compare objects
        System.out.println("Are events names equal? " +
                event1.getName().equals(event2.getName()));

        System.out.println("Are participants names equal? " +
                participant1.getName().equals(participant2.getName()));
    }
}