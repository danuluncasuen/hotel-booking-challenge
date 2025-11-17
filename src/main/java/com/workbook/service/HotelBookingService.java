package com.workbook.service;

import com.workbook.service.model.Booking;
import com.workbook.service.model.Room;
import com.workbook.service.model.RoomType;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

public class HotelBookingService {

    private final Map<String, Room> rooms = new HashMap<>();
    private final Map<String, Booking> bookings = new HashMap<>();

    public void addRoom(String roomNumber, RoomType roomType) {
        if (rooms.containsKey(roomNumber)) {
            throw new RuntimeException("This room already exists");
        }
        Room room = new Room(roomNumber, roomType);
        rooms.put(roomNumber, room);
    }

    public boolean isRoomAvailable(String roomNumber, LocalDateTime checkin, LocalDateTime checkout) {
        if (!rooms.containsKey(roomNumber)) {
            throw new RuntimeException("This room does not exist");
        }
        Optional<Booking> optionalBooking = bookings.values().stream()
                .filter(booking -> booking.getRoom().getRoomNumber().equals(roomNumber))
                .filter(booking -> overlaps(booking.getStartTime(), checkin, checkout) || overlaps(booking.getEndTime(), checkin, checkout))
                .findAny();
        return optionalBooking.isEmpty();
    }

    public String bookRoom(String roomNumber, String guestName, LocalDateTime checkin, LocalDateTime checkout) {
        if (!isRoomAvailable(roomNumber, checkin, checkout)) {
            throw new RuntimeException("This room cannot be booked for the specified interval");
        }

        Room room = rooms.get(roomNumber);
        if (room == null) {
            throw new RuntimeException("This room does not exist");
        }
        if (checkin == null && checkout == null) {
            throw new RuntimeException("Checkin or Checkout cannot be null");
        }
        String bookingNumber = UUID.randomUUID().toString();
        Booking booking = new Booking(room, guestName, checkin, checkout, bookingNumber);
        bookings.put(bookingNumber, booking);
        return bookingNumber;
    }

    public BigDecimal getTotalPrice(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) {
            throw new RuntimeException("Booking does not exist");
        }
        Room room = booking.getRoom();
        BigDecimal defaultPricePerNight = PricingServiceUtils.getDefaultPricePerNight(room.getRoomType());
        return defaultPricePerNight.multiply(
                getDaysBetween(booking.getStartTime(), booking.getEndTime())
        );
    }

    public static BigDecimal getDaysBetween(LocalDateTime start, LocalDateTime end) {
        return BigDecimal.valueOf(Duration.between(start, end).toDays());
    }

    boolean overlaps(LocalDateTime target, LocalDateTime start, LocalDateTime end) {
        return (target.isAfter(start) || target.isEqual(start)) &&
                (target.isBefore(end) || target.isEqual(end));
    }
}
