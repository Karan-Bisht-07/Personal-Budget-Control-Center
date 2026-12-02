package personalbudgetcontrolcenter;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Database connection class
public class DBConnection {

    static final String URL =
        "jdbc:mysql://localhost:3306/personal_budget";

    static final String USER = "root";
    static final String PASSWORD = "Karan@3323";

     public static Connection getConnection()
            throws SQLException {

        return DriverManager.getConnection(
            URL, USER, PASSWORD
        );
    }
}

