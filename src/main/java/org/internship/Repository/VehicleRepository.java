package org.internship.Repository;

import jakarta.persistence.EntityManager;
import org.internship.Entity.Citizen;
import org.internship.Entity.Vehicle;
import org.internship.JPAUtil;

import java.util.List;

public class VehicleRepository {

    public Vehicle addVehicle(Vehicle vehicle){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            em.persist(vehicle);
            em.getTransaction().commit();
            return vehicle;
        }
    }

    public Vehicle findVehicle(int id){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            return em.find(Vehicle.class,id);
        }
    }

    public List<Vehicle> findAllVehicles() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createNamedQuery("Vehicle.findAll", Vehicle.class).getResultList();
        }
    }

    public Vehicle findVehicleByPlateNumber(String plateNumber){
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createNamedQuery("Vehicle.findVehicleByPlateNumber", Vehicle.class)
                    .getSingleResult();


        }
    }

    public Vehicle updateVehicle(Vehicle vehicle){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            Vehicle updatedVehicle = em.merge(vehicle);
            em.getTransaction().commit();
            return updatedVehicle;
        }
    }


    public void deleteVehicle(int id){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            Vehicle vehicle = em.find(Vehicle.class,id);
            if (vehicle !=null){
                em.remove(vehicle);
            }
            em.getTransaction().commit();
        }
    }
}
