package personalbudgetcontrolcenter;

import java.time.LocalDate;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static FinanceDAO dao = new FinanceDAO();

    static FinanceManager manager = new FinanceManager();

    public static void main(String[] args) {

        // Check database connection
        try {
            DBConnection.getConnection().close();

            System.out.println("Database connected!");

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());
            return;
        }

        int choice = 0;

        while (choice != 9) {

            try {

                System.out.println("\n===== PERSONAL BUDGET CONTROL CENTER =====");
                System.out.println("1. Add Monthly Budget");
                System.out.println("2. Add Income");
                System.out.println("3. Add Expense");
                System.out.println("4. View Transactions");
                System.out.println("5. Check Overspending");
                System.out.println("6. Monthly Report");
                System.out.println("7. Category-wise Expenses");
                System.out.println("8. Calculate Savings");
                System.out.println("9. Exit");

                System.out.print("Enter choice: ");

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addBudget();
                        break;

                    case 2:
                        addTransaction(true);
                        break;

                    case 3:
                        addTransaction(false);
                        break;

                    case 4:
                        loadData();
                        manager.displayTransactions();
                        break;

                    case 5:
                        loadData();
                        manager.checkOverspending();
                        break;

                    case 6:
                        loadData();
                        manager.monthlyReport();
                        break;

                    case 7:
                        loadData();
                        manager.categoryWiseExpenses();
                        break;

                    case 8:
                        loadData();
                        manager.calculateSavings();
                        break;

                    case 9:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");

            } catch (SQLException e) {

                System.out.println("Database error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }

    // Add budget
    static void addBudget() throws SQLException {

        System.out.print("Enter category: ");
        String category = sc.nextLine().trim();

        System.out.print("Enter month: ");
        int month = Integer.parseInt(sc.nextLine());

        System.out.print("Enter year: ");
        int year = Integer.parseInt(sc.nextLine());

        System.out.print("Enter budget amount: ");
        double amount = Double.parseDouble(sc.nextLine());

        if (category.isEmpty() || month < 1 ||
            month > 12 || year < 1 ||
            !Double.isFinite(amount) || amount < 0) {

            throw new IllegalArgumentException(
                "Please enter valid budget details."
            );
        }

        Budget b = new Budget(
            category, month, year, amount
        );

        dao.addBudget(b);
    }

    // Add income or expense
    static void addTransaction(boolean isIncome)
            throws SQLException {

        System.out.print("Enter amount: ");
        double amount = Double.parseDouble(sc.nextLine());

        System.out.print("Enter category: ");
        String category = sc.nextLine().trim();

        System.out.print("Enter date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        if (!Double.isFinite(amount) || amount <= 0 ||
            category.isEmpty() || date.isAfter(LocalDate.now())) {

            throw new IllegalArgumentException(
                "Please enter valid transaction details."
            );
        }

        Transaction t;

        if (isIncome) {

            t = new Income(
                amount, category, date, description
            );

        } else {

            t = new Expense(
                amount, category, date, description
            );
        }

        dao.addTransaction(t);
    }

    // Load monthly data
    static void loadData() throws Exception {

        System.out.print("Enter month: ");
        int month = Integer.parseInt(sc.nextLine());

        System.out.print("Enter year: ");
        int year = Integer.parseInt(sc.nextLine());

        if (month < 1 || month > 12 || year < 1) {
            throw new IllegalArgumentException(
                "Invalid month or year."
            );
        }

        manager.loadData(month, year);
    }
}
