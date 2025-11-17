package com.workbook.service;

import junit.framework.TestCase;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static com.workbook.service.model.RoomType.SINGLE;
import static com.workbook.service.model.RoomType.SUITE;

public class HotelBookingServiceTest extends TestCase {

    public void testSingleRoomPricing() {
        HotelBookingService hotelBookingService = new HotelBookingService();
        String roomId = "1";
        hotelBookingService.addRoom(roomId, SINGLE);
        String bookingNumber = hotelBookingService.bookRoom(roomId, "Dan",
                LocalDateTime.of(2025, 10, 10, 0, 0, 0),
                LocalDateTime.of(2025, 10, 20, 0, 0, 0)
        );
        BigDecimal totalPrice = hotelBookingService.getTotalPrice(bookingNumber);
        assertEquals(0, new BigDecimal(5).compareTo(totalPrice));
    }

    public void testSuiteRoomPricing() {
        HotelBookingService hotelBookingService = new HotelBookingService();
        String roomId = "1";
        hotelBookingService.addRoom(roomId, SUITE);
        String bookingNumber = hotelBookingService.bookRoom(roomId, "Sam",
                LocalDateTime.of(2025, 10, 10, 0, 0, 0),
                LocalDateTime.of(2025, 10, 20, 0, 0, 0)
        );
        BigDecimal totalPrice = hotelBookingService.getTotalPrice(bookingNumber);
        assertEquals(0, new BigDecimal(15).compareTo(totalPrice));
    }

    public void testIsRoomAvailable() {
        HotelBookingService hotelBookingService = new HotelBookingService();
        String roomId = "1";
        hotelBookingService.addRoom(roomId, SINGLE);
        hotelBookingService.bookRoom(roomId, "Sam",
                LocalDateTime.of(2025, 10, 10, 0, 0, 0),
                LocalDateTime.of(2025, 10, 20, 0, 0, 0)
        );
        assertFalse(hotelBookingService.isRoomAvailable(roomId,
                LocalDate.of(2025, 10, 10).atStartOfDay(),
                LocalDate.of(2025, 10, 11).atStartOfDay())
        );
        assertFalse(hotelBookingService.isRoomAvailable(roomId,
                LocalDate.of(2025, 10, 9).atStartOfDay(),
                LocalDate.of(2025, 10, 10).atStartOfDay())
        );
        assertTrue(hotelBookingService.isRoomAvailable(roomId,
                LocalDate.of(2025, 10, 8).atStartOfDay(),
                LocalDate.of(2025, 10, 9).atStartOfDay())
        );
    }

}