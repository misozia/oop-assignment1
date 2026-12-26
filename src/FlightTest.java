public class FlightTest {
    public static void main(String[] args) {
        // 1. Normal: unique IDs and fields
        Flight a = new Flight("KC-101", "Almaty", 100.0, 50);
        Flight b = new Flight("KC-102", "Dubai", 200.0);
        check("unique IDs generated", a.getId() != b.getId() && b.getCapacity() == 150);

        // 2. Normal: booking seats
        check("bookSeats updates available seats", a.bookSeats(20) && a.getAvailableSeats() == 30);

        // 3. Normal: average price
        Airport airport = new Airport(2);
        airport.addFlight(a);
        airport.addFlight(b);
        check("averageTicketPrice normal", Math.abs(airport.averageTicketPrice() - 150.0) < 0.001);

        // 4. Boundary: minimum capacity = 1
        Flight tiny = new Flight("KC-999", "Aktau", 50.0, 1);
        check("capacity 1 accepted", tiny.getCapacity() == 1);

        // 5. Boundary: full booking & overflow rejected
        check("fill all seats then reject extra", tiny.bookSeats(1) && !tiny.bookSeats(1));

        // 6. Boundary: full container & empty average
        Airport empty = new Airport(1);
        check("empty airport average is 0.0", empty.averageTicketPrice() == 0.0);
        check("addFlight returns false when full", airport.addFlight(tiny) == false);

        // 7. Invalid: negative price
        boolean rejectedPrice = false;
        try {
            new Flight("KC-103", "London", -10.0, 100);
        } catch (IllegalArgumentException e) {
            rejectedPrice = true;
        }
        check("negative price throws IllegalArgumentException", rejectedPrice);

        // 8. Invalid: empty destination
        boolean rejectedDest = false;
        try {
            new Flight("KC-104", "   ", 120.0, 100);
        } catch (IllegalArgumentException e) {
            rejectedDest = true;
        }
        check("empty destination throws IllegalArgumentException", rejectedDest);
    }

    private static void check(String name, boolean condition) {
        System.out.println((condition ? "PASS: " : "FAIL: ") + name);
    }
}
