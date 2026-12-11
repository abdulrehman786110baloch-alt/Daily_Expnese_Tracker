// Main.java - Main Application Menu for Daily Expense Tracker
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseTracker tracker = new ExpenseTracker();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("========================================");
        System.out.println("         DAILY EXPENSE TRACKER          ");
        System.out.println("========================================");

        while (!exit) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add New Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. View Total Expenses");
            System.out.println("4. Filter Expenses by Category");
            System.out.println("5. Delete Expense by ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice (1-6): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 6.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter expense title: ");
                    String title = scanner.nextLine().trim();

                    System.out.print("Enter amount (Rs.): ");
                    double amount;
                    try {
                        amount = Double.parseDouble(scanner.nextLine().trim());
                        if (amount <= 0) {
                            System.out.println("Amount must be positive!");
                            break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid amount! Please enter a valid number.");
                        break;
                    }

                    System.out.println("Select Category:");
                    System.out.println("  1. Food");
                    System.out.println("  2. Transport");
                    System.out.println("  3. Bills");
                    System.out.println("  4. Education");
                    System.out.println("  5. Shopping");
                    System.out.println("  6. Other");
                    System.out.print("Enter category choice (1-6) or type name: ");
                    String catInput = scanner.nextLine().trim();
                    String category;
                    switch (catInput) {
                        case "1": category = "Food"; break;
                        case "2": category = "Transport"; break;
                        case "3": category = "Bills"; break;
                        case "4": category = "Education"; break;
                        case "5": category = "Shopping"; break;
                        case "6": category = "Other"; break;
                        default: category = catInput.isEmpty() ? "Other" : catInput; break;
                    }

                    System.out.print("Enter date (e.g. 2026-11-20 or press Enter for Today): ");
                    String date = scanner.nextLine().trim();
                    if (date.isEmpty()) {
                        date = "2026-11-20";
                    }

                    tracker.addExpense(title, amount, category, date);
                    break;

                case 2:
                    tracker.viewAllExpenses();
                    break;

                case 3:
                    System.out.printf("\nTotal Expenses: Rs. %.2f\n", tracker.calculateTotal());
                    break;

                case 4:
                    System.out.print("Enter category to filter (Food, Transport, Bills, Education, Shopping, Other): ");
                    String filterCat = scanner.nextLine().trim();
                    tracker.filterByCategory(filterCat);
                    break;

                case 5:
                    System.out.print("Enter expense ID to delete: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        tracker.deleteExpense(id);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID! Please enter a valid numeric ID.");
                    }
                    break;

                case 6:
                    exit = true;
                    System.out.println("\nThank you for using Daily Expense Tracker. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option! Please select between 1 and 6.");
            }
        }

        scanner.close();
    }
}
