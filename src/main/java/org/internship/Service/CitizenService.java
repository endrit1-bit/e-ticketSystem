package org.internship.Service;

import org.internship.Entity.Citizen;
import org.internship.Entity.User;
import org.internship.Entity.Vehicle;
import org.internship.Repository.CitizenRepository;
import org.internship.Repository.UserRepository;
import org.internship.Repository.VehicleRepository;

public class CitizenService {


    VehicleRepository vehicleRepository = new VehicleRepository();
    CitizenRepository citizenRepository = new CitizenRepository();

    public Citizen addCitizen(String firstName,String lastName,String username,String driverLicenseNumber){
        Citizen citizen = new Citizen();


        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name is required");
        }
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }

        citizen.setFirstName(firstName);
        citizen.setLastName(lastName);
        citizen.setUsername(username);
        citizen.setDriverLicenseNumber(driverLicenseNumber);



        return citizenRepository.addCitizen(citizen);
    }

    public Vehicle registerVehicle(int citizenId, String plateNumber){
        Vehicle vehicle = new Vehicle();
        Citizen citizen = citizenRepository.findCitizen(citizenId);
        if (citizen == null){
            throw new IllegalArgumentException("Citizen not found");
        }

        vehicle.setCitizen(citizen);
        vehicle.setPlateNumber(plateNumber);

        return vehicleRepository.addVehicle(vehicle);
    }






}
