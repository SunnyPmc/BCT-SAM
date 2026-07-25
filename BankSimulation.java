import java.util.PriorityQueue;
import java.util.LinkedList;
import java.util.Queue;

//------------------------------------
// Event Class
//------------------------------------
class Event implements Comparable<Event> {

    double time;          // Event time
    String type;          // ARRIVAL or DEPARTURE
    int customerID;
    int tellerID;         // Teller handling the customer

    public Event(double time, String type, int customerID, int tellerID) {
        this.time = time;
        this.type = type;
        this.customerID = customerID;
        this.tellerID = tellerID;
    }

    @Override
    public int compareTo(Event other) {
        return Double.compare(this.time, other.time);
    }
}

//------------------------------------
// Customer Class
//------------------------------------
class Customer {

    int customerID;
    double arrivalTime;

    public Customer(int customerID, double arrivalTime) {
        this.customerID = customerID;
        this.arrivalTime = arrivalTime;
    }
}

//------------------------------------
// Teller Class
//------------------------------------
class Teller {

    int tellerID;
    boolean busy;

    public Teller(int tellerID) {
        this.tellerID = tellerID;
        this.busy = false;
    }
}

//------------------------------------
// Bank Simulation Class
//------------------------------------
public class BankSimulation {

    // Future Event List
    PriorityQueue<Event> eventList = new PriorityQueue<>();

    // Waiting queue
    Queue<Customer> waitingQueue = new LinkedList<>();

    // Multiple tellers
    Teller[] tellers;

    // Simulation clock
    double clock = 0.0;

    // Statistics
    int customersServed = 0;
    double totalWaitingTime = 0.0;

    // Constructor
    public BankSimulation(int numberOfTellers) {

        tellers = new Teller[numberOfTellers];

        for (int i = 0; i < numberOfTellers; i++) {
            tellers[i] = new Teller(i + 1);
        }
    }

    // Schedule customer arrival
    void scheduleArrival() {

    }

    // Schedule customer departure
    void scheduleDeparture(Customer customer, int tellerID) {

    }

    // Process arrival event
    void processArrival(Event e) {

    }

    // Process departure event
    void processDeparture(Event e) {

    }

    // Find an available teller
    int findFreeTeller() {

        return -1;
    }

    // Run the simulation
    void run(double endTime) {

    }

    public static void main(String[] args) {

        // Example: Bank with 3 tellers
        BankSimulation bank = new BankSimulation(3);

        bank.run(100);
    }
}