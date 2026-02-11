import java.util.ArrayList;
import java.util.Scanner;

// Medicine class to store details
class Medicine {
    private String name;
    private String batchNumber;
    private String expiryDate;
    private int quantity;
    private double price;

    // Constructor
    public Medicine(String name, String batchNumber, String expiryDate, int quantity, double price) {
        this.name = name;
        this.batchNumber = batchNumber;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    // Display medicine details
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Batch No: " + batchNumber);
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: $" + price);
        System.out.println("---------------------------");
    }
}

public class Main {
    private static ArrayList<Medicine> inventory = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Method to add a new medicine
    public static void addMedicine() {
        System.out.print("Enter medicine name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter batch number: ");
        String batchNumber = scanner.nextLine();
        
        System.out.print("Enter expiry date (YYYY-MM-DD): ");
        String expiryDate = scanner.nextLine();
        
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();  // Consume newline

        inventory.add(new Medicine(name, batchNumber, expiryDate, quantity, price));
        System.out.println("Medicine added successfully!\n");
    }

    // Method to display all medicines
    public static void displayMedicines() {
        if (inventory.isEmpty()) {
            System.out.println("No medicines in inventory.");
            return;
        }
 
        System.out.println("\nMedicine Inventory:");
        for (Medicine med : inventory) {
            med.display();
        }
    }

    // Method to search for a medicine by name
    public static void searchMedicine() {
        System.out.print("Enter medicine name to search: ");
        String name = scanner.nextLine();
        
        boolean found = false;
        for (Medicine med : inventory) {
            if (med.getName().equalsIgnoreCase(name)) {
                System.out.println("\nMedicine Found:");
                med.display();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("Medicine not found in inventory.");
        }
    }

    // Main menu
    public static void main(String[] args) {
        while (true) {
            System.out.println("\nMedical Storage Management System");
            System.out.println("1. Add Medicine");
            System.out.println("2. Display Medicines");
            System.out.println("3. Search Medicine");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline
            
            switch (choice) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    displayMedicines();
                    break;
                case 3:
                    searchMedicine();
                    break;
                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }
}

