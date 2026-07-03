package org.internship.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.internship.Entity.User;
import org.internship.JPAUtil;

import java.util.List;

public class UserRepository {

    public User addUser(User user) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
            return user;
        }
    }

    public User findUser(int id) {
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.find(User.class, id);
        }
    }

    public List<User> findAllUsers(){
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            return em.createNamedQuery("User.findALL",User.class).getResultList();
        }
    }

    public User updateUser(User user){
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            em.getTransaction().begin();
            User updatedUser = em.merge(user);
            em.getTransaction().commit();
            return updatedUser;
        }
    }

    public void deleteUser(int id){
        try (EntityManager em = JPAUtil.getEntityManagerFactory().createEntityManager()) {
            em.getTransaction().begin();
            User user = em.find(User.class,id);
            if (user != null){
                em.remove(user);
            }
            em.getTransaction().commit();
        }
    }
}
