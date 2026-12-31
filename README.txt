# Warehouse Order Management and Optimisation

## 1. Project Overview

The Warehouse Order Management and Optimisation system is a Java-based console application developed to handle
 different warehouse activities using Data Structures and Algorithms (DSA).

The application combines four tasks into one program. It helps manage incoming orders based on priority,
 maintain product stock, find the shortest route between warehouse locations, and select packages based on their weight and value.

The user can select any task from the main menu and perform the required operation.

## 2. Technologies Used

- Programming Language: Java
- Data Structures: PriorityQueue, HashMap, Graph
- Algorithms: Dijkstra's Algorithm, Dynamic Programming
- IDE: Visual Studio Code

## 3. Project Features

### Task 1: Order Priority Management

This task manages incoming warehouse orders based on their priority.

- The user can enter order details and assign High, Medium, or Low priority.
- Orders with High priority are processed before Medium and Low priority orders.
- If multiple orders have the same priority, the order received first is processed first.
- The orders are processed until all available orders are completed.

**Data Structure Used:** PriorityQueue

### Task 2: Inventory Management

This task maintains product details and keeps track of available stock in the warehouse.

- The user can enter product names and their available stock quantities.
- When an order is placed, the application checks whether the requested product is available.
- It checks whether sufficient stock is available for the requested quantity.
- If sufficient stock is available, the quantity is allocated and the remaining stock is updated.
- If stock is insufficient or the product is not available, the application displays an appropriate message.

**Data Structure Used:** HashMap

### Task 3: Warehouse Route Calculation

This task calculates the shortest distance between two warehouse locations.

- Warehouse locations are represented as nodes, and the connections between 
   them are represented as edges.
- Each connection has a distance.
- The user enters the starting location and destination location.
- The application checks the available routes and calculates the shortest distance.
- It displays the shortest route along with the total distance.
- It also handles invalid warehouse locations.

**Data Structure Used:** Graph

**Algorithm Used:** Dijkstra's Algorithm

### Task 4: Package Weight Optimisation

This task selects packages based on their weights, values, and the maximum capacity of the vehicle.

- The user enters the number of packages, their weights, and their values.
- The user also enters the maximum weight capacity of the vehicle.
- The application checks different combinations of packages.
- It selects the combination that gives the highest total value without exceeding
       the vehicle's weight capacity.
- Finally, it displays the selected packages, total weight, and maximum value.

**Algorithm Used:** Dynamic Programming (0/1 Knapsack)

## 4. How to Run the Project

1. Install Java JDK on your system.
2. Open the project folder in Visual Studio Code.
3. Open the terminal.
4. Run the following command:

   java Main.java

5. The main menu will be displayed with four tasks and an exit option.
6. Select the required option and enter the details requested by the application.

## 5. DSA Concepts and Complexity

| DSA Concept | Time Complexity | Space Complexity |
|---|---|---|
| PriorityQueue | O(n log n) for processing n orders | O(n) |
| HashMap | O(1) average for lookup and update | O(p) |
| Dijkstra's Algorithm | O((V + E) log V) | O(V + E) |
| Dynamic Programming | O(n × W) | O(n × W) |

**Complexity Details:**

- n = Number of orders or packages.
- p = Number of products in the inventory.
- V = Number of warehouse locations.
- E = Number of warehouse connections.
- W = Maximum vehicle weight capacity.

## 6. Testing

The application was tested using different inputs to check whether all four tasks
 work correctly.

The testing included:

- Processing orders based on priority and maintaining arrival order for equal priorities.
- Checking product availability, updating stock, and handling insufficient stock.
- Handling products that are not available in the inventory.
- Finding the shortest route between warehouse locations.
- Handling invalid warehouse locations.
- Selecting the best package combination for different vehicle weight capacities.

The tested operations produced the expected results.

## 7. Conclusion

This project combines different Data Structures and Algorithms to handle common,
warehouse operations in one Java console application. It provides practical implementation of order processing, 
inventory management, shortest route calculation, and package weight optimisation.