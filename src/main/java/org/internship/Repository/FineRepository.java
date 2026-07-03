package org.internship.Repository;

import jakarta.persistence.EntityManager;
import org.internship.Entity.Citizen;
import org.internship.Entity.Fine;
import org.internship.JPAUtil;

import javax.xml.namespace.QName;
import java.util.List;

public class FineRepository {

    public Fine addFine(Fine fine){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            em.persist(fine);
            em.getTransaction().commit();
            return fine;
        }
    }

    public Fine findFine(int id){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            return em.find(Fine.class,id);
        }
    }

    public List<Fine> findAllFines() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createNamedQuery("Fine.findAll", Fine.class).getResultList();
        }
    }

    public List<Fine> findFineByCitizen(int citizenId){
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            return em.createNamedQuery("Fine.findByCitizen", Fine.class)
                    .setParameter("citizenId",citizenId)
                    .getResultList();
        }
    }

    public List<Fine> findFineByPlateNumber(String plateNumber){
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            return em.createNamedQuery("Fine.findByPlateNumber",Fine.class)
                    .setParameter("plateNumber",plateNumber)
                    .getResultList();
        }

    }

    public Fine updateFine(Fine fine){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            Fine updatedFine = em.merge(fine);
            em.getTransaction().commit();
            return updatedFine;
        }
    }

    public static void deleteFine(int id){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            Fine fine = em.find(Fine.class,id);
            if (fine !=null){
                em.remove(fine);
            }
            em.getTransaction().commit();
        }
    }
}
