import java.util.Scanner;

public class ElectricityBillSystem {

    public static double calculateBill(int units) {
        double bill = 0;

        if (units <= 100) {
            bill = units * 1.5;
        } else if (units <= 300) {
            bill = 100 * 1.5 + (units - 100) * 2.5;
        } else if (units <= 500) {
            bill = 100 * 1.5 + 200 * 2.5 + (units - 300) * 4;
        } else {
            bill = 100 * 1.5 + 200 * 2.5 + 200 * 4 + (units - 500) * 6;
        }

        return bill;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Electricity Bill System ===");

        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter number of Units Consumed: ");
        int units = sc.nextInt();

        double amount = calculateBill(units);

        System.out.println("\n--- Electricity Bill ---");
        System.out.println("Customer Name : " + name);
        System.out.println("Units Consumed: " + units);
        System.out.printf("Bill Amount   : ₹%.2f\n", amount);

        sc.close();
    }
}
