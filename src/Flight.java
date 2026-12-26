public class Flight {
    private static int nextId = 1;

    private final int id;
    private String flightNumber;
    private String destination;
    private double ticketPrice;
    private int capacity;
    private int bookedSeats;
    private boolean delayed;

    public Flight(String flightNumber, String destination, double ticketPrice, int capacity) {
        this.id = nextId++;
        setFlightNumber(flightNumber);
        setDestination(destination);
        setTicketPrice(ticketPrice);
        setCapacity(capacity);
        this.bookedSeats = 0;
        this.delayed = false;
    }

    public Flight(String flightNumber, String destination, double ticketPrice) {
        this(flightNumber, destination, ticketPrice, 150);
    }

    public int getId() {
        return id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Flight number must not be empty");
        }
        this.flightNumber = flightNumber.trim();
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Destination must not be empty");
        }
        this.destination = destination.trim();
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        if (ticketPrice <= 0) {
            throw new IllegalArgumentException("Ticket price must be positive");
        }
        this.ticketPrice = ticketPrice;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        if (capacity < this.bookedSeats) {
            throw new IllegalArgumentException("Capacity cannot be less than booked seats");
        }
        this.capacity = capacity;
    }

    public int getBookedSeats() {
        return bookedSeats;
    }

    public boolean isDelayed() {
        return delayed;
    }

    public int getAvailableSeats() {
        return capacity - bookedSeats;
    }

    public boolean bookSeats(int seats) {
        if (seats <= 0 || bookedSeats + seats > capacity) {
            return false;
        }
        bookedSeats += seats;
        return true;
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this.ticketPrice = this.ticketPrice * (1.0 - percent / 100.0);
    }

    public void delayFlight() {
        this.delayed = true;
    }

    @Override
    public String toString() {
        return "Flight{id=" + id +
                ", number='" + flightNumber + '\'' +
                ", destination='" + destination + '\'' +
                ", price=" + String.format("%.2f", ticketPrice) +
                ", seats=" + bookedSeats + "/" + capacity +
                ", delayed=" + delayed + '}';
    }
}
