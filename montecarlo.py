import random

# Number of random points
N = 100000

inside = 0

for i in range(N):

    # Generate random point
    x = random.random()
    y = random.random()

    # Check if inside quarter circle
    if x*x + y*y <= 1:
        inside += 1

# Estimate pi
pi = 4 * inside / N

print("Points Generated :", N)
print("Points Inside Circle :", inside)
print("Estimated PI :", pi)