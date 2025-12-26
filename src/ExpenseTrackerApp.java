import java.util.ArrayList;
import java.util.List;

public class ExpenseTrackerApp {
    public static void main(String[] args) {
        double monthlyIncome = 37000;

        List<Expense> expenses = new ArrayList<>();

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