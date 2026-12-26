public class Airport {
    private final Flight[] flights;
    private int count;

    public Airport(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Airport capacity must be positive");
        }
        this.flights = new Flight[maxCapacity];
        this.count = 0;
    }

    public boolean addFlight(Flight flight) {
        if (flight == null || count >= flights.length) {
            return false;
        }
        flights[count++] = flight;
        return true;
    }

    public boolean removeFlightById(int id) {
        for (int i = 0; i < count; i++) {
            if (flights[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    flights[j] = flights[j + 1];
                }
                flights[--count] = null;
                return true;
            }
        }
        return false;
    }

    public Flight findById(int id) {
        for (int i = 0; i < count; i++) {
            if (flights[i].getId() == id) {
                return flights[i];
            }
        }
        return null;
    }

    public double averageTicketPrice() {
        if (count == 0) {
            return 0.0;
        }
        double sum = 0.0;
        for (int i = 0; i < count; i++) {
            sum += flights[i].getTicketPrice();
        }
        return sum / count;
    }

    public Flight[] getAvailableFlights() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].getAvailableSeats() > 0) {
                availableCount++;
            }
        }
        Flight[] result = new Flight[availableCount];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (flights[i].getAvailableSeats() > 0) {
                result[idx++] = flights[i];
            }
        }
        return result;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Airport has no flights.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(flights[i]);
        }
    }
}
