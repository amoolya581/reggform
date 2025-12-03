# app.py

# Take the number of elements from the user
n = int(input("Enter the number of elements: "))

# Initialize an empty list
numbers = []

# Take input for each element
for i in range(n):
    num = float(input(f"Enter element {i+1}: "))
    numbers.append(num)

# Display the dynamic array and calculations
print("Array:", numbers)
print("Maximum:", max(numbers))
print("Minimum:", min(numbers))
print("Average:", sum(numbers)/len(numbers))
