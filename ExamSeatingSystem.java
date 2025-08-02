import java.util.*;

public class ExamSeatingSystem {

    static class Student {
        String name;
        String rollNo;

        Student(String name, String rollNo) {
            this.name = name;
            this.rollNo = rollNo;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows in exam hall: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns in exam hall: ");
        int cols = sc.nextInt();

        int totalSeats = rows * cols;

        System.out.print("Enter number of students: ");
        int studentCount = sc.nextInt();
        sc.nextLine(); // consume newline

        if (studentCount > totalSeats) {
            System.out.println("⚠️ Not enough seats for all students!");
            return;
        }

        List<Student> students = new ArrayList<>();

        for (int i = 0; i < studentCount; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = sc.nextLine();
            System.out.print("Enter roll number of student " + (i + 1) + ": ");
            String roll = sc.nextLine();
            students.add(new Student(name, roll));
        }

        // Seating arrangement
        System.out.println("\n--- Seating Arrangement ---");
        Student[][] hall = new Student[rows][cols];

        int index = 0;
        outer:
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (index < studentCount) {
                    hall[i][j] = students.get(index++);
                } else {
                    break outer;
                }
            }
        }

        // Print arrangement
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (hall[i][j] != null) {
                    System.out.print("[ " + hall[i][j].rollNo + " ]\t");
                } else {
                    System.out.print("[ empty ]\t");
                }
            }
            System.out.println();
        }

        sc.close();
    }
}
