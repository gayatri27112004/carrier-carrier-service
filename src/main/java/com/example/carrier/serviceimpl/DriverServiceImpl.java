package com.example.carrier.serviceimpl;

import com.example.carrier.dto.DriverDto;
import com.example.carrier.entity.Driver;
import com.example.carrier.repository.DriverRepository;
import com.example.carrier.service.DriverService;
import com.example.carrier.mapper.DriverMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DriverServiceImpl implements DriverService {

    @Autowired
    private DriverRepository driverRepository;

    @Override
    public DriverDto createDriver(DriverDto driverDto) {
        Driver driver = DriverMapper.mapToDriver(driverDto);
        Driver savedDriver = driverRepository.save(driver);
        return DriverMapper.mapToDriverDto(savedDriver);
    }

    @Override
    public List<DriverDto> getAllDrivers() {
        return driverRepository.findAll()
                .stream()
                .map(DriverMapper::mapToDriverDto)
                .collect(Collectors.toList());
    }

    @Override
    public DriverDto getDriverById(Long id) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + id));
        return DriverMapper.mapToDriverDto(driver);
    }

    @Override
    public DriverDto updateDriver(Long id, DriverDto driverDto) {
        Driver driver = driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + id));

        driver.setEmail(driverDto.getEmail());
        driver.setPhone(driverDto.getPhone());
        driver.setAddress(driverDto.getAddress());
        driver.setStatus(driverDto.getStatus());
        driver.setMcNumber(driverDto.getMcNumber());
        driver.setDotNumber(driverDto.getDotNumber());

        Driver updatedDriver = driverRepository.save(driver);
        return DriverMapper.mapToDriverDto(updatedDriver);
    }

    @Override
    public void deleteDriver(Long id) {
        driverRepository.deleteById(id);
    }
}
