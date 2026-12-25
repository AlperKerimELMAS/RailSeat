package railseat;

import java.sql.Connection;
import java.util.List;

public class Tui {
    private Connection connection;
    RailSeatDB db;

    public Tui(Connection connection) {
        this.connection = connection;
        db = new RailSeatDB(connection);
    }

    public void run() {
        db.createTables();
        FileReader fReader = new FileReader("src/main/resources/data/");

        // Load from file (Demo)
        db.insertStations(fReader.getStations());
        db.insertTrains(fReader.getTrains());
        db.insertSeats(fReader.getSeats());
        db.insertTrips(fReader.getTrips());
        db.insertTripStops(fReader.getTripStops());
        db.insertPassengers(fReader.getPassengers());
        db.insertTickets(fReader.getTickets());
    }
}
