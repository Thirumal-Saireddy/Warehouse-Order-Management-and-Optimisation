
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice = 0;

        System.out.println("Welcome to Warehouse Order Management");

        // Display the main menu until the user selects Exit
        while (choice != 5) {

            System.out.println("\n1. Order Priority Management");
            System.out.println("2. Inventory Management");
            System.out.println("3. Warehouse Route Calculation");
            System.out.println("4. Package Weight Optimisation");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            // Call the method based on the user's choice
            if (choice == 1) {

                orderPriorityManagement(sc);

            } else if (choice == 2) {

                inventoryManagement(sc);

            } else if (choice == 3) {

                warehouseRouteCalculation(sc);

            } else if (choice == 4) {

                packageWeightOptimisation(sc);

            } else if (choice == 5) {

                System.out.println("Exiting Warehouse Order Management");

            } else {

                System.out.println("Invalid choice. Please try again.");

            }
        }

        sc.close();
    }

    // TASK 1: Order Priority Management

    static void orderPriorityManagement(Scanner sc) {

        // PriorityQueue processes orders according to their priority
        PriorityQueue<Order> orderQueue =
                new PriorityQueue<>(new OrderComparator());

        System.out.print("Enter the number of orders: ");
        int numberOfOrders = sc.nextInt();

        // Get order details and add each order to the PriorityQueue
        for (int i = 1; i <= numberOfOrders; i++) {

            System.out.println("\nEnter details for Order " + i);

            System.out.print("Enter Order ID: ");
            int orderId = sc.nextInt();

            System.out.print("Enter Order Priority (High/Medium/Low): ");
            String priority = sc.next();

            // Accept only High, Medium or Low as order priority
            while (!priority.equalsIgnoreCase("High")
                    && !priority.equalsIgnoreCase("Medium")
                    && !priority.equalsIgnoreCase("Low")) {

                System.out.println("Invalid priority. Please enter High, Medium, or Low.");

                System.out.print("Enter Order Priority: ");
                priority = sc.next();
            }

            // Create an order object and add it to the queue
            Order order = new Order(orderId, priority, i);

            orderQueue.offer(order);
        }

        // Remove orders from the queue based on their priority
        System.out.println("\nProcessing Orders Based on Priority:");

        while (!orderQueue.isEmpty()) {

            Order order = orderQueue.poll();

            System.out.println("Order ID: " + order.orderId
                    + " | Priority: " + order.priority);
        }
    }

    // Convert order priority into numerical values for comparison
    static int getPriorityValue(String priority) {

        if (priority.equalsIgnoreCase("High")) {
            return 1;

        } else if (priority.equalsIgnoreCase("Medium")) {
            return 2;

        } else {
            return 3;
        }
    }

    // Store the details of each order
    static class Order {

        int orderId;
        String priority;
        int arrivalOrder;

        Order(int orderId, String priority, int arrivalOrder) {

            this.orderId = orderId;
            this.priority = priority;
            this.arrivalOrder = arrivalOrder;
        }
    }

    // Compare orders based on priority and arrival order
    static class OrderComparator implements Comparator<Order> {

        public int compare(Order o1, Order o2) {

            int priority1 = getPriorityValue(o1.priority);
            int priority2 = getPriorityValue(o2.priority);

            // Process the order with higher priority first
            if (priority1 != priority2) {

                return Integer.compare(priority1, priority2);
            }

            // If priorities are the same, process the earlier order first
            return Integer.compare(o1.arrivalOrder, o2.arrivalOrder);
        }
    }

    // TASK 2: Inventory Management

    static void inventoryManagement(Scanner sc) {

        // HashMap stores product names as keys and stock quantities as values
        HashMap<String, Integer> inventory = new HashMap<>();

        System.out.print("Enter the number of products: ");
        int numberOfProducts = sc.nextInt();

        // Get product details and store them in the HashMap
        for (int i = 1; i <= numberOfProducts; i++) {

            System.out.println("\nEnter details for Product " + i);

            System.out.print("Enter Product Name: ");
            String productName = sc.next();

            System.out.print("Enter Stock Quantity: ");
            int stockQuantity = sc.nextInt();

            inventory.put(productName, stockQuantity);
        }

        // Display all products and their available stock
        System.out.println("\nAvailable Inventory:");

        for (String product : inventory.keySet()) {

            System.out.println("Product: " + product
                    + " | Stock: " + inventory.get(product));
        }

        String continueOrder;

        // Allow the user to place multiple orders
        do {

            System.out.print("\nEnter Product Name for Order: ");
            String orderProduct = sc.next();

            System.out.print("Enter Required Quantity: ");
            int requiredQuantity = sc.nextInt();

            // Check whether the requested product exists in inventory
            if (inventory.containsKey(orderProduct)) {

                int availableStock = inventory.get(orderProduct);

                System.out.println("Available Stock: " + availableStock);

                // Check whether enough stock is available
                if (requiredQuantity <= availableStock) {

                    System.out.println("Sufficient stock available.");

                    // Reduce the stock after allocating the order
                    int remainingStock = availableStock - requiredQuantity;

                    inventory.put(orderProduct, remainingStock);

                    System.out.println("Remaining Stock: " + remainingStock);

                } else {

                    System.out.println("Insufficient stock.");

                }

            } else {

                System.out.println("Product not found in inventory.");

            }

            System.out.print("\nDo you want to place another order? (yes/no): ");
            continueOrder = sc.next();

        } while (continueOrder.equalsIgnoreCase("yes"));

        System.out.println("\nReturning to Main Menu...");
    }

    // TASK 3: Warehouse Route Calculation

    // Store the destination and distance of each graph connection
    static class Edge {

        String destination;
        int distance;

        Edge(String destination, int distance) {

            this.destination = destination;
            this.distance = distance;
        }
    }

    // Store a warehouse location and its current shortest distance
    static class LocationDistance {

        String location;
        int distance;

        LocationDistance(String location, int distance) {

            this.location = location;
            this.distance = distance;
        }
    }

    // Add a connection between two warehouse locations
    static void addEdge(
            Map<String, List<Edge>> graph,
            String source,
            String destination,
            int distance) {

        // Add connections in both directions
        graph.get(source).add(new Edge(destination, distance));
        graph.get(destination).add(new Edge(source, distance));
    }

    // Create a graph containing warehouse locations and their connections
    static Map<String, List<Edge>> createWarehouseGraph() {

        Map<String, List<Edge>> graph = new HashMap<>();

        // Create warehouse locations as graph nodes
        graph.put("A", new ArrayList<>());
        graph.put("B", new ArrayList<>());
        graph.put("C", new ArrayList<>());
        graph.put("D", new ArrayList<>());

        // Connect locations and assign distances to each connection
        addEdge(graph, "A", "B", 4);
        addEdge(graph, "A", "C", 2);
        addEdge(graph, "B", "C", 1);
        addEdge(graph, "B", "D", 5);
        addEdge(graph, "C", "D", 8);

        return graph;
    }

    // Dijkstra's Algorithm finds the shortest distance from the starting location
    static Map<String, Integer> dijkstra(
            Map<String, List<Edge>> graph,
            String start,
            Map<String, String> previous) {

        Map<String, Integer> distances = new HashMap<>();

        // Initially set all locations to infinity
        for (String location : graph.keySet()) {

            distances.put(location, Integer.MAX_VALUE);
            previous.put(location, null);
        }

        // Distance from the starting location to itself is zero
        distances.put(start, 0);

        // PriorityQueue processes the location with the smallest distance first
        PriorityQueue<LocationDistance> queue =
                new PriorityQueue<>(
                        Comparator.comparingInt(item -> item.distance)
                );

        queue.offer(new LocationDistance(start, 0));

        // Continue until all possible locations have been checked
        while (!queue.isEmpty()) {

            LocationDistance current = queue.poll();

            String currentLocation = current.location;
            int currentDistance = current.distance;

            // Skip an outdated distance entry
            if (currentDistance > distances.get(currentLocation)) {
                continue;
            }

            // Check all connected locations
            for (Edge edge : graph.get(currentLocation)) {

                int newDistance = currentDistance + edge.distance;

                // Update the distance if a shorter route is found
                if (newDistance < distances.get(edge.destination)) {

                    distances.put(edge.destination, newDistance);

                    // Store the previous location to reconstruct the route
                    previous.put(edge.destination, currentLocation);

                    queue.offer(
                            new LocationDistance(
                                    edge.destination,
                                    newDistance
                            )
                    );
                }
            }
        }

        return distances;
    }

    // Reconstruct the shortest route using the previous location information
    static List<String> getShortestRoute(
            Map<String, String> previous,
            String destination) {

        List<String> route = new ArrayList<>();

        String current = destination;

        // Move backwards from destination to starting location
        while (current != null) {

            route.add(current);

            current = previous.get(current);
        }

        // Reverse the list to display the route in the correct order
        Collections.reverse(route);

        return route;
    }

    // Get starting and destination locations and display the shortest route
    static void warehouseRouteCalculation(Scanner sc) {

        Map<String, List<Edge>> graph = createWarehouseGraph();

        System.out.println("\nAvailable Warehouse Locations: A, B, C, D");

        System.out.print("Enter Starting Location: ");
        String start = sc.next().toUpperCase();

        System.out.print("Enter Destination Location: ");
        String destination = sc.next().toUpperCase();

        // Check whether both locations exist in the graph
        if (!graph.containsKey(start) || !graph.containsKey(destination)) {

            System.out.println("Invalid warehouse location.");
            return;
        }

        Map<String, String> previous = new HashMap<>();

        // Calculate the shortest distances from the starting location
        Map<String, Integer> distances =
                dijkstra(graph, start, previous);

        int shortestDistance = distances.get(destination);

        // Check whether a route is available
        if (shortestDistance == Integer.MAX_VALUE) {

            System.out.println("No route available between these locations.");

        } else {

            // Get and display the actual shortest route
            List<String> route =
                    getShortestRoute(previous, destination);

            System.out.println("\nShortest Route: "
                    + String.join(" -> ", route));

            System.out.println("Shortest Distance: "
                    + shortestDistance + " km");
        }
    }

    // TASK 4: Package Weight Optimisation

    static void packageWeightOptimisation(Scanner sc) {

        // Get the number of packages available for transportation
        System.out.println("\nPackage Weight Optimisation");

        System.out.print("Enter the number of packages: ");
        int numberOfPackages = sc.nextInt();

        // Store the weight and value of each package
        int[] weights = new int[numberOfPackages];
        int[] values = new int[numberOfPackages];

        // Get weight and value details for every package
        for (int i = 0; i < numberOfPackages; i++) {

            System.out.println("\nEnter details for Package " + (i + 1));

            System.out.print("Enter Package Weight (kg): ");
            weights[i] = sc.nextInt();

            System.out.print("Enter Package Value (Rs): ");
            values[i] = sc.nextInt();
        }

        // Get the maximum weight that the vehicle can carry
        System.out.print("\nEnter vehicle capacity (kg): ");
        int capacity = sc.nextInt();

        // Create a DP table to store the maximum value for each package and capacity
        int[][] dp = new int[numberOfPackages + 1][capacity + 1];

        // Calculate the maximum value using the 0/1 Knapsack approach
        for (int i = 1; i <= numberOfPackages; i++) {

            for (int w = 0; w <= capacity; w++) {

                // Check whether the current package fits in the available capacity
                if (weights[i - 1] <= w) {

                    // Compare the value of including and excluding the package
                    dp[i][w] = Math.max(
                            dp[i - 1][w],
                            values[i - 1] + dp[i - 1][w - weights[i - 1]]
                    );

                } else {

                    // If the package does not fit, use the previous maximum value
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Display the maximum value that can be carried within the capacity
        System.out.println("\nMaximum value of selected packages: Rs "
                + dp[numberOfPackages][capacity]);

        // Find which packages were selected from the DP table
        System.out.println("\nSelected Packages:");

        int remainingCapacity = capacity;

        for (int i = numberOfPackages; i > 0; i--) {

            // If the current row has a different value, the package was selected
            if (dp[i][remainingCapacity] != dp[i - 1][remainingCapacity]) {

                System.out.println("Package " + i
                        + " - Weight: " + weights[i - 1]
                        + " kg, Value: Rs " + values[i - 1]);

                // Reduce the remaining capacity after selecting the package
                remainingCapacity -= weights[i - 1];
            }
        }
    }
}
