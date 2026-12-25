package railseat;

public class Station {
    private int stationID;
    private String stationName;

    public Station(int stationID, String stationName) {
        this.stationID = stationID;
        this.stationName = stationName;
    }

    public int getStationID() {
        return stationID;
    }

    public void setStationID(int stationID) {
        this.stationID = stationID;
    }

    public String getStationName() {
        return stationName;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }
    
}
