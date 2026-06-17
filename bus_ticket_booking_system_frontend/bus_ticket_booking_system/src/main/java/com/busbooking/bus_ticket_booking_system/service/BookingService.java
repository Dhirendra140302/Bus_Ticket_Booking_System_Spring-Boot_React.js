package com.busbooking.bus_ticket_booking_system.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.busbooking.bus_ticket_booking_system.entity.Booking;
import com.busbooking.bus_ticket_booking_system.exception.SeatAlreadyBookedException;
import com.busbooking.bus_ticket_booking_system.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository repository;

    public Booking bookTicket(Booking booking) {

        repository.findByBusIdAndSeatNo(booking.getBus().getId(), booking.getSeatNo()).ifPresent(b -> {
            throw new SeatAlreadyBookedException("Seat Already Booked");
        });

        booking.setBookingDate(LocalDate.now());
        booking.setStatus("CONFIRMED");

        return repository.save(booking);
    }

    public List<Booking> getBookings(Long userId) {
        return repository.findByUserId(userId);
    }

    public void cancelTicket(Long bookingId) {

        Booking booking = repository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new RuntimeException("Booking is already cancelled.");
        }

        booking.setStatus("CANCELLED");
        repository.save(booking);
    }

    /**
     * Returns confirmed seat numbers for a bus — used to grey out taken seats
     * on the seat selection screen.
     */
    public List<String> getBookedSeats(Long busId) {
        return repository.findByBusId(busId).stream()
                .filter(b -> "CONFIRMED".equals(b.getStatus()))
                .map(Booking::getSeatNo)
                .toList();
    }
}
