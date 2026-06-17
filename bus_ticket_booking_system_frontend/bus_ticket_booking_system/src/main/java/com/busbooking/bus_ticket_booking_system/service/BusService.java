package com.busbooking.bus_ticket_booking_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.busbooking.bus_ticket_booking_system.entity.Bus;
import com.busbooking.bus_ticket_booking_system.repository.BusRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BusService {

	private final BusRepository repository;

	public Bus addBus(Bus bus) {
		return repository.save(bus);
	}

	public List<Bus> getAllBuses() {
		return repository.findAll();
	}

	public List<Bus> searchBus(String source, String destination) {

		return repository.findBySourceAndDestination(source, destination);
	}

	public void deleteBus(Long id) {
		repository.deleteById(id);
	}
}