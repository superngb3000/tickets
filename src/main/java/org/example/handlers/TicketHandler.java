package org.example.handlers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.dto.TicketDto;
import org.example.dto.TimetableDto;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;

public class TicketHandler implements ITicketHandler {

    private static final String filePath = "src/main/resources/tickets.json";

    private static final String DATE_TIME_FORMAT = "dd.MM.yy'T'HH:mm";

    private static final String FLIGHT_TIME_TEMPLATE = "%s days %s hours %s minutes";

    private final ObjectMapper objectMapper = new ObjectMapper();


    @Override
    public String findMinFlightTime(String departure, String arrival) throws IOException {
        TimetableDto timetable = objectMapper.readValue(new FileInputStream(filePath), TimetableDto.class);
        List<Duration> durations = timetable.tickets().stream()
                .filter(it -> it.origin_name().equals(departure) && it.destination_name().equals(arrival))
                .map(it -> {
                    LocalDateTime departureDateTime = dateTimeFormatter(it.departure_date(), it.departure_time());
                    LocalDateTime arrivalDateTime = dateTimeFormatter(it.arrival_date(), it.arrival_time());
                    Duration duration = Duration.between(departureDateTime, arrivalDateTime);
                    return duration;
                }).sorted().toList();
        if (durations.isEmpty()) {
            return null;
        } else {
            Duration minDuration = durations.get(0);
            return String.format(FLIGHT_TIME_TEMPLATE, minDuration.toDaysPart(), minDuration.toHoursPart(), minDuration.toMinutesPart());
        }
    }

    @Override
    public Double differenceAverageAndMedianPrice() throws IOException {
        TimetableDto timetable = objectMapper.readValue(new FileInputStream(filePath), TimetableDto.class);
        timetable.tickets().sort(Comparator.comparingInt(TicketDto::price));
        int sum = timetable.tickets().stream().mapToInt(TicketDto::price).sum();
        double average = sum / (double) timetable.tickets().size();
        double median = timetable.tickets().get(timetable.tickets().size() / 2).price();
        return Math.abs(average - median);
    }

    private LocalDateTime dateTimeFormatter(String date, String time) {
        String[] splitedTime = time.split(":");
        String hours = splitedTime[0].length() == 2 ? splitedTime[0] : '0' + splitedTime[0];
        String minutes = splitedTime[1];
        String normalizedTime = hours + ':' + minutes;

        return LocalDateTime.parse(date + 'T' + normalizedTime, DateTimeFormatter.ofPattern(DATE_TIME_FORMAT));
    }
}
