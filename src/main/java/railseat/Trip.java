package railseat;

public class Trip {
    private int tripID;
    private int trainID;
    private String tripStatus;

    public Trip(int tripID, int trainID, String tripStatus) {
        this.tripID = tripID;
        this.trainID = trainID;
        this.tripStatus = tripStatus;
    }

    public int getTripID() {
        return tripID;
    }

    public void setTripID(int tripID) {
        this.tripID = tripID;
    }

    public int getTrainID() {
        return trainID;
    }

    public void setTrainID(int trainID) {
        this.trainID = trainID;
    }

    public String getTripStatus() {
        return tripStatus;
    }

    public void setTripStatus(String tripStatus) {
        this.tripStatus = tripStatus;
    }
}
