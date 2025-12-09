import java.io.*;
import java.util.Scanner;

public class LoanProcessing {
    private static final String FILE_NAME = "loan_records.txt";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("===== LOAN PROCESSING SYSTEM =====");
        System.out.println("1. Apply for Loan");
        System.out.println("2. View Loan Records");
        System.out.print("Choose an option: ");
        int choice = input.nextInt();
        input.nextLine();

        switch (choice) {
            case 1 -> applyLoan(input);
            case 2 -> viewRecords();
            default -> System.out.println("Invalid choice!");
        }
    }

    private static void applyLoan(Scanner input) {
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            System.out.print("Enter applicant name: ");
            String name = input.nextLine();
            System.out.print("Enter monthly salary (KES): ");
            double salary = input.nextDouble();
            System.out.print("Enter loan amount (KES): ");
            double amount = input.nextDouble();
            System.out.print("Enter credit score (0-100): ");
            int score = input.nextInt();

            String status;
            if (score >= 70 && amount <= salary * 5) status = "Approved";
            else if (score >= 50 && amount <= salary * 3) status = "Partially Approved";
            else status = "Rejected";

            out.printf("%s | Salary: %.2f | Loan: %.2f | Score: %d | Status: %s%n",
                    name, salary, amount, score, status);

            System.out.println("\nLoan processed successfully! Status: " + status);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void viewRecords() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            System.out.println("\n--- Loan Records ---");
            String line;
            while ((line = br.readLine()) != null)
                System.out.println(line);
        } catch (IOException e) {
            System.out.println("No records found.");
        }
    }
}