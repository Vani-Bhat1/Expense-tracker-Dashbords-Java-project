package tracker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        ExpenseManager manager = new ExpenseManager();
        manager.loadFromFile();

        Scanner sc = new Scanner(System.in);

        System.out.print("Set your budget: ");
        double budget = sc.nextDouble();
        sc.nextLine();

        while (true) {
            System.out.println("\n--- Smart Expense Tracker ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. View Total Spent");
            System.out.println("4. Category Summary");
            System.out.println("5. Monthly Summary");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter category: ");
                String category = sc.nextLine();

                System.out.print("Enter amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();

                System.out.print("Enter date (DD-MM-YYYY): ");
                String date = sc.nextLine();

                manager.addExpense(new Expense(category, amount, date));
                manager.checkBudget(budget);

            } else if (choice == 6) {
                System.out.println("Exiting...");
                break;
            }
        }
        sc.close();
    }
}