package org.example.handlers;

import java.io.IOException;

public interface ITicketHandler {
    String findMinFlightTime(String departure, String arrival) throws IOException;

    Double differenceAverageAndMedianPrice() throws IOException;
}
