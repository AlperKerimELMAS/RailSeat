package railseat;
import java.time.LocalDateTime;

public class TripStop {
    private int tripID;
    private int stopOrder;
    private int stationID;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private int km;

    public TripStop(int tripID, int stopOrder, int stationID, LocalDateTime arrivalTime, LocalDateTime departureTime, int km) {
        this.tripID = tripID;
        this.stopOrder = stopOrder;
        this.stationID = stationID;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.km = km;
    }

    public int getTripID() {
        return tripID;
    }

    public void setTripID(int tripID) {
        this.tripID = tripID;
    }

    public int getStopOrder() {
        return stopOrder;
    }

    public void setStopOrder(int stopOrder) {
        this.stopOrder = stopOrder;
    }

    public int getStationID() {
        return stationID;
    }

    public void setStationID(int stationID) {
        this.stationID = stationID;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(LocalDateTime arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public int getKm() {
        return km;
    }

    public void setKm(int km) {
        this.km = km;
    }
}
