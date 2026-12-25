package railseat;

public class Passenger {
    private int passengerID;
    private String fullName;
    private String email;

    public Passenger(int passengerID, String fullName, String email) {
        this.passengerID = passengerID;
        this.fullName = fullName;
        this.email = email;
    }

    public int getPassengerID() {
        return passengerID;
    }

    public void setPassengerID(int passengerID) {
        this.passengerID = passengerID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
