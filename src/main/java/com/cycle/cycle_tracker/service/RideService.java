package com.cycle.cycle_tracker.service;

import com.cycle.cycle_tracker.dto.RideRequestDTO;
import com.cycle.cycle_tracker.dto.RoutePointDTO;
import com.cycle.cycle_tracker.entity.Ride;
import com.cycle.cycle_tracker.entity.RoutePoint;
import com.cycle.cycle_tracker.repository.RideRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RideService {

    private final RideRepository rideRepository;

    public RideService(RideRepository rideRepository) {
        this.rideRepository = rideRepository;
    }

    public Ride createRide(RideRequestDTO dto) {

        Ride ride = new Ride();
        ride.setDistanceKm(dto.distanceKm);
        ride.setDurationSec(dto.durationSec);
        ride.setStartTime(dto.startTime);
        ride.setEndTime(dto.endTime);

        List<RoutePoint> points = new ArrayList<>();

        for (RoutePointDTO p : dto.route) {
            RoutePoint rp = new RoutePoint();
            rp.setLatitude(p.latitude);
            rp.setLongitude(p.longitude);
            rp.setTimestamp(p.timestamp);
            rp.setRide(ride);
            points.add(rp);
        }

        ride.setRoutePoints(points);
        

        return rideRepository.save(ride);
    }

    public Ride getRideById(Long id) {
        return rideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ride not found"));
    }
    public List<Ride> getAllRides() {
    return rideRepository.findAll();
}

}
