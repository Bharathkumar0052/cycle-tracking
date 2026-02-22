package com.cycle.cycle_tracker.controller;

import com.cycle.cycle_tracker.dto.RideRequestDTO;
import com.cycle.cycle_tracker.entity.Ride;
import com.cycle.cycle_tracker.service.RideService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rides")
@CrossOrigin
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    // 1️⃣ Create a new ride
    @PostMapping
    public Ride createRide(@RequestBody RideRequestDTO dto) {
        return rideService.createRide(dto);
    }

    // 2️⃣ Get a single ride by ID
    @GetMapping("/{id}")
    public Ride getRideById(@PathVariable Long id) {
        return rideService.getRideById(id);
    }


    // 3️⃣ Get all rides
    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }
}
