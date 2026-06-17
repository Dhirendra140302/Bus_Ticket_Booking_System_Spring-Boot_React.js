package com.busbooking.bus_ticket_booking_system.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.busbooking.bus_ticket_booking_system.service.PdfService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ticket")
@RequiredArgsConstructor
public class TicketController {

	private final PdfService service;

	/**
	 * GET /api/ticket/download Query params: passenger, bus, seat, amount, date,
	 * source, destination Returns a PDF file as an attachment. Requires
	 * Authorization: Bearer <token>
	 */
	@GetMapping("/download")
	public ResponseEntity<byte[]> downloadTicket(@RequestParam String passenger, @RequestParam String bus,
			@RequestParam String seat, @RequestParam String amount, @RequestParam(defaultValue = "") String date,
			@RequestParam(defaultValue = "") String source, @RequestParam(defaultValue = "") String destination) {

		byte[] pdf = service.generateTicket(passenger, bus, seat, amount, date, source, destination);

		String filename = "ticket_" + seat.replace(", ", "_") + ".pdf";

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
				.contentType(MediaType.APPLICATION_PDF).body(pdf);
	}
}
