package com.expensetracker.app;

import java.util.Scanner;
import com.expensetracker.service.ExpenseManager;

public class ExpensetrackerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseManager manager = new ExpenseManager();

        int choice;

        do {
            // Menu
            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Search Expense");
            System.out.println("6. Monthly Report");
            System.out.println("7. Category Report");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Add Expense Selected");
                    // manager.addExpense(...);
                    break;

                case 2:
                    System.out.println("View Expenses Selected");
                    // manager.viewAllExpenses();
                    break;

                case 3:
                    System.out.println("Update Expense Selected");
                    // manager.updateExpense(...);
                    break;

                case 4:
                    System.out.println("Delete Expense Selected");
                    // manager.deleteExpense(...);
                    break;

                case 5:
                    System.out.println("Search Expense Selected");
                    // manager.searchExpense(...);
                    break;

                case 6:
                    System.out.println("Monthly Report Selected");
                    // manager.generateMonthlyReport(...);
                    break;

                case 7:
                    System.out.println("Category Report Selected");
                    // manager.generateCategoryReport();
                    break;

                case 8:
                    System.out.println("Thank you for using Expense Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }
}


