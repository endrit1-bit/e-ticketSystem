package org.internship.Service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.internship.Entity.Citizen;
import org.internship.Entity.Fine;
import org.internship.Entity.Police;
import org.internship.Entity.Vehicle;
import org.internship.JPAUtil;
import org.internship.Repository.FineRepository;
import org.internship.Repository.PoliceRepository;
import org.internship.Repository.VehicleRepository;

import java.util.List;

public class PoliceService {

    PoliceRepository policeRepository = new PoliceRepository();
    FineRepository fineRepository = new FineRepository();
    VehicleRepository vehicleRepository = new VehicleRepository();

    public Police addPolice(String firstName,String lastName,String username,String badgeNumber){

        Police police = new Police();

        //Helper for the objects to not return a null value, as Main has been run multiple times
        Police existing = policeRepository.findByBadgeNumber(badgeNumber);
        if (existing != null) {
            return existing;
        }

        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name is required");
        }
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }

        police.setFirstName(firstName);
        police.setLastName(lastName);
        police.setUsername(username);
        police.setBadgeNumber(badgeNumber);

        return policeRepository.addPolice(police);
    }

    public Fine createFine(String fineReason, int vehicleId,int policeId){
        Police police = policeRepository.findPolice(policeId);
        if (police == null){
            throw new IllegalArgumentException("Police not found");
        }
        Vehicle vehicle = vehicleRepository.findVehicle(vehicleId);
        if (vehicle == null){
            throw new IllegalArgumentException("Vehicle not found");
        }

        Fine fine = new Fine();
        fine.setFineReason(fineReason);
        fine.setPolice(police);
        fine.setVehicle(vehicle);
        fine.setStatus(Fine.FineStatus.UNPAID);


        return fineRepository.addFine(fine);
    }




}
