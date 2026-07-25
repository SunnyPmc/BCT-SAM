import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

// Event class
class Event implements Comparable<Event> {

    double time;        // Time when the event occurs
    String type;        // ARRIVAL or DEPARTURE
    int customerID;

    public Event(double time, String type, int customerID) {
        this.time = time;
        this.type = type;
        this.customerID = customerID;
    }

    @Override
    public int compareTo(Event other) {
        return Double.compare(this.time, other.time);
    }
}

// Simulation class
class Simulation {

    PriorityQueue<Event> eventList = new PriorityQueue<>();
    Queue<Integer> waitingQueue = new LinkedList<>();

    double clock = 0.0;
    boolean serverBusy = false;

    double totalWait = 0.0;
    int customersServed = 0;

    // Schedule the first arrival
    void scheduleNextArrival() {
        eventList.add(new Event(2.0, "ARRIVAL", 1));
    }

    // Run the simulation
    void run(double endTime) {

        scheduleNextArrival();

        while (!eventList.isEmpty()) {

            Event e = eventList.poll();

            if (e.time > endTime)
                break;

            clock = e.time;

            System.out.println(
                "Time: " + clock +
                " | Customer: " + e.customerID +
                " | Event: " + e.type
            );
        }

        System.out.println("\nSimulation Finished.");
    }
}

// Main class
public class EventClass {

    public static void main(String[] args) {

        Simulation sim = new Simulation();

        sim.run(10.0);

    }
}