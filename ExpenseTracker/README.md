# ExpenseTracker (Console)

Simple Java console application to track expenses. Data is stored in `expenses.csv` (CSV-like format) in the working directory.

## Structure
- src/app/expensetracker/Expense.java
- src/app/expensetracker/ExpenseManager.java
- src/app/expensetracker/Main.java

## How to run
1. Compile:
   ```
   javac -d out src/app/expensetracker/*.java
   ```
2. Run:
   ```
   java -cp out app.expensetracker.Main
   ```

## Features
- Add expense (date, category, description, amount)
- View all expenses
- Filter by category
- Show total expenses

## Notes
This is file-based for simplicity. You can later replace storage with a database (JDBC) or enhance parsing/escaping.
