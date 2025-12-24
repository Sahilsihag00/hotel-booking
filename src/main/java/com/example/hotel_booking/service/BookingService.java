package com.example.hotel_booking.service;

import com.example.hotel_booking.entity.Booking;

import java.util.List;
public interface BookingService {
    Booking createBooking(Booking booking);

    List<Booking> getBookingsByGuest(Long guestId);

    List<Booking> getBookingsByRoom(Long roomId);
}
