/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mundo;

import com.example.PersistenceManager;
import com.example.models.Competitor;

import javax.persistence.EntityManager;

/**
 *
 * @author juancoronado
 */
public class Main {

    public static void main(String[] args) {

        EntityManager em = PersistenceManager
                .getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        // Crear objeto Competitor con email y password
        Competitor c = new Competitor(
                "Juan",
                "Coronado",
                20,
                "123456",
                "3218718343",
                "Calle 123",
                "Bogota",
                "Colombia",
                false,
                "juan@example.com",   
                "1234"                
        );

        try {
            em.getTransaction().begin();
            em.persist(c);
            em.getTransaction().commit();

            System.out.println("✅ Competitor guardado con ID: " + c.getId());

        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }
}
