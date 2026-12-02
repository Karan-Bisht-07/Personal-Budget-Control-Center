package personalbudgetcontrolcenter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

public class FinanceManager {

    ArrayList<Transaction> transactions =
        new ArrayList<>();

    HashMap<String, Double> budgets =
        new HashMap<>();

    FinanceDAO dao = new FinanceDAO();

    // Load data from database
    public void loadData(int month, int year)
            throws Exception {

        transactions = dao.getTransactions(month, year);

        budgets.clear();

        ArrayList<Budget> budgetList =
            dao.getBudgets(month, year);

        for (Budget b : budgetList) {
            budgets.put(b.getCategory(), b.getAmount());
        }
    }

    // Calculate total income
    public double calculateIncome() {

        return transactions.stream()
            .filter(t -> t.getType().equals("INCOME"))
            .mapToDouble(t -> t.getAmount())
            .sum();
    }

    // Calculate total expenses
    public double calculateExpenses() {

        return transactions.stream()
            .filter(t -> t.getType().equals("EXPENSE"))
            .mapToDouble(t -> t.getAmount())
            .sum();
    }

    // Calculate savings
    public void calculateSavings() {

        double income = calculateIncome();
        double expenses = calculateExpenses();

        System.out.println("\nTotal Income: Rs." + income);
        System.out.println("Total Expenses: Rs." + expenses);
        System.out.println(
            "Total Savings: Rs." + (income - expenses)
        );
    }

    // Category-wise expenses
    public void categoryWiseExpenses() {

        HashMap<String, Double> categoryExpenses =
            transactions.stream()
                .filter(t -> t.getType().equals("EXPENSE"))
                .collect(Collectors.groupingBy(
                    Transaction::getCategory,
                    HashMap::new,
                    Collectors.summingDouble(
                        Transaction::getAmount
                    )
                ));

        System.out.println("\nCategory-wise Expenses:");

        for (String category : categoryExpenses.keySet()) {

            System.out.println(
                category + " : Rs." +
                categoryExpenses.get(category)
            );
        }
    }

    // Check budget
    public void checkOverspending() {

        HashMap<String, Double> actualExpenses =
            transactions.stream()
                .filter(t -> t.getType().equals("EXPENSE"))
                .collect(Collectors.groupingBy(
                    Transaction::getCategory,
                    HashMap::new,
                    Collectors.summingDouble(
                        Transaction::getAmount
                    )
                ));

        System.out.println("\nBudget Comparison:");

        for (String category : budgets.keySet()) {

            double planned = budgets.get(category);

            double actual = actualExpenses.getOrDefault(
                category, 0.0
            );

            System.out.println("\nCategory: " + category);
            System.out.println("Budget: Rs." + planned);
            System.out.println("Spent: Rs." + actual);

            if (actual > planned) {

                System.out.println(
                    "Overspent by Rs." + (actual - planned)
                );

            } else {

                System.out.println(
                    "Remaining Budget: Rs." +
                    (planned - actual)
                );
            }
        }
    }

    // Display transactions
    public void displayTransactions() {

        System.out.println("\nAll Transactions:");

        for (Transaction t : transactions) {

            System.out.println(
                t.getDate() + " | " +
                t.getCategory() + " | " +
                t.getType() + " | Rs." +
                t.getAmount() + " | " +
                t.getDescription()
            );
        }
    }

    // Monthly report
    public void monthlyReport() {

        System.out.println("\n===== MONTHLY REPORT =====");

        calculateSavings();
        categoryWiseExpenses();
        checkOverspending();
    }
}
