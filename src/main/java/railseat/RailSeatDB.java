package railseat;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RailSeatDB {
    private Connection connection;

    public RailSeatDB(Connection connection) {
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

    public int insertStations(List<Station> sList) {
        String sql = "INSERT INTO Stations(StationID, stationName) VALUES (?, ?)";
        int count = 0;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (Station st : sList) {
                try {
                    ps.setInt(1, st.getStationID());
                    ps.setString(2, st.getStationName());
                    ps.executeUpdate();
                    count++;
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                    continue;
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return count;
    }

    public int insertTrains(List<Train> tList) {
        String sql = "INSERT INTO Trains(TrainID, trainName) VALUES (?, ?)";
        int count = 0;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (Train tr : tList) {
                try {
                    ps.setInt(1, tr.getTrainID());
                    ps.setString(2, tr.getTrainName());
                    ps.executeUpdate();
                    count++;
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                    continue;
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return count;
    }

    public int insertSeats(List<Seat> sList) {
        String sql = "INSERT INTO Seats(TrainID, seatNo, seatClass) VALUES (?, ?, ?)";
        int count = 0;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (Seat st : sList) {
                try {
                    ps.setInt(1, st.getTrainID());
                    ps.setInt(2, st.getSeatNo());
                    ps.setString(3, st.getSeatClass());
                    ps.executeUpdate();
                    count++;
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                    continue;
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return count;
    }

    public int insertTrips(List<Trip> tList) {
        String sql = "INSERT INTO Trips(TripID, TrainID, tripStatus) VALUES (?, ?, ?)";
        int count = 0;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (Trip t : tList) {
                try {
                    ps.setInt(1, t.getTripID());
                    ps.setInt(2, t.getTrainID());
                    ps.setString(3, t.getTripStatus());
                    ps.executeUpdate();
                    count++;
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                    continue;
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return count;
    }

    public int insertTripStops(List<TripStop> tsList) {
        String sql = "INSERT INTO TripStops(TripID, stopOrder, StationID, arrivalTime, departureTime, km) VALUES (?, ?, ?, ?, ?, ?)";
        int count = 0;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (TripStop ts : tsList) {
                try {
                    ps.setInt(1, ts.getTripID());
                    ps.setInt(2, ts.getStopOrder());
                    ps.setInt(3, ts.getStationID());
                    ps.setObject(4, ts.getArrivalTime());
                    ps.setObject(5, ts.getDepartureTime());
                    ps.setInt(6, ts.getKm());
                    ps.executeUpdate();
                    count++;
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                    continue;
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return count;
    }

    public int insertPassengers(List<Passenger> pList) {
        String sql = "INSERT INTO Passengers(PassengerID, fullName, email) VALUES (?, ?, ?)";
        int count = 0;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (Passenger p : pList) {
                try {
                    ps.setInt(1, p.getPassengerID());
                    ps.setString(2, p.getFullName());
                    ps.setString(3, p.getEmail());
                    ps.executeUpdate();
                    count++;
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                    continue;
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return count;
    }

    public int insertTickets(List<Ticket> tList) {
        String sql = "INSERT INTO Tickets(TicketID, TripID, PassengerID, seatNo, fromOrder, toOrder, price, ticketStatus, bookedAt) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        int count = 0;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (Ticket t : tList) {
                try {
                    ps.setInt(1, t.getTicketID());
                    ps.setInt(2, t.getTripID());
                    ps.setInt(3, t.getPassengerID());
                    ps.setInt(4, t.getSeatNo());
                    ps.setInt(5, t.getFromOrder());
                    ps.setInt(6, t.getToOrder());
                    ps.setBigDecimal(7, t.getPrice());
                    ps.setString(8, t.getTicketStatus());
                    ps.setObject(9, t.getBookedAt());
                    ps.executeUpdate();
                    count++;
                } catch (SQLException e) {
                    System.err.println(e.getMessage());
                    continue;
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return count;
    }

    public List<QueryHelper.Timetable> getTimetable(int tripID) {
        List<QueryHelper.Timetable> list = new ArrayList<>();
        String sql = """
                    SELECT T.stopOrder AS StopOrder, S.stationName AS StationName, T.arrivalTime AS ArrivalTime, T.departureTime AS DepartureTime, T.km AS Dist
                    FROM TripStops T, Stations S
                    WHERE T.TripID = ? AND T.StationID = S.StationID
                    ORDER BY T.stopOrder ASC
                """;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, tripID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int stopOrder = rs.getInt("StopOrder");
                    String stationName = rs.getString("StationName");
                    LocalDateTime arrTime = rs.getObject("ArrivalTime", LocalDateTime.class);
                    LocalDateTime depTime = rs.getObject("DepartureTime", LocalDateTime.class);
                    int dist = rs.getInt("Dist");
                    list.add(new QueryHelper.Timetable(stopOrder, stationName, arrTime, depTime, dist));
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public List<QueryHelper.TripSearch> searchTrips(int fromStationID, int toStationID, LocalDate date) {
        List<QueryHelper.TripSearch> list = new ArrayList<>();
        String sql = """
                    SELECT T.TripID AS tripID, TR.trainName AS trainName, T1.departureTime AS depTime, T2.arrivalTime AS arrTime, TIMESTAMPDIFF(MINUTE, T1.departureTime, T2.arrivalTime) AS duration, (1.50 * (T2.km - T1.km)) AS price
                    FROM Trains TR, Trips T, TripStops T1, TripStops T2
                    WHERE TR.TrainID = T.TrainID AND T.TripID = T1.TripID AND T1.TripID = T2.TripID AND T.tripStatus = 'scheduled' AND T1.StationID = ? AND T2.StationID = ? AND T1.stopOrder < T2.stopOrder AND DATE(T1.departureTime) = ?
                    ORDER BY T1.departureTime ASC, T.TripID ASC
                """;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, fromStationID);
            ps.setInt(2, toStationID);
            ps.setObject(3, date);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int tripID = rs.getInt("tripID");
                    String trainName = rs.getString("trainName");
                    LocalDateTime depTime = rs.getObject("depTime", LocalDateTime.class);
                    LocalDateTime arrTime = rs.getObject("arrTime", LocalDateTime.class);
                    int duration = rs.getInt("duration");
                    BigDecimal price = rs.getBigDecimal("price");
                    list.add(new QueryHelper.TripSearch(tripID, trainName, depTime, arrTime, duration, price));
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public List<QueryHelper.PassengerTicket> getPassengerTickets(int passengerID) {
        List<QueryHelper.PassengerTicket> list = new ArrayList<>();
        String sql = """
                        SELECT T.TicketID AS ticketID, SDEP.stationName AS depStationName, SARR.stationName AS arrStationName, DEP.departureTime AS depTime, T.seatNo AS seatNo, T.price AS price, T.ticketStatus AS ticketStatus
                        FROM Tickets T, TripStops DEP, TripStops ARR, Stations SDEP, Stations SARR
                        WHERE T.PassengerID = ? AND T.TripID = DEP.TripID AND DEP.TripID = ARR.TripID AND T.fromOrder = DEP.stopOrder AND T.toOrder = ARR.stopOrder AND SDEP.StationID = DEP.StationID AND SARR.StationID = ARR.StationID
                        ORDER BY DEP.departureTime ASC, T.TicketID ASC
                """;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, passengerID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int ticketID = rs.getInt("ticketID");
                    String depStationName = rs.getString("depStationName");
                    String arrStationName = rs.getString("arrStationName");
                    LocalDateTime depTime = rs.getObject("depTime", LocalDateTime.class);
                    int seatNo = rs.getInt("seatNo");
                    BigDecimal price = rs.getBigDecimal("price");
                    String ticketStatus = rs.getString("ticketStatus");
                    list.add(new QueryHelper.PassengerTicket(ticketID, depStationName, arrStationName, depTime, seatNo,
                            price, ticketStatus));
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public List<QueryHelper.BasicSeat> getAvailableSeats(int tripID, int fromOrder, int toOrder) {
        List<QueryHelper.BasicSeat> list = new ArrayList<>();
        String sql = """
                    SELECT S.seatNo AS seatNo, S.seatClass AS seatClass
                    FROM Trips T, Seats S
                    WHERE T.TripID = ? AND T.TrainID = S.TrainID AND T.tripStatus = 'scheduled' AND S.seatNo NOT IN (
                        SELECT T1.seatNo
                        FROM Tickets T1
                        WHERE T1.TripID = T.TripID AND (T1.fromOrder < ? AND T1.toOrder > ?) AND T1.ticketStatus = 'active'
                    )
                    ORDER BY S.seatNo ASC
                """;
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, tripID);
            ps.setInt(2, toOrder);
            ps.setInt(3, fromOrder);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int seatNo = rs.getInt("seatNo");
                    String seatClass = rs.getString("seatClass");
                    list.add(new QueryHelper.BasicSeat(seatNo, seatClass));
                }
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return list;
    }

    public List<QueryHelper.TripRevenue> getTripRevenues() {
        List<QueryHelper.TripRevenue> list = new ArrayList<>();
        String sql = """
                        SELECT Tr.TripID AS tripID, COUNT(T.TicketID) AS count, COALESCE(SUM(T.price),0) AS revenue
                        FROM Trips Tr LEFT OUTER JOIN Tickets T ON Tr.TripID = T.TripID AND T.ticketStatus = 'active'
                        GROUP BY Tr.TripID
                        ORDER BY COALESCE(SUM(T.price),0) DESC, Tr.TripID ASC
                """;
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                int tripID = rs.getInt("tripID");
                int count = rs.getInt("count");
                BigDecimal revenue = rs.getBigDecimal("revenue");
                list.add(new QueryHelper.TripRevenue(tripID, count, revenue));
            }
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return list;
    }
}
