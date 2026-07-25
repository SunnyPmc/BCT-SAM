import simpy
import random

# -----------------------------
# Parameters
# -----------------------------
RANDOM_SEED = 42
LAMBDA = 3        # Arrival rate (customers/hour)
MU = 5            # Service rate (customers/hour)
SIM_TIME = 20     # Simulation time (hours)

random.seed(RANDOM_SEED)

# Statistics
waiting_times = []
customers_served = 0


# -----------------------------
# Customer Process
# -----------------------------
def customer(env, name, server):
    global customers_served

    arrival_time = env.now
    print(f"{arrival_time:.2f}: {name} arrives")

    # Request the server
    with server.request() as request:
        yield request

        # Calculate waiting time
        wait = env.now - arrival_time
        waiting_times.append(wait)

        print(f"{env.now:.2f}: {name} begins service "
              f"(waited {wait:.2f} hours)")

        # Exponential service time
        service_time = random.expovariate(MU)
        yield env.timeout(service_time)

        customers_served += 1

        print(f"{env.now:.2f}: {name} departs")


# -----------------------------
# Arrival Process
# -----------------------------
def arrival_process(env, server):
    customer_id = 1

    while True:
        interarrival = random.expovariate(LAMBDA)
        yield env.timeout(interarrival)

        env.process(customer(env,
                             f"Customer {customer_id}",
                             server))
        customer_id += 1


# -----------------------------
# Main Simulation
# -----------------------------
env = simpy.Environment()

# Single server
server = simpy.Resource(env, capacity=1)

# Start arrival process
env.process(arrival_process(env, server))

# Run simulation
env.run(until=SIM_TIME)

# -----------------------------
# Results
# -----------------------------
print("\n========== RESULTS ==========")
print("Customers Served :", customers_served)

if customers_served > 0:
    avg_wait = sum(waiting_times) / len(waiting_times)
    print(f"Average Waiting Time : {avg_wait:.3f} hours")