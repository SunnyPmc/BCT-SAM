import random
import math
from collections import deque

# -----------------------------
# Parameters
# -----------------------------
arrival_rate = 3      # λ = 3 customers/hour
service_rate = 5      # μ = 5 customers/hour
simulation_time = 20  # hours

# -----------------------------
# Generate exponential random variable
# -----------------------------
def exponential(rate):
    return -math.log(random.random()) / rate

# -----------------------------
# State Variables
# -----------------------------
clock = 0.0

next_arrival = exponential(arrival_rate)
next_departure = float('inf')

server_busy = False

queue = deque()

customer_id = 0

# Statistics
customers_served = 0
total_wait = 0.0

arrival_times = {}

# -----------------------------
# Simulation Loop
# -----------------------------
while True:

    # Determine next event
    if next_arrival < next_departure:
        clock = next_arrival

        if clock > simulation_time:
            break

        customer_id += 1

        print(f"{clock:.3f} : Customer {customer_id} ARRIVES")

        arrival_times[customer_id] = clock

        # Schedule next arrival
        next_arrival = clock + exponential(arrival_rate)

        if not server_busy:
            server_busy = True
            next_departure = clock + exponential(service_rate)
            current_customer = customer_id
        else:
            queue.append(customer_id)

    else:
        clock = next_departure

        print(f"{clock:.3f} : Customer {current_customer} DEPARTS")

        customers_served += 1

        if queue:
            current_customer = queue.popleft()

            wait = clock - arrival_times[current_customer]
            total_wait += wait

            next_departure = clock + exponential(service_rate)

        else:
            server_busy = False
            next_departure = float('inf')

# -----------------------------
# Results
# -----------------------------
print("\n========== RESULTS ==========")
print("Customers Served :", customers_served)

if customers_served > 0:
    print("Average Waiting Time =", total_wait / customers_served)