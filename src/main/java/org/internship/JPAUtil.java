package org.internship;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final
    EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("jpa-example-pu");


    public static EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }

        public static void shutdown () {
            emf.close();
        }
    }

