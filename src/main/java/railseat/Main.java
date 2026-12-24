package railseat;
import java.sql.*;

public class Main {
    private static final String url = System.getenv("RAILSEAT_DB_URL");
    private static final String username = System.getenv("RAILSEAT_DB_USERNAME");
    private static final String password = System.getenv("RAILSEAT_DB_PASSWORD");
    public static void main(String[] args) {
        try(Connection connection = DriverManager.getConnection(url, username, password)) {
            RailwayDB rdb = new RailwayDB(connection);
            rdb.createTables();
            
        } catch(SQLException e) {
            System.err.println("Connection could not be created. " + e.getMessage());
        }

    }
}