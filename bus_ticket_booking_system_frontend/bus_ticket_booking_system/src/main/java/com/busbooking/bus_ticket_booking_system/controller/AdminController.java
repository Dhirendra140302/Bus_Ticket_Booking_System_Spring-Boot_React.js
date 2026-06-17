package com.busbooking.bus_ticket_booking_system.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.busbooking.bus_ticket_booking_system.entity.Bus;
import com.busbooking.bus_ticket_booking_system.service.BusService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final BusService service;

    @PostMapping("/bus")
    public Bus addBus(@RequestBody Bus bus) {
        return service.addBus(bus);
    }

    @DeleteMapping("/bus/{id}")
    public String deleteBus(@PathVariable Long id) {
        service.deleteBus(id);
        return "Bus Deleted";
    }

    @GetMapping("/all-buses")
    public List<Bus> getAll() {
        return service.getAllBuses();
    }
}
