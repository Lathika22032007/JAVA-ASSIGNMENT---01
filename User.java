package Class;
import java.util.ArrayList;
import java.util.List;
public class User {
 private int userId;
 private String name;
 private String email;
 private String currency;
 private List<String> profiles;   
 public User(int userId, String name, String email, String currency) {
     this.userId = userId;
     this.name = name;
     this.email = email;
     this.currency = currency;
     this.profiles = new ArrayList<>();
 }
 public void addProfile(String profile) {
     profiles.add(profile);
 }
 public int getUserId() { return userId; }
 public String getName() { return name; }
 public String getEmail() { return email; }
 public String getCurrency() { return currency; }
 public List<String> getProfiles() { return profiles; }
 public void setCurrency(String currency) { this.currency = currency; }
 public void displayUser() {
     System.out.println("User: " + name + " (" + email + "), Currency: " + currency);
     System.out.println("Profiles: " + profiles);
 }
}
