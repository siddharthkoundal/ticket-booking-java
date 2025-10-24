package org.example.entities;

import java.sql.Time;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Train {
    private String trainId;
    private String trainName;
    private String source;
    private String destination;
    private Date departureTime;
    private Date arrivalTime;
    private int totalSeats;
    private double ticketPrice;
    private List<List<Integer>> seatsAvailability; // 2D List to represent seat availability by rows and columns
    private Map<String, Time> stationsSchedule; // Map of station names to their arrival times
    private List<String> stations; // List of stations the train stops at
}
