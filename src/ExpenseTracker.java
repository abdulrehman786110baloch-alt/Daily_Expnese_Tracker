// ExpenseTracker.java - Manages the collection of expenses (Demonstrates OOP Abstraction and Operations)
import java.util.ArrayList;

public class ExpenseTracker {
    // List to store expense objects
    private ArrayList<Expense> expenses;
    private int nextId;

    // Constructor
    public ExpenseTracker() {
        expenses = new ArrayList<>();
        nextId = 1;
        loadSampleData(); // Pre-load sample data for quick testing
    }

    // Add pre-loaded sample records
    private void loadSampleData() {
        expenses.add(new Expense(nextId++, "Lunch with Friends", 450.0, "Food", "2026-11-20"));
        expenses.add(new Expense(nextId++, "Bus Fare", 120.0, "Transport", "2026-11-20"));
        expenses.add(new Expense(nextId++, "Notebook & Stationery", 280.0, "Education", "2026-11-19"));
        expenses.add(new Expense(nextId++, "Mobile Internet Package", 350.0, "Bills", "2026-11-18"));
    }

    // 1. Add new expense
    public void addExpense(String title, double amount, String category, String date) {
        Expense newExpense = new Expense(nextId++, title, amount, category, date);
        expenses.add(newExpense);
        System.out.println("\n[Success] Expense added successfully with ID: " + newExpense.getId());
    }

    // 2. View all expenses
    public void viewAllExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("\nNo expenses recorded yet.");
            return;
        }

        System.out.println("\n--------------------------------------------------------------------------------");
        System.out.printf("%-5s | %-25s | %-14s | %-15s | %-12s\n", "ID", "Title", "Amount", "Category", "Date");
        System.out.println("--------------------------------------------------------------------------------");
        for (Expense exp : expenses) {
            exp.displayExpense();
        }
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("Total Records: %d | Total Spending: Rs. %.2f\n", expenses.size(), calculateTotal());
        System.out.println("--------------------------------------------------------------------------------");
    }

    // 3. Calculate total spending
    public double calculateTotal() {
        double total = 0;
        for (Expense exp : expenses) {
            total += exp.getAmount();
        }
        return total;
    }

    // 4. Filter by category
    public void filterByCategory(String category) {
        boolean found = false;
        System.out.println("\n--- Filtered Expenses for Category: " + category + " ---");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-5s | %-25s | %-14s | %-15s | %-12s\n", "ID", "Title", "Amount", "Category", "Date");
        System.out.println("--------------------------------------------------------------------------------");
        for (Expense exp : expenses) {
            if (exp.getCategory().equalsIgnoreCase(category.trim())) {
                exp.displayExpense();
                found = true;
            }
        }
        System.out.println("--------------------------------------------------------------------------------");
        if (!found) {
            System.out.println("No expenses found under category: " + category);
        }
    }

    // 5. Delete expense by ID
    public boolean deleteExpense(int id) {
        for (int i = 0; i < expenses.size(); i++) {
            if (expenses.get(i).getId() == id) {
                Expense removed = expenses.remove(i);
                System.out.println("\n[Success] Expense '" + removed.getTitle() + "' (ID: " + id + ") deleted successfully.");
                return true;
            }
        }
        System.out.println("\n[Error] Expense with ID " + id + " not found.");
        return false;
    }
}
