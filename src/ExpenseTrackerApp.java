import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExpenseTrackerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Expense> expenses = new ArrayList<>();

        System.out.print("Enter your monthly income: ");
        double monthlyIncome = scanner.nextDouble();

        boolean running = true;

        while (running){
            System.out.println("\n--- Expense Tracker Menu ---");
            System.out.println("1. Add Expense");
            System.out.println("2. View Summary");
            System.out.println("3. Exit");
            System.out.print("Choose an option no: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); //clear buffer

            switch (choice){
                case 1:
                    System.out.print("Enter expense amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter category: ");
                    String category = scanner.nextLine();

                    System.out.print("Enter description: ");
                    String description = scanner.nextLine();

                    expenses.add(new Expense(amount,category,description));
                    System.out.println("Expense added successfully.");
                    break;

                case 2:
                    double totalSpent =0;
                    for (Expense expense: expenses){
                        totalSpent+= expense.getAmount();
                    }

                    double remainingBalance = monthlyIncome - totalSpent;

                    System.out.println("\n--- Monthly Summary ---");
                    System.out.println("Income: " + monthlyIncome);
                    System.out.println("Total Spent: " + totalSpent);
                    System.out.println("Remaining Balance: " + remainingBalance);
                    break;

                case 3:
                    running = false;
                    System.out.println("Exiting Application.");
                    break;

                default:
                    System.out.println("Invalid option. Try again 1,2 or 3");
            }

        }

        scanner.close();
        expenses.add(new Expense(1200, "Food", "Groceries"));
        expenses.add(new Expense(3000, "Travel", "Cab charges"));
        expenses.add(new Expense(10000, "EMI", "Laptop EMI"));

        double totalSpent = 0;

        for (Expense expense : expenses){
            totalSpent += expense.getAmount();
        }

        double remainingBalance = monthlyIncome - totalSpent;

        System.out.println("Monthly Income: "+monthlyIncome);
        System.out.println("Total Spent: "+totalSpent);
        System.out.println("Remaining Balance: "+remainingBalance);

    }
    }