import java.time.LocalDate;

public class Income implements Transaction {
    private static int idCounter = 2000;
    private int id;
    private String description;
    private double amount;
    private LocalDate date;
    private String category;
    private String source;
    
    public Income(String description, double amount, String category, String source) {
        this.id = idCounter++;
        this.description = description;
        this.amount = amount;
        this.date = LocalDate.now();
        this.category = category;
        this.source = source;
    }
    
    @Override
    public int getId() { 
        return id; 
    }
    
    @Override
    public String getDescription() { 
        return description; 
    }
    
    @Override
    public double getAmount() { 
        return amount; 
    }
    
    @Override
    public LocalDate getDate() { 
        return date; 
    }
    
    @Override
    public String getCategory() { 
        return category; 
    }
    
    public String getSource() { 
        return source; 
    }
    
    @Override
    public void displayDetails() {
        System.out.printf("ID: %d | %s | ₹%.2f | %s | %s | %s\n",
            id, date, amount, category, source, description);
    }
}