package com.cycle.cycle_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cycle.cycle_tracker.entity.RoutePoint;
@Repository
public interface RoutePointRepository extends JpaRepository<RoutePoint, Long> {
}
