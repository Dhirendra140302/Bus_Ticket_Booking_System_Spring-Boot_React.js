package com.busbooking.bus_ticket_booking_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.busbooking.bus_ticket_booking_system.entity.Bus;

public interface BusRepository extends JpaRepository<Bus, Long> {

	List<Bus> findBySourceAndDestination(String source, String destination);
}