package app.expensetracker;

import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ExpenseManager mgr = new ExpenseManager(Paths.get("expenses.csv"));
        System.out.println("=== Expense Tracker ===");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> addExpense(mgr);
                case "2" -> viewAll(mgr);
                case "3" -> filterByCategory(mgr);
                case "4" -> showTotal(mgr);
                case "0" -> { running = false; System.out.println("Goodbye!"); }
                default -> System.out.println("Invalid option. Try again."); 
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n1) Add expense\n2) View all expenses\n3) Filter by category\n4) Show total\n0) Exit\nChoose:"); 
    }

    private static void addExpense(ExpenseManager mgr) {
        try {
            System.out.print("Date (YYYY-MM-DD): "); 
            String dateS = sc.nextLine().trim();
            LocalDate d = LocalDate.parse(dateS);
            System.out.print("Category: "); String cat = sc.nextLine().trim();
            System.out.print("Description: "); String desc = sc.nextLine().trim();
            System.out.print("Amount: "); double amt = Double.parseDouble(sc.nextLine().trim());
            mgr.add(new Expense(d, cat, desc, amt));
            System.out.println("Added.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format."); 
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount."); 
        }
    }

    private static void viewAll(ExpenseManager mgr) {
        List<Expense> all = mgr.all();
        if (all.isEmpty()) { System.out.println("No expenses recorded."); return; }
        System.out.println("Date | Category | Description | Amount");
        System.out.println("----------------------------------------------------");
        all.forEach(System.out::println);
    }

    private static void filterByCategory(ExpenseManager mgr) {
        System.out.print("Category to filter: "); String c = sc.nextLine().trim();
        List<Expense> list = mgr.filterByCategory(c);
        if (list.isEmpty()) System.out.println("No expenses in that category.");
        else list.forEach(System.out::println);
    }

    private static void showTotal(ExpenseManager mgr) {
        System.out.printf("Total: %.2f%n", mgr.total());
    }
}
