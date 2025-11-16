package com.example.carrier.mapper;

import com.example.carrier.dto.DriverDto;
import com.example.carrier.entity.Driver;

public class DriverMapper {

    public static DriverDto mapToDriverDto(Driver driver) {
        DriverDto dto = new DriverDto();
        dto.setId(driver.getId());
        dto.setEmail(driver.getEmail());
        dto.setPhone(driver.getPhone());
        dto.setAddress(driver.getAddress());
        dto.setStatus(driver.getStatus());
        dto.setMcNumber(driver.getMcNumber());
        dto.setDotNumber(driver.getDotNumber());
        return dto;
    }

    public static Driver mapToDriver(DriverDto dto) {
        Driver driver = new Driver();
        driver.setId(dto.getId());
        driver.setEmail(dto.getEmail());
        driver.setPhone(dto.getPhone());
        driver.setAddress(dto.getAddress());
        driver.setStatus(dto.getStatus());
        driver.setMcNumber(dto.getMcNumber());
        driver.setDotNumber(dto.getDotNumber());
        return driver;
    }
}
