package ExpenseTrackerApp.java.com.expensetracker;

import java.time.LocalDate;

import com.expensetracker.model.Expense;
import com.expensetracker.model.Category;



public class ExpensetrackerApp {

    public static void main(String[] args){


        Expense e1 = new Expense(
                1,
                LocalDate.now(),
                Category.FOOD,
                250.50,
                "Lunch"
        );

        System.out.println("Expense ID: " + e1.getId());
        System.out.println("Date: " + e1.getDate());
        System.out.println("Category: " + e1.getCategory());
        System.out.println("Amount: " + e1.getAmount());
        System.out.println("Description: " + e1.getDescription());

    }



}
