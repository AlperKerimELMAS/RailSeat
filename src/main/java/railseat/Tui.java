package railseat;
import java.sql.Connection;

public class Tui {
    private Connection connection;
    RailwayDB db;
   
    public Tui(Connection connection) {
        this.connection = connection;
        db = new RailwayDB(connection);
    }

    public void run() {
        db.createTables();
    }
}
