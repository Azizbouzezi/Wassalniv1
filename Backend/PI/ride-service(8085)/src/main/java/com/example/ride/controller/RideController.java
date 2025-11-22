package com.example.ride.controller;

import com.example.ride.dto.CreateRideRequest;
import com.example.ride.entities.Ride;
import com.example.ride.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PostMapping("/create")
    public Ride publishRide(@RequestBody CreateRideRequest request) {
        return rideService.createRide(request);
    }

    @DeleteMapping("/{rideId}")
    public String deleteRide(@PathVariable Long rideId, @RequestParam Long driverId) {
        rideService.deleteRide(rideId, driverId);
        return "Ride deleted successfully";
    }

    @GetMapping("/driver/{driverId}")
    public List<Ride> getDriverRides(@PathVariable Long driverId) {
        return rideService.getRidesByDriver(driverId);
    }

    @GetMapping("/search")
    public List<Ride> searchRides(
            @RequestParam(required = false) String departureCity,
            @RequestParam(required = false) String destinationCity,
            @RequestParam(required = false) java.time.LocalDate date) {
        return rideService.searchRides(departureCity, destinationCity, date);
    }

    @GetMapping
    public List<Ride> getAllRides() {
        return rideService.getAllRides();
    }

    @GetMapping("/{rideId}")
    public Ride getRideById(@PathVariable Long rideId) {
        return rideService.getRideById(rideId);
    }
}
