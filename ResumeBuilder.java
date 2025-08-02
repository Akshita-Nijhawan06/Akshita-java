import java.util.Scanner;

public class ResumeBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter your Education: ");
        String education = sc.nextLine();

        System.out.print("Enter your Skills: ");
        String skills = sc.nextLine();

        System.out.println("\n--- Resume ---");
        System.out.println("Name: " + name);
        System.out.println("Education: " + education);
        System.out.println("Skills: " + skills);

        sc.close(); // Good practice to close the scanner
    }
}
