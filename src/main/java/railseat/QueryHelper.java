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
}
