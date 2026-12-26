public class Main {
    public static void main(String[] args) {
        Airport airport = new Airport(3);

        Flight f1 = new Flight("KC-101", "Almaty", 85.0, 120);
        Flight f2 = new Flight("DV-204", "Istanbul", 140.0);

        airport.addFlight(f1);
        airport.addFlight(f2);

        System.out.println("All flights:");
        airport.printAll();

        System.out.println("Book 50 seats on f1: " + f1.bookSeats(50));
        f1.applyDiscount(10);
        f2.delayFlight();

        System.out.printf("Average ticket price: %.2f%n", airport.averageTicketPrice());

        Flight found = airport.findById(f2.getId());
        System.out.println("Found by ID: " + found);

        Flight[] available = airport.getAvailableFlights();
        System.out.println("Available flights count: " + available.length);

        System.out.println("Removed f1: " + airport.removeFlightById(f1.getId()));
        airport.printAll();

        try {
            new Flight("XX-000", "", -50.0, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}
