import java.util.*;

class Customer {
    int customerId;
    String name;
    String planType;
    double dataUsed; // in GB

    public Customer(int customerId, String name, String planType, double dataUsed) {
        this.customerId = customerId;
        this.name = name;
        this.planType = planType;
        this.dataUsed = dataUsed;
    }

    public double calculateBill() {
        switch (planType.toLowerCase()) {
            case "basic":    // ₹100 base + ₹10 per GB
                return 100 + dataUsed * 10;
            case "premium":  // ₹200 base + ₹5 per GB
                return 200 + dataUsed * 5;
            case "unlimited": // ₹500 flat rate
                return 500;
            default:
                return 0;
        }
    }

    public void displayDetails() {
        System.out.println("ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Plan: " + planType);
        System.out.println("Data Used: " + dataUsed + " GB");
        System.out.printf("Bill: ₹%.2f\n", calculateBill());
        System.out.println("---------------------------------");
    }
}

public class ISPAutomationSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Customer> customers = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== ISP Automation System ===");
            System.out.println("1. Add Customer");
            System.out.println("2. View All Customers");
            System.out.println("3. Search Customer by ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> addCustomer();
                case 2 -> viewAllCustomers();
                case 3 -> searchCustomer();
                case 4 -> System.out.println("Exiting system...");
                default -> System.out.println("❌ Invalid choice!");
            }
        } while (choice != 4);
    }

    public static void addCustomer() {
        System.out.print("Enter Customer ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Plan Type (Basic/Premium/Unlimited): ");
        String plan = sc.nextLine();

        System.out.print("Enter Data Used (in GB): ");
        double data = sc.nextDouble();

        customers.add(new Customer(id, name, plan, data));
        System.out.println("✅ Customer added successfully!");
    }

    public static void viewAllCustomers() {
        if (customers.isEmpty()) {
            System.out.println("⚠️ No customers found.");
            return;
        }

        for (Customer c : customers) {
            c.displayDetails();
        }
    }

    public static void searchCustomer() {
        System.out.print("Enter Customer ID to search: ");
        int id = sc.nextInt();
        boolean found = false;

        for (Customer c : customers) {
            if (c.customerId == id) {
                c.displayDetails();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Customer not found.");
        }
    }
}

