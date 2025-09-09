package Class;
public class BudgetAppMain {
 public static void main(String[] args) {
     User user = new User(1, "Alice", "alice@example.com", "INR");
     user.addProfile("Personal");
     user.addProfile("Family");
     user.displayUser();
     BudgetService service = new BudgetService();
     Category food = new FixedCategory(101, "Food", 10000);
     Category travel = new VariableCategory(102, "Travel", 5000);
     Category shopping = new VariableCategory(103, "Shopping", 8000);
     service.addCategory(food);
     service.addCategory(travel);
     service.addCategory(shopping);
     service.addIncome(1, 50000, "Monthly Salary");
     service.addExpense(2, 2000, food);
     service.addExpense(3, 1500, travel, "Cab rides");
     service.addExpense(4, 3000, shopping, "Clothes", "Discounted");
     service.displayAllTransactions();
     service.monthlyReport();
 }
}






