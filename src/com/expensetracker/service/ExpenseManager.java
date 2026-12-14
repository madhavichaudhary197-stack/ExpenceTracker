
package com.expensetracker.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.expensetracker.model.Expense;
import com.expensetracker.model.Category;
import com.expensetracker.storage.ExpenseFileHandler;
import com.expensetracker.exception.InvalidExpenseException;

public class ExpenseManager {

    private List<Expense> expenses;
    private ExpenseFileHandler fileHandler;
    private int nextId;

    // 1. Constructor
    public ExpenseManager() {
        expenses = new ArrayList<>();
        fileHandler = new ExpenseFileHandler();

        fileHandler.createFileIfNotExists();

        expenses = fileHandler.loadExpenses();

        nextId = expenses.stream()
                .mapToInt(Expense::getId)
                .max()
                .orElse(0) + 1;
    }

    // 2. Add Expense
    public void addExpense(LocalDate date, Category category,
                           double amount, String description)
            throws InvalidExpenseException {

        if (date == null) {
            throw new InvalidExpenseException("Date cannot be null");
        }

        if (category == null) {
            throw new InvalidExpenseException("Category cannot be null");
        }

        if (amount <= 0) {
            throw new InvalidExpenseException(
                    "Amount must be greater than zero");
        }

        if (description == null || description.trim().isEmpty()) {
            throw new InvalidExpenseException(
                    "Description cannot be empty");
        }

        Expense expense = new Expense(
                nextId, date, category, amount, description.trim());

        expenses.add(expense);
        nextId++;

        saveAll();
    }

    // 3. View All Expenses
    public List<Expense> getAllExpenses() {

        return expenses.stream()
                .sorted(Comparator.comparing(Expense::getDate).reversed())
                .collect(Collectors.toList());
    }

    // 4. Delete Expense
    public boolean deleteExpense(int id) {

        boolean removed = expenses.removeIf(
                expense -> expense.getId() == id);

        if (removed) {
            saveAll();
        }

        return removed;
    }

    // 5. Update Expense
    public boolean updateExpense(int id, LocalDate date,
                                 Category category, double amount,
                                 String description)
            throws InvalidExpenseException {

        if (date == null || category == null) {
            throw new InvalidExpenseException(
                    "Date and category are required");
        }

        if (amount <= 0) {
            throw new InvalidExpenseException(
                    "Amount must be greater than zero");
        }

        if (description == null || description.trim().isEmpty()) {
            throw new InvalidExpenseException(
                    "Description cannot be empty");
        }

        for (Expense expense : expenses) {

            if (expense.getId() == id) {

                expense.setDate(date);
                expense.setCategory(category);
                expense.setAmount(amount);
                expense.setDescription(description.trim());

                saveAll();
                return true;
            }
        }

        return false;
    }

    // 6. Filter Expenses by Category
    public List<Expense> filterByCategory(Category category) {

        return expenses.stream()
                .filter(e -> e.getCategory() == category)
                .collect(Collectors.toList());
    }

    // 7. Filter Expenses by Month
    public List<Expense> filterByMonth(YearMonth month) {

        return expenses.stream()
                .filter(e -> YearMonth.from(e.getDate()).equals(month))
                .collect(Collectors.toList());
    }

    // 8. Calculate Grand Total
    public double getGrandTotal() {

        return expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // 9. Category-wise Total
    public Map<Category, Double> getCategoryWiseTotal() {

        return expenses.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.summingDouble(Expense::getAmount)
                ));
    }

    // 10. Find Highest Expense
    public Expense getHighestExpense() {

        return expenses.stream()
                .max(Comparator.comparingDouble(Expense::getAmount))
                .orElse(null);
    }

    // 11. Calculate Category Percentage
    public Map<Category, Double> getCategoryPercentages() {

        double total = getGrandTotal();

        if (total == 0) {
            return Map.of();
        }

        return getCategoryWiseTotal().entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> (entry.getValue() / total) * 100
                ));
    }

    // 12. Export Expenses
    public void exportExpenses(List<Expense> filteredExpenses,
                               String fileName) {

        fileHandler.exportExpenses(filteredExpenses, fileName);
    }

    // 13. Save Expenses
    public void saveAll() {

        fileHandler.saveExpenses(expenses);
    }
}
