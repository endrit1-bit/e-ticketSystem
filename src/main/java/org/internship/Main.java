package org.internship;


import org.internship.Entity.Citizen;
import org.internship.Entity.Fine;
import org.internship.Entity.Police;
import org.internship.Entity.Vehicle;
import org.internship.Service.CitizenService;
import org.internship.Service.FineService;
import org.internship.Service.PoliceService;
import org.internship.Service.VehicleService;

public class Main {
    public static void main(String[] args) {

        PoliceService policeService = new PoliceService();
        Police p1 = policeService.addPolice("John", "Smith", "jsmith", "BADGE001");
        Police p2 =policeService.addPolice("Sarah", "Connor", "sconnor", "BADGE002");

        CitizenService citizenService = new CitizenService();
        Citizen citizen1 = citizenService.addCitizen("Alice", "Brown", "abrown", "DL001");
        Citizen citizen2 = citizenService.addCitizen("Bob", "Jones", "bjones", "DL002");
        Citizen citizen3 = citizenService.addCitizen("Charlie", "Davis", "cdavis", "DL003");

        VehicleService vehicleService = new VehicleService();
        Vehicle v1 = citizenService.registerVehicle(citizen1.getId(),"ABC-123");
        Vehicle v2 = citizenService.registerVehicle(citizen2.getId(), "XYZ-789");
        Vehicle v3 = citizenService.registerVehicle(citizen3.getId(), "DEF-456");


        FineService fineService = new FineService();
        Fine fine1 = policeService.createFine("Speeding", v1.getId(),p1.getId() );
        Fine fine2 = policeService.createFine("Parking violation", v2.getId(), p2.getId());
        Fine fine3 = policeService.createFine("Red light", v3.getId(), p1.getId());


        System.out.println(" All Fines ");
        fineService.findAllFines().forEach(System.out::println);


        System.out.println("Fines for citizen1");
        fineService.findFinesByCitizen(citizen1.getId()).forEach(System.out::println);


        System.out.println(" Fines for plate ABC-123");
        fineService.findFinesByPlateNumber("ABC-123");


        fineService.updateFineReason(fine1.getId(), "Excessive speeding");

        fineService.payFine(fine1.getId());
        System.out.println("Fine1 paid successfully");

        try {
            fineService.payFine(fine1.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        fineService.cancelFine(fine2.getId());
        System.out.println("Fine2 cancelled successfully");

        try {
            fineService.payFine(fine2.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("Final Fine Statuses");
        fineService.findAllFines().forEach(f ->
                System.out.println("Fine " + f.getId() + ": " + f.getStatus()));

        JPAUtil.shutdown();
        System.out.println("Hibernate shut down successfully");

    }
}
