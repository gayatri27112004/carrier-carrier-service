package com.example.carrier.service;

import com.example.carrier.dto.DriverDto;
import java.util.List;

public interface DriverService {
    DriverDto createDriver(DriverDto driverDto);
    List<DriverDto> getAllDrivers();
    DriverDto getDriverById(Long id);
    DriverDto updateDriver(Long id, DriverDto driverDto);
    void deleteDriver(Long id);
}
