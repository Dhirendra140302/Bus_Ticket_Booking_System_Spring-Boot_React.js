package com.busbooking.bus_ticket_booking_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.busbooking.bus_ticket_booking_system.entity.Bus;
import com.busbooking.bus_ticket_booking_system.service.BusService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/buses")
@RequiredArgsConstructor
public class BusController {

	private final BusService service;

	@PostMapping
	public Bus addBus(@RequestBody Bus bus) {

		return service.addBus(bus);
	}

	@GetMapping
	public List<Bus> getAllBuses() {

		return service.getAllBuses();
	}

	@GetMapping("/search")
	public List<Bus> searchBus(@RequestParam String source, @RequestParam String destination) {

		return service.searchBus(source, destination);
	}

	@DeleteMapping("/{id}")
	public String deleteBus(@PathVariable Long id) {

		service.deleteBus(id);

		return "Bus Deleted";
	}
}