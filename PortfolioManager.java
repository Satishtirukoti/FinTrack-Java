public interface PortfolioManager {
    void addInvestment(Investment investment);
    void removeInvestment(int id);
    double getTotalInvestedAmount();
    double getTotalCurrentValue();
    double getTotalReturns();
    void displayPortfolio();
}