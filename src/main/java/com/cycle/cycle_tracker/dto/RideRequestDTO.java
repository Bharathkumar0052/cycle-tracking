package com.cycle.cycle_tracker.dto;

import java.time.LocalDateTime;
import java.util.List;

public class RideRequestDTO {
    public double distanceKm;
    public long durationSec;
    public LocalDateTime startTime;
    public LocalDateTime endTime;
    public List<RoutePointDTO> route;
}
