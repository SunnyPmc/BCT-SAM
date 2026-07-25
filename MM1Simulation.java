import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Random;

//-------------------------------------
// Event Class
//-------------------------------------
class Event implements Comparable<Event> {

    double time;          // Time at which event occurs
    String type;          // ARRIVAL or DEPARTURE
    int customerID;

    public Event(double time, String type, int customerID) {
        this.time = time;
        this.type = type;
        this.customerID = customerID;
    }

    // Events are sorted by time
    @Override
    public int compareTo(Event other) {
        return Double.compare(this.time, other.time);
    }
}

//-------------------------------------
// M/M/1 Queue Simulation
//-------------------------------------
public class MM1Simulation {

    // Event List (Future Event List)
    PriorityQueue<Event> eventList = new PriorityQueue<>();

    // Waiting queue for customers
    Queue<Integer> waitingQueue = new LinkedList<>();

    // Simulation clock
    double clock = 0.0;

    // Server status
    boolean serverBusy = false;

    // Statistical variables
    double totalWait = 0.0;
    int customersServed = 0;

    // Arrival times of customers
    double[] arrivalTime = new double[1000];

    // Customer numbering
    int nextCustomerID = 1;

    // Random number generator
    Random random = new Random();

    // Mean arrival rate (λ)
    double lambda = 1.0;

    // Mean service rate (μ)
    double mu = 1.5;

    //-------------------------------------
    // Generate exponential random time
    //-------------------------------------
    double exponential(double rate) {
        return -Math.log(1 - random.nextDouble()) / rate;
    }

    //-------------------------------------
    // Schedule next arrival
    //-------------------------------------
    void scheduleArrival() {

        double arrival = clock + exponential(lambda);

        eventList.add(new Event(arrival, "ARRIVAL", nextCustomerID));
        nextCustomerID++;
    }

    //-------------------------------------
    // Schedule departure
    //-------------------------------------
    void scheduleDeparture(int customerID) {

        double serviceTime = exponential(mu);

        eventList.add(new Event(clock + serviceTime,
                "DEPARTURE",
                customerID));
    }

    //-------------------------------------
    // Process arrival event
    //-------------------------------------
    void processArrival(Event e) {

        System.out.printf("Time %.2f : Customer %d ARRIVED%n",
                clock, e.customerID);

        // Record arrival time
        arrivalTime[e.customerID] = clock;

        // Schedule another future arrival
        scheduleArrival();

        if (!serverBusy) {

            // Server is free
            serverBusy = true;

            scheduleDeparture(e.customerID);

        } else {

            // Join waiting queue
            waitingQueue.add(e.customerID);
        }
    }

    //-------------------------------------
    // Process departure event
    //-------------------------------------
    void processDeparture(Event e) {

        System.out.printf("Time %.2f : Customer %d DEPARTED%n",
                clock, e.customerID);

        customersServed++;

        if (!waitingQueue.isEmpty()) {

            int nextCustomer = waitingQueue.poll();

            // Waiting time
            totalWait += clock - arrivalTime[nextCustomer];

            scheduleDeparture(nextCustomer);

        } else {

            // Server becomes idle
            serverBusy = false;
        }
    }

    //-------------------------------------
    // Run Simulation
    //-------------------------------------
    void run(double endTime) {

        // First arrival
        scheduleArrival();

        while (!eventList.isEmpty()) {

            Event e = eventList.poll();

            if (e.time > endTime)
                break;

            // Advance clock
            clock = e.time;

            if (e.type.equals("ARRIVAL"))
                processArrival(e);

            else
                processDeparture(e);
        }

        //---------------------------------
        // Final Statistics
        //---------------------------------
        System.out.println("\n========== Simulation Results ==========");
        System.out.println("Customers Served : " + customersServed);

        if (customersServed > 0)
            System.out.printf("Average Waiting Time : %.3f%n",
                    totalWait / customersServed);
    }

    //-------------------------------------
    // Main Method
    //-------------------------------------
    public static void main(String[] args) {

        MM1Simulation sim = new MM1Simulation();

        // Run simulation for 100 time units
        sim.run(100);
    }
}