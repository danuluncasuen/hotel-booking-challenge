package com.workbook.service.model;

import java.math.BigDecimal;

public class Room {

    private final RoomType roomType;
    private String roomNumber;


    public Room(String roomNumber, RoomType roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public String getRoomNumber() {
        return roomNumber;
    }
}
