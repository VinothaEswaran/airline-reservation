package com.airline.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.airline.entity.Flight;
import com.airline.service.FlightService;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @PostMapping
    public Flight addFlight(@RequestBody Flight flight) {
        return service.addFlight(flight);
    }

    @GetMapping
    public List<Flight> getFlights() {
        return service.getAllFlights();
    }
}