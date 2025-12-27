public class Expense {
    private double amount;
    private ExpenseCategory category;
    private String description;

    public Expense(double amount, ExpenseCategory category, String description){
        this.amount = amount;
        this.category = category;
        this.description = description;
    }

    public double getAmount(){
        return amount;
    }

    public ExpenseCategory getCategory(){
        
        return category;
    }

    public String getDescription(){
        
        return description;
    }
}
