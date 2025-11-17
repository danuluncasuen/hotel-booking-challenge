package com.workbook.service.model;

import java.time.LocalDateTime;

public class Booking {

    private final String bookingNumber;
    private final Room room;

    private String guestName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Booking(Room room, String guestName, LocalDateTime startTime, LocalDateTime endTime, String bookingNumber) {
        this.room = room;
        this.bookingNumber = bookingNumber;
        this.guestName = guestName;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}
