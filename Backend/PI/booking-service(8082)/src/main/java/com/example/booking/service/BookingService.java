package com.example.booking.service;

import com.example.booking.dto.CreateBookingRequest;
import com.example.booking.dto.BookingResponse;
import com.example.booking.entities.Booking;

import java.util.List;

public interface BookingService {

    BookingResponse bookRide(CreateBookingRequest request);

    void cancelBooking(Long bookingId, Long passengerId);

    void acceptBooking(Long bookingId, Long driverId);

    void rejectBooking(Long bookingId, Long driverId);

    List<Booking> getBookingsByPassenger(Long passengerId);

    List<Booking> getBookingsByRide(Long rideId);

    List<Booking> getPendingBookingsByDriver(Long driverId);
}
