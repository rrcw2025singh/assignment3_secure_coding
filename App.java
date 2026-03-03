import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class App {

    private static String password = "admin123";   // Hardcoded password

    public static void main(String[] args) throws Exception {

        String userInput = args.length > 0 ? args[0] : "test";

        // Command injection vulnerability
        Runtime.getRuntime().exec("ls " + userInput);

        // Hardcoded DB credentials
        String url = "jdbc:mysql://localhost:3306/testdb";
        String username = "root";
        String dbPassword = "password";

        Connection conn = DriverManager.getConnection(url, username, dbPassword);
        Statement stmt = conn.createStatement();

        // SQL Injection vulnerability
        String query = "SELECT * FROM users WHERE name = '" + userInput + "'";
        stmt.execute(query);

        conn.close();

        System.out.println("Application finished.");
    }
}

// test scan trigger

// trigger Codesweep action