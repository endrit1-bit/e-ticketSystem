package org.internship.Repository;

import jakarta.persistence.EntityManager;
import org.internship.Entity.Citizen;
import org.internship.Entity.Police;
import org.internship.JPAUtil;

import java.util.List;
import java.util.concurrent.Callable;

public class CitizenRepository {

    public Citizen addCitizen(Citizen citizen){

        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            em.persist(citizen);
            em.getTransaction().commit();
            return citizen;
        }
    }

    public Citizen findCitizen(int id){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            return em.find(Citizen.class,id);
        }
    }

    public List<Citizen> findAllCitizens() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createNamedQuery("Citizen.findAll", Citizen.class).getResultList();
        }
    }

    public Citizen updateCitizen(Citizen citizen){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            Citizen updatedCitizen = em.merge(citizen);
            em.getTransaction().commit();
            return updatedCitizen;
        }
    }


    public static void deleteCitizen(int id){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            Citizen citizen = em.find(Citizen.class,id);
            if (citizen !=null){
                em.remove(citizen);
            }
            em.getTransaction().commit();
        }
    }
}
