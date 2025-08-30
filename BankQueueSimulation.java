import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Customer {
    private static int counter = 1; // Static counter for auto-incrementing numbers
    private String name;
    private int number;

    public Customer(String name) {
        this.name = name;
        this.number = counter++;
    }

    public String toString() {
        return "Customer #" + number + " - Name: " + name;
    }
}

public class BankQueueSimulation {

    public static void main(String[] args) {
        Queue<Customer> queue = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Bank Queue Menu ---");
            System.out.println("1. Add customer to queue");
            System.out.println("2. Serve next customer");
            System.out.println("3. View queue");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter customer name: ");
                    String name = scanner.nextLine().trim();
                    if (!name.isEmpty()) {
                        Customer newCustomer = new Customer(name);
                        queue.add(newCustomer);
                        System.out.println("Added: " + newCustomer);
                    } else {
                        System.out.println("Name cannot be empty.");
                    }
                    break;

                case "2":
                    if (queue.isEmpty()) {
                        System.out.println("Queue is empty. No customer to serve.");
                    } else {
                        Customer servedCustomer = queue.poll();
                        System.out.println("Serving: " + servedCustomer);
                    }
                    break;

                case "3":
                    if (queue.isEmpty()) {
                        System.out.println("The queue is currently empty.");
                    } else {
                        System.out.println("Current Queue:");
                        for (Customer c : queue) {
                            System.out.println(" - " + c);
                        }
                    }
                    break;

                case "4":
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-4.");
            }

            // Display queue status after each action
            System.out.println("\nQueue Status: " + (queue.isEmpty() ? "Empty" : queue.size() + " customer(s) in queue"));
        }

        scanner.close();
    }
}
