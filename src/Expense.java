// Expense.java - Represents a single Expense (Demonstrates Encapsulation)
public class Expense {
    // Private variables (Data Hiding)
    private int id;
    private String title;
    private double amount;
    private String category;
    private String date;

    // Parameterized Constructor
    public Expense(int id, String title, double amount, String category, String date) {
        this.id = id;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Getters and Setters (Encapsulation)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    // Method to display expense details
    public void displayExpense() {
        System.out.printf("%-5d | %-25s | Rs. %-10.2f | %-15s | %-12s\n", 
            id, title, amount, category, date);
    }
}
