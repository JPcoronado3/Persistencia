/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.example.services;

import com.example.PersistenceManager;
import com.example.models.Producto;
import com.example.models.Competitor;

import javax.persistence.EntityManager;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 *
 * @author juanp
 */
@Path("/products")
public class ProductService {

    @POST
    @Path("/add/{competitorId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addProduct(@PathParam("competitorId") Long competitorId, Producto p) {

        EntityManager em = PersistenceManager
                .getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            Competitor c = em.find(Competitor.class, competitorId);

            if (c == null) {
                return Response.status(404).entity("Competitor no existe").build();
            }

            p.setCompetitor(c);
            em.persist(p);

            em.getTransaction().commit();

            return Response.ok(p).build();

        } catch (Exception e) {
            e.printStackTrace();
            em.getTransaction().rollback();
            return Response.status(500).build();
        } finally {
            em.close();
        }
    }

    @GET
    @Path("/get")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllProducts() {

        EntityManager em = PersistenceManager
                .getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        try {
            return Response.ok(
                    em.createQuery("SELECT p FROM Producto p", Producto.class)
                    .getResultList()
            ).build();

        } finally {
            em.close();
        }
    }
}
