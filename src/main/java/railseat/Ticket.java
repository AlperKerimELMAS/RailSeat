package railseat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Ticket {
    private int ticketID;
    private int tripID;
    private int passengerID;
    private int seatNo;
    private int fromOrder;
    private int toOrder;
    private BigDecimal price;
    private String ticketStatus;
    private LocalDateTime bookedAt;

    public Ticket(int ticketID, int tripID, int passengerID, int seatNo, int fromOrder, int toOrder, BigDecimal price,
            String ticketStatus, LocalDateTime bookedAt) {
        this.ticketID = ticketID;
        this.tripID = tripID;
        this.passengerID = passengerID;
        this.seatNo = seatNo;
        this.fromOrder = fromOrder;
        this.toOrder = toOrder;
        this.price = price;
        this.ticketStatus = ticketStatus;
        this.bookedAt = bookedAt;
    }

    public int getTicketID() {
        return ticketID;
    }

    public void setTicketID(int ticketID) {
        this.ticketID = ticketID;
    }

    public int getTripID() {
        return tripID;
    }

    public void setTripID(int tripID) {
        this.tripID = tripID;
    }

    public int getPassengerID() {
        return passengerID;
    }

    public void setPassengerID(int passengerID) {
        this.passengerID = passengerID;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public void setSeatNo(int seatNo) {
        this.seatNo = seatNo;
    }

    public int getFromOrder() {
        return fromOrder;
    }

    public void setFromOrder(int fromOrder) {
        this.fromOrder = fromOrder;
    }

    public int getToOrder() {
        return toOrder;
    }

    public void setToOrder(int toOrder) {
        this.toOrder = toOrder;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(String ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    public LocalDateTime getBookedAt() {
        return bookedAt;
    }

    public void setBookedAt(LocalDateTime bookedAt) {
        this.bookedAt = bookedAt;
    }
}
