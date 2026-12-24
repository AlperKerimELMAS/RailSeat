package railseat;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RailwayDB {
    private Connection connection;

    public RailwayDB(Connection connection) {
        this.connection = connection;
    }

    // Returns number of tables existing after the execution of this method
    public int createTables() {
        List<String> sqls = new ArrayList<>();

        sqls.add("""
                CREATE TABLE IF NOT EXISTS Stations (
                    StationID INT PRIMARY KEY,
                    stationName VARCHAR(50) UNIQUE NOT NULL
                )
                """);
        sqls.add("""
                CREATE TABLE IF NOT EXISTS Trains (
                    TrainID INT PRIMARY KEY,
                    trainName VARCHAR(50) NOT NULL
                )
                """);
        sqls.add("""
                CREATE TABLE IF NOT EXISTS Seats (
                    TrainID INT,
                    seatNo INT,
                    seatClass VARCHAR(10) NOT NULL,
                    PRIMARY KEY(TrainID, seatNo),
                    FOREIGN KEY(TrainID) REFERENCES Trains(TrainID),
                    CHECK (seatClass IN ('business', 'standard'))
                )
                """);
        sqls.add("""
                CREATE TABLE IF NOT EXISTS Trips(
                    TripID INT PRIMARY KEY,
                    TrainID INT NOT NULL,
                    tripStatus VARCHAR(10) NOT NULL,
                    FOREIGN KEY(TrainID) REFERENCES Trains(TrainID),
                    CHECK (tripStatus IN ('scheduled', 'cancelled'))
                )
                """);

        sqls.add("""
                CREATE TABLE IF NOT EXISTS TripStops(
                    TripID INT,
                    stopOrder INT,
                    StationID INT NOT NULL,
                    arrivalTime DATETIME,
                    departureTime DATETIME,
                    km INT NOT NULL,
                    PRIMARY KEY(TripID, stopOrder),
                    FOREIGN KEY(TripID) REFERENCES Trips(TripID),
                    FOREIGN KEY(StationID) REFERENCES Stations(StationID),
                    CHECK (km >= 0),
                    CHECK (stopOrder >= 1),
                    CHECK (arrivalTime IS NOT NULL OR departureTime IS NOT NULL),
                    UNIQUE(TripID, StationID)
                )
                """);
        sqls.add("""
                CREATE TABLE IF NOT EXISTS Passengers(
                    PassengerID INT PRIMARY KEY,
                    fullName VARCHAR(100) NOT NULL,
                    email VARCHAR(100) UNIQUE NOT NULL
                )
                """);
        sqls.add("""
                CREATE TABLE IF NOT EXISTS Tickets(
                    TicketID INT AUTO_INCREMENT PRIMARY KEY,
                    TripID INT NOT NULL,
                    PassengerID INT NOT NULL,
                    seatNo INT NOT NULL,
                    fromOrder INT NOT NULL,
                    toOrder INT NOT NULL,
                    price DECIMAL(8,2) NOT NULL,
                    ticketStatus VARCHAR(10) NOT NULL,
                    bookedAt DATETIME NOT NULL,
                    FOREIGN KEY(PassengerID) REFERENCES Passengers(PassengerID),
                    FOREIGN KEY(TripID, fromOrder) REFERENCES TripStops(TripID, stopOrder),
                    FOREIGN KEY(TripID, toOrder) REFERENCES TripStops(TripID, stopOrder),
                    CHECK (ticketStatus IN ('active', 'cancelled')),
                    CHECK (fromOrder < toOrder),
                    CHECK (price >= 0)
                )
                """);
        int count = 0;
        try (Statement st = connection.createStatement()) {
            for (String sql : sqls) {
                try {
                    st.executeUpdate(sql);
                    count++;
                } catch (SQLException e) {
                    System.err.println("Required table could not be created. " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.err.println("Statement could not be created. " + e.getMessage());
        }
        return count;
    }

    // Returns the number of missing tables after execution
    public int dropTables() {
        List<String> sqls = new ArrayList<>();

        sqls.add("DROP TABLE IF EXISTS Tickets");
        sqls.add("DROP TABLE IF EXISTS Passengers");
        sqls.add("DROP TABLE IF EXISTS TripStops");
        sqls.add("DROP TABLE IF EXISTS Trips");
        sqls.add("DROP TABLE IF EXISTS Seats");
        sqls.add("DROP TABLE IF EXISTS Trains");
        sqls.add("DROP TABLE IF EXISTS Stations");

        int count = 0;
        try (Statement st = connection.createStatement()) {
            for (String sql : sqls) {
                try {
                    st.executeUpdate(sql);
                    count++;
                } catch (SQLException e) {
                    System.err.println("The table could not be dropped. " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.err.println("Statement could not be created. " + e.getMessage());
        }
        return count;
    }
}
