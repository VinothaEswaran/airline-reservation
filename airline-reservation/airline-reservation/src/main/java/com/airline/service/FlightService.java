package com.airline.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.airline.entity.Flight;
import com.airline.repository.FlightRepository;

@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    public Flight addFlight(Flight flight) {
        return repository.save(flight);
    }

    public List<Flight> getAllFlights() {
        return repository.findAll();
    }
}