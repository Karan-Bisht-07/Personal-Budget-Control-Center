package personalbudgetcontrolcenter;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FinanceDAO {

    // Add income or expense
    public void addTransaction(Transaction t)
            throws SQLException {

        String sql = "INSERT INTO transactions " +
            "(amount, category, transaction_date, description, type) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, t.getAmount());
            ps.setString(2, t.getCategory());
            ps.setDate(3, Date.valueOf(t.getDate()));
            ps.setString(4, t.getDescription());
            ps.setString(5, t.getType());

            ps.executeUpdate();

            System.out.println("Record added successfully!");
        }
    }

    // Add or update monthly budget
    public void addBudget(Budget b)
            throws SQLException {

        String sql = "INSERT INTO budgets " +
            "(category, month, year, amount) VALUES (?, ?, ?, ?) " +
            "ON DUPLICATE KEY UPDATE amount = VALUES(amount)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, b.getCategory());
            ps.setInt(2, b.getMonth());
            ps.setInt(3, b.getYear());
            ps.setDouble(4, b.getAmount());

            ps.executeUpdate();

            System.out.println("Budget added successfully!");
        }
    }

    // Get all transactions for a month
    public ArrayList<Transaction> getTransactions(
            int month, int year) throws SQLException {

        ArrayList<Transaction> list = new ArrayList<>();

        String sql = "SELECT * FROM transactions " +
            "WHERE MONTH(transaction_date) = ? " +
            "AND YEAR(transaction_date) = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, month);
            ps.setInt(2, year);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                double amount = rs.getDouble("amount");
                String category = rs.getString("category");
                LocalDate date = rs.getDate(
                    "transaction_date").toLocalDate();

                String description = rs.getString("description");
                String type = rs.getString("type");

                Transaction t;

                if (type.equals("INCOME")) {

                    t = new Income(
                        amount, category, date, description
                    );

                } else {

                    t = new Expense(
                        amount, category, date, description
                    );
                }

                list.add(t);
            }
        }

        return list;
    }

    // Get monthly budgets
    public ArrayList<Budget> getBudgets(
            int month, int year) throws SQLException {

        ArrayList<Budget> list = new ArrayList<>();

        String sql = "SELECT * FROM budgets " +
            "WHERE month = ? AND year = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, month);
            ps.setInt(2, year);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Budget b = new Budget(
                    rs.getString("category"),
                    rs.getInt("month"),
                    rs.getInt("year"),
                    rs.getDouble("amount")
                );

                list.add(b);
            }
        }

        return list;
    }
}
