import java.util.ArrayList;
import java.util.Scanner;

class Medicine {
    String name;
    String company;
    double price;
    int stock;

    Medicine(String name, String company, double price, int stock) {
        this.name = name;
        this.company = company;
        this.price = price;
        this.stock = stock;
    }

    public void display() {
        System.out.printf("%-15s %-15s ₹%-10.2f %-5d\n", name, company, price, stock);
    }
}

public class MedicalManagementSystem {

    static ArrayList<Medicine> medicines = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== Medical Management System ===");
            System.out.println("1. Add Medicine");
            System.out.println("2. View All Medicines");
            System.out.println("3. Search Medicine by Name");
            System.out.println("4. Delete Medicine");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> addMedicine();
                case 2 -> viewMedicines();
                case 3 -> searchMedicine();
                case 4 -> deleteMedicine();
                case 5 -> System.out.println("Exiting... Thanks for using the system.");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    }

    static void addMedicine() {
        System.out.print("Enter Medicine Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Company Name: ");
        String company = sc.nextLine();
        System.out.print("Enter Price: ₹");
        double price = sc.nextDouble();
        System.out.print("Enter Stock Quantity: ");
        int stock = sc.nextInt();

        medicines.add(new Medicine(name, company, price, stock));
        System.out.println("Medicine added successfully!");
    }

    static void viewMedicines() {
        if (medicines.isEmpty()) {
            System.out.println("No medicines available.");
            return;
        }

        System.out.printf("%-15s %-15s %-12s %-5s\n", "Name", "Company", "Price", "Stock");
        System.out.println("-------------------------------------------------------");
        for (Medicine m : medicines) {
            m.display();
        }
    }

    static void searchMedicine() {
        System.out.print("Enter name to search: ");
        String name = sc.nextLine();
        boolean found = false;

        for (Medicine m : medicines) {
            if (m.name.equalsIgnoreCase(name)) {
                System.out.println("Medicine Found:");
                m.display();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Medicine not found.");
        }
    }

    static void deleteMedicine() {
        System.out.print("Enter name to delete: ");
        String name = sc.nextLine();
        boolean removed = medicines.removeIf(m -> m.name.equalsIgnoreCase(name));

        if (removed) {
            System.out.println("Medicine deleted successfully.");
        } else {
            System.out.println("Medicine not found.");
        }
    }
}
