package Class;
import java.time.LocalDate;
public class Transaction {
 protected int txnId;
 protected String type;
 protected double amount;
 protected LocalDate date;
 protected Category category;
 protected String note;
 public Transaction(int txnId, String type, double amount, LocalDate date, Category category, String note) {
     this.txnId = txnId;
     this.type = type;
     this.amount = amount;
     this.date = date;
     this.category = category;
     this.note = note;
 }
 public int getTxnId() { return txnId; }
 public String getType() { return type; }
 public double getAmount() { return amount; }
 public LocalDate getDate() { return date; }
 public Category getCategory() { return category; }
 public String getNote() { return note; }
 public void displayTransaction() {
     System.out.println("TxnID: " + txnId + " | Type: " + type + " | Amount: " + amount +
                        " | Category: " + (category != null ? category.getName() : "N/A") +
                        " | Note: " + note + " | Date: " + date);
 }
}
class FixedExpense extends Transaction {
 public FixedExpense(int txnId, double amount, LocalDate date, Category category, String note) {
     super(txnId, "EXPENSE", amount, date, category, note);
 }
}
class VariableExpense extends Transaction {
 public VariableExpense(int txnId, double amount, LocalDate date, Category category, String note) {
     super(txnId, "EXPENSE", amount, date, category, note);
 }
}
