package com.example.vehicleapi.service;
import  com.example.vehicleapi.entity.Vehicle;
import com.example.vehicleapi.repository.VehicleRepository;
import java.util.List;
public interface VehicleService {
Vehicle save(Vehicle Vehicle);
    List<Vehicle> getAll();
    Vehicle getById(String id);
    Vehicle update(String id, Vehicle Vehicle);
    void delete(String id);
}
