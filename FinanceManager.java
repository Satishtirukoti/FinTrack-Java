import java.util.*;

public class FinanceManager implements FinancialAnalyzer, PortfolioManager {
    private List<Transaction> transactions;
    private List<Investment> investments;
    private double accountBalance;
    
    public FinanceManager(double initialBalance) {
        this.transactions = new ArrayList<>();
        this.investments = new ArrayList<>();
        this.accountBalance = initialBalance;
    }
    
    // Transaction Management
    public void addExpense(Expense expense) {
        transactions.add(expense);
        accountBalance -= expense.getAmount();
        System.out.println("✓ Expense added! Current balance: ₹" + accountBalance);
    }
    
    public void addIncome(Income income) {
        transactions.add(income);
        accountBalance += income.getAmount();
        System.out.println("✓ Income added! Current balance: ₹" + accountBalance);
    }
    
    public void viewAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        
        System.out.println("\n=== ALL TRANSACTIONS ===");
        System.out.println("EXPENSES:");
        for (Transaction t : transactions) {
            if (t instanceof Expense) {
                t.displayDetails();
            }
        }
        
        System.out.println("\nINCOME:");
        for (Transaction t : transactions) {
            if (t instanceof Income) {
                t.displayDetails();
            }
        }
    }
    
    public void viewExpensesByCategory(String category) {
        System.out.println("\n=== EXPENSES IN CATEGORY: " + category + " ===");
        boolean found = false;
        for (Transaction t : transactions) {
            if (t instanceof Expense && t.getCategory().equalsIgnoreCase(category)) {
                t.displayDetails();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No expenses found in this category.");
        }
    }
    
    // FinancialAnalyzer Implementation
    @Override
    public double calculateTotalExpenses() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t instanceof Expense) {
                total += t.getAmount();
            }
        }
        return total;
    }
    
    @Override
    public double calculateTotalIncome() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t instanceof Income) {
                total += t.getAmount();
            }
        }
        return total;
    }
    
    @Override
    public double calculateNetSavings() {
        return calculateTotalIncome() - calculateTotalExpenses();
    }
    
    @Override
    public void generateMonthlyReport() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       MONTHLY FINANCIAL REPORT         ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        double totalIncome = calculateTotalIncome();
        double totalExpenses = calculateTotalExpenses();
        double netSavings = calculateNetSavings();
        
        System.out.printf("Total Income:    ₹%.2f\n", totalIncome);
        System.out.printf("Total Expenses:  ₹%.2f\n", totalExpenses);
        System.out.printf("Net Savings:     ₹%.2f\n", netSavings);
        System.out.printf("Current Balance: ₹%.2f\n", accountBalance);
        
        if (totalIncome > 0) {
            double savingsRate = (netSavings / totalIncome) * 100;
            System.out.printf("Savings Rate:    %.2f%%\n", savingsRate);
        }
        
        // Category-wise breakdown
        Map<String, Double> categoryExpenses = new HashMap<>();
        for (Transaction t : transactions) {
            if (t instanceof Expense) {
                String category = t.getCategory();
                categoryExpenses.put(category, 
                    categoryExpenses.getOrDefault(category, 0.0) + t.getAmount());
            }
        }
        
        if (!categoryExpenses.isEmpty()) {
            System.out.println("\n--- Expenses by Category ---");
            for (Map.Entry<String, Double> entry : categoryExpenses.entrySet()) {
                double percentage = (entry.getValue() / totalExpenses) * 100;
                System.out.printf("%s: ₹%.2f (%.2f%%)\n", 
                    entry.getKey(), entry.getValue(), percentage);
            }
        }
    }
    
    // PortfolioManager Implementation
    @Override
    public void addInvestment(Investment investment) {
        investments.add(investment);
        System.out.println("✓ Investment added to portfolio!");
    }
    
    @Override
    public void removeInvestment(int id) {
        Investment toRemove = null;
        for (Investment inv : investments) {
            if (inv.getId() == id) {
                toRemove = inv;
                break;
            }
        }
        
        if (toRemove != null) {
            investments.remove(toRemove);
            System.out.println("✓ Investment removed from portfolio!");
        } else {
            System.out.println("✗ Investment not found with ID: " + id);
        }
    }
    
    @Override
    public double getTotalInvestedAmount() {
        double total = 0;
        for (Investment inv : investments) {
            total += inv.getInvestedAmount();
        }
        return total;
    }
    
    @Override
    public double getTotalCurrentValue() {
        double total = 0;
        for (Investment inv : investments) {
            total += inv.getCurrentValue();
        }
        return total;
    }
    
    @Override
    public double getTotalReturns() {
        double invested = getTotalInvestedAmount();
        if (invested == 0) return 0;
        return ((getTotalCurrentValue() - invested) / invested) * 100;
    }
    
    @Override
    public void displayPortfolio() {
        if (investments.isEmpty()) {
            System.out.println("No investments in portfolio.");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       INVESTMENT PORTFOLIO             ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        for (Investment inv : investments) {
            inv.displayDetails();
        }
        
        System.out.println("\n--- Portfolio Summary ---");
        System.out.printf("Total Invested:  ₹%.2f\n", getTotalInvestedAmount());
        System.out.printf("Current Value:   ₹%.2f\n", getTotalCurrentValue());
        System.out.printf("Total Returns:   %.2f%%\n", getTotalReturns());
    }
    
    public void updateStockPrice(int id, double newPrice) {
        for (Investment inv : investments) {
            if (inv.getId() == id && inv instanceof Stock) {
                ((Stock) inv).updateCurrentPrice(newPrice);
                System.out.println("✓ Stock price updated!");
                return;
            }
        }
        System.out.println("✗ Stock not found with ID: " + id);
    }
    
    public void updateMutualFundNAV(int id, double newNAV) {
        for (Investment inv : investments) {
            if (inv.getId() == id && inv instanceof MutualFund) {
                ((MutualFund) inv).updateNAV(newNAV);
                System.out.println("✓ Mutual Fund NAV updated!");
                return;
            }
        }
        System.out.println("✗ Mutual Fund not found with ID: " + id);
    }
    
    public double getAccountBalance() {
        return accountBalance;
    }
    
    public void displayDashboard() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          FINANCIAL DASHBOARD           ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.printf("Account Balance:     ₹%.2f\n", accountBalance);
        System.out.printf("Total Income:        ₹%.2f\n", calculateTotalIncome());
        System.out.printf("Total Expenses:      ₹%.2f\n", calculateTotalExpenses());
        System.out.printf("Net Savings:         ₹%.2f\n", calculateNetSavings());
        System.out.printf("Portfolio Value:     ₹%.2f\n", getTotalCurrentValue());
        System.out.printf("Portfolio Returns:   %.2f%%\n", getTotalReturns());
        
        double netWorth = accountBalance + getTotalCurrentValue();
        System.out.printf("\nNet Worth:           ₹%.2f\n", netWorth);
    }
}