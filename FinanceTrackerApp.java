import java.util.*;

public class FinanceTrackerApp {
    private static Scanner sc = new Scanner(System.in);
    private static FinanceManager manager;
    private static int investmentIdCounter = 5000;
    
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════╗");
        System.out.println("║  PERSONAL FINANCE & INVESTMENT TRACKER    ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        
        System.out.print("\nEnter your initial account balance: ₹");
        double initialBalance = sc.nextDouble();
        manager = new FinanceManager(initialBalance);
        
        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("\nEnter your choice: ");
            
            switch (choice) {
                case 1: addExpense(); break;
                case 2: addIncome(); break;
                case 3: manager.viewAllTransactions(); break;
                case 4: viewExpensesByCategory(); break;
                case 5: manager.generateMonthlyReport(); break;
                case 6: addStock(); break;
                case 7: addMutualFund(); break;
                case 8: manager.displayPortfolio(); break;
                case 9: updateStockPrice(); break;
                case 10: updateMutualFundNAV(); break;
                case 11: removeInvestment(); break;
                case 12: manager.displayDashboard(); break;
                case 0:
                    running = false;
                    System.out.println("\nThank you for using Finance Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                sc.nextLine();
            }
        }
        sc.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n┌────────────── MAIN MENU ──────────────┐");
        System.out.println("│        TRANSACTIONS                   │");
        System.out.println("│  1. Add Expense                       │");
        System.out.println("│  2. Add Income                        │");
        System.out.println("│  3. View All Transactions             │");
        System.out.println("│  4. View Expenses by Category         │");
        System.out.println("│  5. Generate Monthly Report           │");
        System.out.println("│                                       │");
        System.out.println("│        INVESTMENTS                    │");
        System.out.println("│  6. Add Stock Investment              │");
        System.out.println("│  7. Add Mutual Fund Investment        │");
        System.out.println("│  8. View Investment Portfolio         │");
        System.out.println("│  9. Update Stock Price                │");
        System.out.println("│ 10. Update Mutual Fund NAV            │");
        System.out.println("│ 11. Remove Investment                 │");
        System.out.println("│                                       │");
        System.out.println("│ 12. View Financial Dashboard          │");
        System.out.println("│  0. Exit                              │");
        System.out.println("└───────────────────────────────────────┘");
    }
    
    private static void addExpense() {
        sc.nextLine(); // consume newline
        
        System.out.println("\n--- ADD EXPENSE ---");
        System.out.print("Description: ");
        String description = sc.nextLine();
        
        System.out.print("Amount: ₹");
        double amount = sc.nextDouble();
        sc.nextLine();
        
        System.out.print("Category (Food/Transport/Shopping/Bills/Entertainment/Other): ");
        String category = sc.nextLine();
        
        System.out.print("Payment Method (Cash/Card/UPI/Net Banking): ");
        String paymentMethod = sc.nextLine();
        
        Expense expense = new Expense(description, amount, category, paymentMethod);
        manager.addExpense(expense);
    }
    
    private static void addIncome() {
        sc.nextLine(); 
        
        System.out.println("\n--- ADD INCOME ---");
        System.out.print("Description: ");
        String description = sc.nextLine();
        
        System.out.print("Amount: ₹");
        double amount = sc.nextDouble();
        sc.nextLine();
        
        System.out.print("Category (Salary/Freelance/Investment/Gift/Other): ");
        String category = sc.nextLine();
        
        System.out.print("Source: ");
        String source = sc.nextLine();
        
        Income income = new Income(description, amount, category, source);
        manager.addIncome(income);
    }
    
    private static void viewExpensesByCategory() {
        sc.nextLine(); 
        System.out.print("Enter category: ");
        String category = sc.nextLine();
        manager.viewExpensesByCategory(category);
    }
    
    private static void addStock() {
        sc.nextLine(); 
        
        System.out.println("\n--- ADD STOCK INVESTMENT ---");
        System.out.print("Stock Name: ");
        String name = sc.nextLine();
        
        System.out.print("Quantity: ");
        int quantity = sc.nextInt();
        
        System.out.print("Buy Price per share: ₹");
        double buyPrice = sc.nextDouble();
        
        System.out.print("Current Market Price: ₹");
        double currentPrice = sc.nextDouble();
        
        Stock stock = new Stock(investmentIdCounter++, name, quantity, buyPrice, currentPrice);
        manager.addInvestment(stock);
    }
    
    private static void addMutualFund() {
        sc.nextLine(); // consume newline
        
        System.out.println("\n--- ADD MUTUAL FUND INVESTMENT ---");
        System.out.print("Fund Name: ");
        String name = sc.nextLine();
        
        System.out.print("Number of Units: ");
        double units = sc.nextDouble();
        
        System.out.print("Current NAV: ₹");
        double nav = sc.nextDouble();
        
        MutualFund fund = new MutualFund(investmentIdCounter++, name, units, nav);
        manager.addInvestment(fund);
    }
    
    private static void updateStockPrice() {
        System.out.print("Enter Stock ID: ");
        int id = sc.nextInt();
        
        System.out.print("Enter new price: ₹");
        double newPrice = sc.nextDouble();
        
        manager.updateStockPrice(id, newPrice);
    }
    
    private static void updateMutualFundNAV() {
        System.out.print("Enter Mutual Fund ID: ");
        int id = sc.nextInt();
        
        System.out.print("Enter new NAV: ₹");
        double newNAV = sc.nextDouble();
        
        manager.updateMutualFundNAV(id, newNAV);
    }
    
    private static void removeInvestment() {
        System.out.print("Enter Investment ID to remove: ");
        int id = sc.nextInt();
        manager.removeInvestment(id);
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
            }
        }
    }
}