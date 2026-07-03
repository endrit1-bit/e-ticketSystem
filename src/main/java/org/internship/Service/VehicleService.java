package org.internship.Service;

import org.internship.Entity.Vehicle;
import org.internship.Repository.VehicleRepository;

import java.util.List;

public class VehicleService {

    VehicleRepository vehicleRepository = new VehicleRepository();

    public List<Vehicle> findAllVehicles(){
        return vehicleRepository.findAllVehicles();
    }

    public Vehicle findVehicleByPlateNumber(String plateNumber){
        return vehicleRepository.findVehicleByPlateNumber(plateNumber);
    }

    public Vehicle updateVehicle(Vehicle vehicle){
        return vehicleRepository.updateVehicle(vehicle);
    }

    public void deleteVehicle(int id){
        Vehicle vehicle = vehicleRepository.findVehicle(id);
        if (vehicle == null){
            throw new IllegalArgumentException("Vehicle not found");
        }
        vehicleRepository.deleteVehicle(id);
    }

}
