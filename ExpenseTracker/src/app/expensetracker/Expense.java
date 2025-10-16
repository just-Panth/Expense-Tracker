package app.expensetracker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Expense {
    private LocalDate date;
    private String category;
    private String description;
    private double amount;

    private static final DateTimeFormatter fmt = DateTimeFormatter.ISO_LOCAL_DATE;

    public Expense(LocalDate date, String category, String description, double amount) {
        this.date = date;
        this.category = category;
        this.description = description;
        this.amount = amount;
    }

    public LocalDate getDate() { return date; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }

    public String toCsvLine() {
        // date,category,description,amount
        return date.format(fmt) + "," + escape(category) + "," + escape(description) + "," + amount;
    }

    public static Expense fromCsvLine(String line) {
        String[] parts = line.split(",", 4);
        if (parts.length < 4) return null;
        LocalDate d = LocalDate.parse(parts[0], fmt);
        String cat = unescape(parts[1]);
        String desc = unescape(parts[2]);
        double amt = Double.parseDouble(parts[3]);
        return new Expense(d, cat, desc, amt);
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\").replace(",", ";"); // simple escaping
    }

    private static String unescape(String s) {
        return s.replace(";", ",").replace("\\\\", "\\");
    }

    @Override
    public String toString() {
        return String.format("%s | %-10s | %-20s | %.2f", date, category, description, amount);
    }
}
