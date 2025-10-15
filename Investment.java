import java.time.LocalDate;

public abstract class Investment {
    protected int id;
    protected String name;
    protected double investedAmount;
    protected LocalDate purchaseDate;
    
    public Investment(int id, String name, double investedAmount) {
        this.id = id;
        this.name = name;
        this.investedAmount = investedAmount;
        this.purchaseDate = LocalDate.now();
    }
    
    public abstract double getCurrentValue();
    public abstract double getReturns();
    public abstract String getType();
    
    public int getId() { 
        return id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public double getInvestedAmount() { 
        return investedAmount; 
    }
    
    public LocalDate getPurchaseDate() { 
        return purchaseDate; 
    }
    
    public void displayDetails() {
        System.out.printf("ID: %d | %s | Type: %s | Invested: ₹%.2f | Current: ₹%.2f | Returns: %.2f%%\n",
            id, name, getType(), investedAmount, getCurrentValue(), getReturns());
    }
}