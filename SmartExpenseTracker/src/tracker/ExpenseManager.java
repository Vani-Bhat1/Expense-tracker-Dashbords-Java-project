package tracker;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.io.*;
import java.util.Map;
import java.io.FileWriter;
import java.io.IOException;

public class ExpenseManager {
    private ArrayList<Expense> expenses = new ArrayList<>();

    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveToFile(expense);
    }
    private void saveToFile(Expense expense) {
        try {
            FileWriter fw = new FileWriter("expenses.txt", true);
            fw.write(
                expense.getCategory() + "," +
                expense.getAmount() + "," +
                expense.getDate() + "\n"
            );
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving expense to file");
        }
    }

    public void showExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses added yet.");
            return;
        }

        for (Expense e : expenses) {
            System.out.println(e);
        }
    }
    public void showTotalSpent() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.println("Total money spent: ₹" + total);
    }
    public void showCategoryWiseSummary() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses to summarize.");
            return;
        }

        HashMap<String, Double> map = new HashMap<>();

        for (Expense e : expenses) {
            map.put(
                e.getCategory(),
                map.getOrDefault(e.getCategory(), 0.0) + e.getAmount()
            );
        }

        System.out.println("\n--- Category Wise Summary ---");
        for (String category : map.keySet()) {
            System.out.println(category + " : ₹" + map.get(category));
        }
    }
    public void showMonthlyTotal(String monthYear) {
        double total = 0;

        for (Expense e : expenses) {
            if (e.getDate().endsWith(monthYear)) {
                total += e.getAmount();
            }
        }

        System.out.println("Total spent in " + monthYear + " : ₹" + total);
    }
    public void saveToFile() {
        try (FileWriter fw = new FileWriter("expenses.txt")) {
            for (Expense e : expenses) {
                fw.write(e.getCategory() + "," + e.getAmount() + "," + e.getDate() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }
    public void loadFromFile() {
        File file = new File("expenses.txt");
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                expenses.add(new Expense(
                    parts[0],
                    Double.parseDouble(parts[1]),
                    parts[2]
                ));
            }
        } catch (IOException e) {
            System.out.println("Error loading data.");
        }
    }
    public void checkBudget(double budget) {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }

        if (total > budget) {
            System.out.println("⚠ WARNING! Budget exceeded!");
        } else {
            System.out.println("Remaining budget: ₹" + (budget - total));
        }
    }
    public Map<String, Double> getCategorySummary() {
        Map<String, Double> summary = new HashMap<>();

        for (Expense e : expenses) {
            summary.put(
                e.getCategory(),
                summary.getOrDefault(e.getCategory(), 0.0) + e.getAmount()
            );
        }
        return summary;
    }
    public Map<String, Double> getMonthlySummary() {
        Map<String, Double> summary = new HashMap<>();

        for (Expense e : expenses) {
            String month = e.getDate().substring(3, 10); // MM-YYYY
            summary.put(
                month,
                summary.getOrDefault(month, 0.0) + e.getAmount()
            );
        }
        return summary;
    }
}