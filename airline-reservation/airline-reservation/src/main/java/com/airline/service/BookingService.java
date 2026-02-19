package com.airline.service;

import com.airline.entity.Booking;
import com.airline.entity.Flight;
import com.airline.repository.BookingRepository;
import com.airline.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;

    public BookingService(BookingRepository bookingRepository,
                          FlightRepository flightRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
    }

    public Booking bookFlight(Long flightId, String passengerName) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        // ✅ CORRECT WAY
        Booking booking = new Booking();
        booking.setPassengerName(passengerName);
        booking.setFlight(flight);

        return bookingRepository.save(booking);
    }

    // ✅ As you asked earlier
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
}