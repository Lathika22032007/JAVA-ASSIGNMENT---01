package Class;
public class Category {
 protected int categoryId;
 protected String name;
 protected double monthlyLimit;
 protected double spentSoFar;
 public Category(int categoryId, String name, double monthlyLimit) {
     this.categoryId = categoryId;
     this.name = name;
     this.monthlyLimit = monthlyLimit;
     this.spentSoFar = 0.0;
 }
 public void addExpense(double amount) {
     spentSoFar += amount;
 }
 public double limitRemaining() {
     return monthlyLimit - spentSoFar;
 }
 public int getCategoryId() { return categoryId; }
 public String getName() { return name; }
 public double getMonthlyLimit() { return monthlyLimit; }
 public double getSpentSoFar() { return spentSoFar; }

 public void displayCategory() {
     System.out.println("Category: " + name + " | Limit: " + monthlyLimit + 
                        " | Spent: " + spentSoFar + " | Remaining: " + limitRemaining());
 }
}
class FixedCategory extends Category {
 public FixedCategory(int categoryId, String name, double monthlyLimit) {
     super(categoryId, name, monthlyLimit);
 }
 @Override
 public double limitRemaining() {
     return Math.max(0, monthlyLimit - spentSoFar);
 }
}
class VariableCategory extends Category {
 public VariableCategory(int categoryId, String name, double monthlyLimit) {
     super(categoryId, name, monthlyLimit);
 }
 @Override
 public double limitRemaining() {
     return monthlyLimit - spentSoFar;
 }
}

