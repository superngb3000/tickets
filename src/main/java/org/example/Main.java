package org.example;

import org.example.handlers.ITicketHandler;
import org.example.handlers.TicketHandler;

import java.io.IOException;

public class Main {
    private static final ITicketHandler ticketHandler = new TicketHandler();

    public static void main(String[] args) throws IOException {
        System.out.println(ticketHandler.findMinFlightTime("Владивосток", "Тель-Авив"));
        System.out.println(ticketHandler.differenceAverageAndMedianPrice());
    }
}
