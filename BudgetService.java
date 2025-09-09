package Class;
import java.time.LocalDate;
import java.util.*;
public class BudgetService {
 private List<Category> categories;
 private List<Transaction> transactions;
 private double totalIncome;
 public BudgetService() {
     categories = new ArrayList<>();
     transactions = new ArrayList<>();
     totalIncome = 0.0;
 }
 public void addCategory(Category category) {
     categories.add(category);
 }
 public List<Category> getCategories() {
     return categories;
 }
 public void addIncome(int txnId, double amount, String note) {
     Transaction txn = new Transaction(txnId, "INCOME", amount, LocalDate.now(), null, note);
     transactions.add(txn);
     totalIncome += amount;
 }
 public void addExpense(int txnId, double amount, Category category) {
     addExpense(txnId, amount, category, ""); // default note
 }
 public void addExpense(int txnId, double amount, Category category, String note) {
     Transaction txn = new VariableExpense(txnId, amount, LocalDate.now(), category, note);
     transactions.add(txn);
     category.addExpense(amount);
 }
 public void addExpense(int txnId, double amount, Category category, String note, String tag) {
     addExpense(txnId, amount, category, note + " [" + tag + "]");
 }
 public void monthlyReport() {
     System.out.println("\n==== Monthly Report ====");
     System.out.println("Total Income: " + totalIncome);
     double totalExpense = transactions.stream()
             .filter(t -> t.getType().equals("EXPENSE"))
             .mapToDouble(Transaction::getAmount)
             .sum();
     System.out.println("Total Expenses: " + totalExpense);
     System.out.println("Net Savings: " + (totalIncome - totalExpense));

     System.out.println("\nCategory-wise Summary:");
     for (Category c : categories) {
         c.displayCategory();
     }
     System.out.println("\nTop Spending Categories:");
     categories.stream()
             .sorted((a, b) -> Double.compare(b.getSpentSoFar(), a.getSpentSoFar()))
             .limit(3)
             .forEach(c -> System.out.println(c.getName() + " -> " + c.getSpentSoFar()));
 }
 public void displayAllTransactions() {
     System.out.println("\n==== All Transactions ====");
     for (Transaction t : transactions) {
         t.displayTransaction();
     }
 }
}
