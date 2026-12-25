package railseat;

public class Seat {

    private int trainID;
    private int seatNo;
    private String seatClass;

    public Seat(int trainID, int seatNo, String seatClass) {
        this.trainID = trainID;
        this.seatNo = seatNo;
        this.seatClass = seatClass;
    }

    public int getTrainID() {
        return trainID;
    }

    public void setTrainID(int trainID) {
        this.trainID = trainID;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(int seatNo) {
        this.seatNo = seatNo;
    }

    public String getSeatClass() {
        return seatClass;
    }

    public void setSeatClass(String seatClass) {
        this.seatClass = seatClass;
    }
}
