package railseat;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class FileReader {
    private String folderPath;
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public FileReader(String folderPath) {
        this.folderPath = folderPath;
    }

    private List<String> helper(String fileName, int numberOfFields) {
        List<String> list = new ArrayList<>();
        Path path = Path.of(folderPath, fileName);
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            int lineCount = 0;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                String[] fields = line.split(";", -1);
                if (fields.length != numberOfFields) {
                    System.err.println("ERROR:: File: " + fileName + " Line: " + lineCount + " :: Not valid input");
                    continue;
                }
                for (String field : fields)
                    list.add(field.trim());
            }
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<String>();
        }
        return list;
    }

    public List<Station> getStations() {
        int numberOfFields = 2;
        List<String> readList = this.helper("stations.txt", numberOfFields);
        List<Station> stationList = new ArrayList<>();

        for (int i = 0; i < readList.size(); i += numberOfFields) {
            try {
                int stationID = Integer.parseInt(readList.get(i));
                String stationName = readList.get(i + 1);
                stationList.add(new Station(stationID, stationName));
            } catch (NumberFormatException e) {
                e.printStackTrace();
                continue;
            }
        }
        return stationList;
    }

    public List<Train> getTrains() {
        int numberOfFields = 2;
        List<String> readList = this.helper("trains.txt", numberOfFields);
        List<Train> trainList = new ArrayList<>();

        for (int i = 0; i < readList.size(); i += numberOfFields) {
            try {
                int trainID = Integer.parseInt(readList.get(i));
                String trainName = readList.get(i + 1);
                trainList.add(new Train(trainID, trainName));
            } catch (NumberFormatException e) {
                e.printStackTrace();
                continue;
            }
        }
        return trainList;
    }

    public List<Seat> getSeats() {
        int numberOfFields = 3;
        List<String> readList = this.helper("seats.txt", numberOfFields);
        List<Seat> seatList = new ArrayList<>();

        for (int i = 0; i < readList.size(); i += numberOfFields) {
            try {
                int trainID = Integer.parseInt(readList.get(i));
                int seatNo = Integer.parseInt(readList.get(i + 1));
                String seatClass = readList.get(i + 2);
                seatList.add(new Seat(trainID, seatNo, seatClass));
            } catch (NumberFormatException e) {
                e.printStackTrace();
                continue;
            }
        }
        return seatList;
    }

    public List<Trip> getTrips() {
        int numberOfFields = 3;
        List<String> readList = this.helper("trips.txt", numberOfFields);
        List<Trip> tripList = new ArrayList<>();

        for (int i = 0; i < readList.size(); i += numberOfFields) {
            try {
                int tripID = Integer.parseInt(readList.get(i));
                int trainID = Integer.parseInt(readList.get(i + 1));
                String tripStatus = readList.get(i + 2);
                tripList.add(new Trip(tripID, trainID, tripStatus));
            } catch (NumberFormatException e) {
                e.printStackTrace();
                continue;
            }
        }
        return tripList;
    }

    public List<TripStop> getTripStops() {
        int numberOfFields = 6;
        List<String> readList = this.helper("tripstops.txt", numberOfFields);
        List<TripStop> tripStopList = new ArrayList<>();

        for (int i = 0; i < readList.size(); i += numberOfFields) {
            try {
                int tripID = Integer.parseInt(readList.get(i));
                int stopOrder = Integer.parseInt(readList.get(i + 1));
                int stationID = Integer.parseInt(readList.get(i + 2));
                LocalDateTime arrivalTime = null;
                if(!readList.get(i + 3).isEmpty())
                    arrivalTime = LocalDateTime.parse(readList.get(i + 3), FORMAT);
                LocalDateTime departureTime = null;
                if(!readList.get(i + 4).isEmpty())
                    departureTime = LocalDateTime.parse(readList.get(i + 4), FORMAT);
                int km = Integer.parseInt(readList.get(i + 5));
                tripStopList.add(new TripStop(tripID, stopOrder, stationID, arrivalTime, departureTime, km));
            } catch (NumberFormatException | DateTimeParseException e) {
                e.printStackTrace();
                continue;
            }
        }
        return tripStopList;
    }

    public List<Passenger> getPassengers() {
        int numberOfFields = 3;
        List<String> readList = this.helper("passengers.txt", numberOfFields);
        List<Passenger> passengerList = new ArrayList<>();

        for (int i = 0; i < readList.size(); i += numberOfFields) {
            try {
                int passengerID = Integer.parseInt(readList.get(i));
                String fullName = readList.get(i + 1);
                String email = readList.get(i + 2);
                passengerList.add(new Passenger(passengerID, fullName, email));
            } catch (NumberFormatException e) {
                e.printStackTrace();
                continue;
            }
        }
        return passengerList;
    }

    public List<Ticket> getTickets() {
        int numberOfFields = 9;
        List<String> readList = this.helper("tickets.txt", numberOfFields);
        List<Ticket> ticketList = new ArrayList<>();

        for (int i = 0; i < readList.size(); i += numberOfFields) {
            try {
                int ticketID = Integer.parseInt(readList.get(i));
                int tripID = Integer.parseInt(readList.get(i + 1));
                int passengerID = Integer.parseInt(readList.get(i + 2));
                int seatNo = Integer.parseInt(readList.get(i + 3));
                int fromOrder = Integer.parseInt(readList.get(i + 4));
                int toOrder = Integer.parseInt(readList.get(i + 5));
                BigDecimal price = new BigDecimal(readList.get(i + 6));
                String ticketStatus = readList.get(i + 7);
                LocalDateTime bookedAt = LocalDateTime.parse(readList.get(i + 8), FORMAT);
                ticketList.add(new Ticket(ticketID, tripID, passengerID, seatNo, fromOrder, toOrder, price,
                        ticketStatus, bookedAt));
            } catch (NumberFormatException | DateTimeParseException e) {
                e.printStackTrace();
                continue;
            }
        }
        return ticketList;
    }
}
