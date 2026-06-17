package com.busbooking.bus_ticket_booking_system.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.bus_ticket_booking_system.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    Optional<Booking> findByBusIdAndSeatNo(Long busId, String seatNo);

    // Used by BookingService.getBookings(userId)
    List<Booking> findByUserId(Long userId);

    // Used to fetch booked seat numbers for a specific bus (seat selection screen)
    List<Booking> findByBusId(Long busId);
}
