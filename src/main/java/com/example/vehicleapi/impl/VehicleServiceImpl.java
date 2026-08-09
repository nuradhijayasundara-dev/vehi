package com.example.vehicleapi.impl;

import com.example.vehicleapi.entity.Vehicle;
import com.example.vehicleapi.repository.VehicleRepository;
import com.example.vehicleapi.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Override
    public Vehicle save(Vehicle Vehicle) {
        return vehicleRepository.save(Vehicle);
    }

    @Override
    public List<Vehicle> getAll() {
        return vehicleRepository.findAll();
    }

    @Override
    public Vehicle getById(String id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
    }

    @Override
    public Vehicle update(String id, Vehicle Vehicle) {
        Vehicle existing = getById(id);
        existing.setDriver(Vehicle.getDriver());
        existing.setType(Vehicle.getType());
      
        return vehicleRepository.save(existing);
    }

    @Override
    public void delete(String id) {
        vehicleRepository.deleteById(id);
    }
}
