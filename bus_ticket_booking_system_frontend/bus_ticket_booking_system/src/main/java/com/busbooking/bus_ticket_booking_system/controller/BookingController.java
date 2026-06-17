package com.busbooking.bus_ticket_booking_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.busbooking.bus_ticket_booking_system.entity.Booking;
import com.busbooking.bus_ticket_booking_system.service.BookingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

	private final BookingService service;

	@PostMapping
	public Booking bookTicket(@RequestBody Booking booking) {

		return service.bookTicket(booking);
	}

	@GetMapping("/{userId}")
	public List<Booking> getBookings(@PathVariable Long userId) {

		return service.getBookings(userId);
	}

	@PutMapping("/cancel/{id}")
	public String cancelTicket(@PathVariable Long id) {

		service.cancelTicket(id);

		return "Ticket Cancelled";
	}

	@GetMapping("/booked-seats/{busId}")
	public List<String> getBookedSeats(@PathVariable Long busId) {

		return service.getBookedSeats(busId);
	}
}