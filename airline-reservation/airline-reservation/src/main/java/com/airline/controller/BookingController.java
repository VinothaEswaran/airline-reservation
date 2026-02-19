package com.airline.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.airline.entity.Booking;
import com.airline.service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking bookFlight(@RequestParam Long flightId,
                              @RequestParam String passengerName) {
        return service.bookFlight(flightId, passengerName);
    }

    @GetMapping
    public List<Booking> getBookings() {
        return service.getAllBookings();
    }
}