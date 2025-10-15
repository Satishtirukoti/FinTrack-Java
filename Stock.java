public class Stock extends Investment {
    private int quantity;
    private double buyPrice;
    private double currentPrice;
    
    public Stock(int id, String name, int quantity, double buyPrice, double currentPrice) {
        super(id, name, quantity * buyPrice);
        this.quantity = quantity;
        this.buyPrice = buyPrice;
        this.currentPrice = currentPrice;
    }
    
    public void updateCurrentPrice(double newPrice) {
        this.currentPrice = newPrice;
    }
    
    @Override
    public double getCurrentValue() {
        return quantity * currentPrice;
    }
    
    @Override
    public double getReturns() {
        return ((getCurrentValue() - investedAmount) / investedAmount) * 100;
    }
    
    @Override
    public String getType() {
        return "STOCK";
    }
    
    public int getQuantity() { 
        return quantity; 
    }
    
    public double getBuyPrice() { 
        return buyPrice; 
    }
    
    public double getCurrentPrice() { 
        return currentPrice; 
    }
}