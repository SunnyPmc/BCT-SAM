import simpy
import random

# -----------------------------
# Parameters
# -----------------------------
RANDOM_SEED = 42
LAMBDA = 6          # Arrival rate (customers/hour)
MU = 3              # Service rate of each server (customers/hour)
NUM_SERVERS = 3     # Number of servers (c)
SIM_TIME = 20       # Simulation time (hours)

random.seed(RANDOM_SEED)

# Statistics
waiting_times = []
customers_served = 0


# -----------------------------
# Customer Process
# -----------------------------
def customer(env, name, servers):
    global customers_served

    arrival_time = env.now
    print(f"{arrival_time:.2f}: {name} arrives")

    # Request one available server
    with servers.request() as request:
        yield request

        # Waiting time
        wait = env.now - arrival_time
        waiting_times.append(wait)

        print(f"{env.now:.2f}: {name} starts service "
              f"(wait = {wait:.2f} hrs)")

        # Exponential service time
        service_time = random.expovariate(MU)
        yield env.timeout(service_time)

        customers_served += 1

        print(f"{env.now:.2f}: {name} departs")


# -----------------------------
# Arrival Process
# -----------------------------
def arrival_process(env, servers):
    customer_id = 1

    while True:
        # Exponential interarrival time
        interarrival = random.expovariate(LAMBDA)
        yield env.timeout(interarrival)

        env.process(customer(env,
                             f"Customer {customer_id}",
                             servers))
        customer_id += 1


# -----------------------------
# Main Program
# -----------------------------
env = simpy.Environment()

# Create c parallel servers
servers = simpy.Resource(env, capacity=NUM_SERVERS)

# Start customer arrivals
env.process(arrival_process(env, servers))

# Run simulation
env.run(until=SIM_TIME)

# -----------------------------
# Results
# -----------------------------
print("\n========== RESULTS ==========")
print("Number of Servers :", NUM_SERVERS)
print("Customers Served  :", customers_served)

if waiting_times:
    average_wait = sum(waiting_times) / len(waiting_times)
    print(f"Average Waiting Time : {average_wait:.3f} hours")