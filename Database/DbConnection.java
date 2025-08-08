package Database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;


public class DbConnection {
      public Connection getConnection() throws ClassNotFoundException{
        Connection con = null;
        String username = "hmh";
        String password = "678749165";
        String url = "jdbc:mysql://localhost:3306/musicboxservice";
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("Loading driver...");
        try {
            con = DriverManager.getConnection(url,username,password);
            System.out.println("Database Connected...");
        } catch (SQLException ex) {
            System.out.println("Not connected...");
        }
        
        return con;
    }
}
