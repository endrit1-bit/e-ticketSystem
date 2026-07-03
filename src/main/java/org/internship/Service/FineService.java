package org.internship.Service;

import org.internship.Entity.Citizen;
import org.internship.Entity.Fine;
import org.internship.Repository.CitizenRepository;
import org.internship.Repository.FineRepository;


import java.util.List;

public class FineService {

    FineRepository fineRepository = new FineRepository();
    CitizenRepository citizenRepository = new CitizenRepository();


    public List<Fine> findAllFines(){
        return fineRepository.findAllFines();
    }

    public List<Fine> findFinesByCitizen(int citizenId){
        Citizen citizen = citizenRepository.findCitizen(citizenId);
        if (citizen == null){
            throw new IllegalArgumentException("Citizen not found");
        }

        return fineRepository.findFineByCitizen(citizenId);
    }

    public List<Fine> findFinesByPlateNumber(String plateNumber){
        return fineRepository.findFineByPlateNumber(plateNumber);
    }

    public Fine updateFineReason(int id, String newReason) {
        Fine fine = fineRepository.findFine(id);
        if (fine == null) {
            throw new IllegalArgumentException("Fine not found");
        }
        fine.setFineReason(newReason);
        return fineRepository.updateFine(fine);
    }

    public void payFine(int fineId){
        Fine fine = fineRepository.findFine(fineId);
        if (fine.getStatus() != Fine.FineStatus.UNPAID){
            throw new IllegalArgumentException("Fine is either paid or cancelled");
        }
        fine.setStatus(Fine.FineStatus.PAID);
         fineRepository.updateFine(fine);
    }

    public Fine cancelFine(int fineId){
        Fine fine = fineRepository.findFine(fineId);
        if (fine.getStatus() == Fine.FineStatus.PAID || fine.getStatus() == Fine.FineStatus.CANCELLED){
            throw new IllegalArgumentException("Fine cannot be cancelled.");
        }
        fine.setStatus(Fine.FineStatus.CANCELLED);
        return fineRepository.updateFine(fine);
    }
}
