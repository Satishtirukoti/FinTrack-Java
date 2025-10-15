public class MutualFund extends Investment {
    private double units;
    private double nav; // Net Asset Value
    
    public MutualFund(int id, String name, double units, double nav) {
        super(id, name, units * nav);
        this.units = units;
        this.nav = nav;
    }
    
    public void updateNAV(double newNAV) {
        this.nav = newNAV;
    }
    
    @Override
    public double getCurrentValue() {
        return units * nav;
    }
    
    @Override
    public double getReturns() {
        return ((getCurrentValue() - investedAmount) / investedAmount) * 100;
    }
    
    @Override
    public String getType() {
        return "MUTUAL_FUND";
    }
    
    public double getUnits() { 
        return units; 
    }
    
    public double getNAV() { 
        return nav; 
    }
}