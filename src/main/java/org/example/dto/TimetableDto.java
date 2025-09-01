package org.example.dto;

import java.util.List;

public record TimetableDto(
        List<TicketDto> tickets
) {
}
