package com.example.hotel_booking.controller;

import com.example.hotel_booking.entity.Booking;
import com.example.hotel_booking.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public Booking create(@Valid @RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @GetMapping("/guest/{guestId}")
    public List<Booking> byGuest(@PathVariable Long guestId) {
        return bookingService.getBookingsByGuest(guestId);
    }

    @GetMapping("/room/{roomId}")
    public List<Booking> byRoom(@PathVariable Long roomId) {
        return bookingService.getBookingsByRoom(roomId);
    }
}

