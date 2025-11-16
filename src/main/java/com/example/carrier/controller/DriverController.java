package com.example.carrier.controller;

import com.example.carrier.dto.DriverDto;
import com.example.carrier.service.DriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    // ✅ Create Driver
    @PostMapping
    public DriverDto createDriver(@RequestBody DriverDto driverDto) {
        return driverService.createDriver(driverDto);
    }

    // ✅ Get all Drivers
    @GetMapping
    public List<DriverDto> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    // ✅ Get Driver by ID
    @GetMapping("/{id}")
    public DriverDto getDriverById(@PathVariable Long id) {
        return driverService.getDriverById(id);
    }

    // ✅ Update Driver
    @PutMapping("/{id}")
    public DriverDto updateDriver(@PathVariable Long id, @RequestBody DriverDto driverDto) {
        return driverService.updateDriver(id, driverDto);
    }

    // ✅ Delete Driver
    @DeleteMapping("/{id}")
    public String deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return "Driver deleted successfully!";
    }
}
