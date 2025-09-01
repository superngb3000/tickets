package org.example.dto;

public record TicketDto(
        String origin,
        String origin_name,
        String destination,
        String destination_name,
        String departure_date,
        String departure_time,
        String arrival_date,
        String arrival_time,
        String carrier,
        Integer stops,
        Integer price
) {
}
