import java.time.LocalDate;

public interface Transaction {
    int getId();
    String getDescription();
    double getAmount();
    LocalDate getDate();
    String getCategory();
    void displayDetails();
}