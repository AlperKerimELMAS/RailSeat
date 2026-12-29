package railseat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class QueryHelper {
        public record Timetable(
                        int stopOrder,
                        String stationName,
                        LocalDateTime arrivalTime,
                        LocalDateTime departureTime,
                        int dist) {
        }

        public record TripSearch(
                        int tripID,
                        String trainName,
                        LocalDateTime depTime,
                        LocalDateTime arrTime,
                        int duration,
                        BigDecimal price) {
        }

        public record PassengerTicket(
                        int ticketID,
                        String depStationName,
                        String arrStationName,
                        LocalDateTime depTime,
                        int seatNo,
                        BigDecimal price,
                        String ticketStatus) {
        }

        public record BasicSeat(
                        int seatNo,
                        String seatClass) {
        }

        public record TripRevenue(
                        int tripID,
                        int numOfTickets,
                        BigDecimal revenue) {
        }
}
