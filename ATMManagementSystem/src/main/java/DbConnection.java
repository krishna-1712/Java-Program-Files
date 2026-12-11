import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
    static final String URL = "jdbc:mysql://localhost:3306/ATM";
    static final String USERNAME = "root";
    static final String PASSWORD = "Your Db Password";

    public static Connection getConnection() throws Exception {
        Connection con = null;
        con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        return con;
    }
}
