
package com.expensetracker.storage;

import java.io.*;
import java.math.BigDecimal;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.expensetracker.model.Expense;
import com.expensetracker.model.Category;

public class ExpenseFileHandler {

    private final String FILE_NAME = "expenses.csv";

    // 1. Create CSV file
    public void createFileIfNotExists() {

        File file = new File(FILE_NAME);

        try {
            if (!file.exists()) {
                file.createNewFile();

                FileWriter writer = new FileWriter(file);
                writer.write("ID,Date,Category,Amount,Description\n");
                writer.close();

                System.out.println("CSV file created successfully.");
            }
        } catch (IOException e) {
            System.out.println("File creation error: " + e.getMessage());
        }
    }

    // 2. Load expenses from CSV
    public List<Expense> loadExpenses() {

        List<Expense> expenses = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            reader.readLine(); // Skip header

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", 5);

                if (data.length == 5) {

                    int id = Integer.parseInt(data[0]);
                    LocalDate date = LocalDate.parse(data[1]);
                    Category category = Category.valueOf(data[2]);
                    double amount = Double.parseDouble(data[3]);
                    String description = data[4];

                    Expense expense = new Expense(
                            id, date, category, amount, description);

                    expenses.add(expense);
                }
            }

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
        }

        return expenses;
    }

    // 3. Save expenses into CSV
    public void saveExpenses(List<Expense> expenses) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            writer.write("ID,Date,Category,Amount,Description");
            writer.newLine();

            for (Expense expense : expenses) {

                writer.write(
                        expense.getId() + "," +
                                expense.getDate() + "," +
                                expense.getCategory() + "," +
                                expense.getAmount() + "," +
                                expense.getDescription().replace(",", " ")
                );

                writer.newLine();
            }

            System.out.println("Expenses saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    // 4. Export expenses into another CSV file
    public void exportExpenses(List<Expense> expenses, String fileName) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            writer.write("ID,Date,Category,Amount,Description");
            writer.newLine();

            for (Expense expense : expenses) {

                writer.write(
                        expense.getId() + "," +
                                expense.getDate() + "," +
                                expense.getCategory() + "," +
                                expense.getAmount() + "," +
                                expense.getDescription().replace(",", " ")
                );

                writer.newLine();
            }

            System.out.println("Expenses exported successfully.");

        } catch (IOException e) {
            System.out.println("Export error: " + e.getMessage());
        }
    }
}
