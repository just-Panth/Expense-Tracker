package app.expensetracker;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ExpenseManager {
    private List<Expense> expenses = new ArrayList<>();
    private Path storage;

    public ExpenseManager(Path storage) {
        this.storage = storage;
        load();
    }

    public void add(Expense e) {
        expenses.add(e);
        save();
    }

    public List<Expense> all() {
        return Collections.unmodifiableList(expenses);
    }

    public List<Expense> filterByCategory(String category) {
        return expenses.stream().filter(e -> e.getCategory().equalsIgnoreCase(category)).collect(Collectors.toList());
    }

    public double total() {
        return expenses.stream().mapToDouble(Expense::getAmount).sum();
    }

    private void load() {
        if (!Files.exists(storage)) return;
        try (BufferedReader r = Files.newBufferedReader(storage)) {
            String line;
            while ((line = r.readLine()) != null) {
                Expense e = Expense.fromCsvLine(line);
                if (e != null) expenses.add(e);
            }
        } catch (IOException ex) {
            System.err.println("Failed to load expenses: " + ex.getMessage());
        }
    }

    private void save() {
        try (BufferedWriter w = Files.newBufferedWriter(storage)) {
            for (Expense e : expenses) w.write(e.toCsvLine() + System.lineSeparator());
        } catch (IOException ex) {
            System.err.println("Failed to save expenses: " + ex.getMessage());
        }
    }
}
