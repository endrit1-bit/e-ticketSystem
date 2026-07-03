package org.internship.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.internship.Entity.Police;
import org.internship.JPAUtil;

import java.util.List;

public class PoliceRepository {

    public Police addPolice(Police police){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            em.persist(police);
            em.getTransaction().commit();
            return police;
        }
    }

    public Police findPolice(int id){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            return em.find(Police.class,id);
        }
    }

    public Police findByBadgeNumber(String badgeNumber) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            TypedQuery<Police> query = em.createQuery(
                    "SELECT p FROM Police p WHERE p.badgeNumber = :badgeNumber", Police.class)
            .setParameter("badgeNumber", badgeNumber);
            List<Police> results = query.getResultList();
            return results.isEmpty() ? null : results.get(0);
        }
    }

    public List<Police> findAllPolice() {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createNamedQuery("Police.findAll", Police.class).getResultList();
        }
    }

    public Police updatePolice(Police police){
            try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
                em.getTransaction().begin();
                Police updatedPolice = em.merge(police);
                em.getTransaction().commit();
                return updatedPolice;
            }
        }


    public static void deletePolice(int id){
        try(EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()){
            em.getTransaction().begin();
            Police police = em.find(Police.class,id);
            if (police!=null){
                em.remove(police);
            }
            em.getTransaction().commit();
        }
    }
}
