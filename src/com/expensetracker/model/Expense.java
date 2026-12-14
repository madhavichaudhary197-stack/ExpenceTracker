package com.expensetracker.model;


import com.expensetracker.model.Category;

    import java.time.LocalDate;

    public class Expense {

        private int id;
        private LocalDate date;
        private Category category;
        private double amount;
        private String description;

        public Expense(int id, LocalDate date, Category category, double amount, String description) {

            this.id = id;
            this.date = date;
            this.category = category;
            this.amount = amount;
            this.description = description;
        }

        public int getId() {
            return id;
        }

        public LocalDate getDate() {
            return date;
        }

        public void setDate(LocalDate date) {
            this.date = date;
        }

        public Category getCategory() {
            return category;
        }

        public void setCategory(Category category) {
            this.category = category;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        @Override
        public String toString() {

            return "ID: " + id +
                    ", Date: " + date +
                    ", Category: " + category +
                    ", Amount: " + amount +
                    ", Description: " + description;
        }
    }