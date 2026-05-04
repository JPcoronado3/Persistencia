/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.example.services;

import com.example.PersistenceManager;
import com.example.models.Competitor;
import java.util.List;
import javax.persistence.*;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 *
 * @author juancoronado
 */
@Path("/login")
public class LoginService {

    @POST
    @Path("/auth")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(Competitor credentials) {

        EntityManager em = PersistenceManager
                .getInstance()
                .getEntityManagerFactory()
                .createEntityManager();

        try {
            TypedQuery<Competitor> q = em.createQuery(
                    "SELECT c FROM Competitor c WHERE c.email = :email AND c.password = :password",
                    Competitor.class
            );

            q.setParameter("email", credentials.getEmail());
            q.setParameter("password", credentials.getPassword());

            List<Competitor> results = q.getResultList();

            if (results.isEmpty()) {
                return Response.status(Response.Status.UNAUTHORIZED)
                        .entity("Credenciales inválidas")
                        .build();
            }

            return Response.ok(results.get(0)).build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(500).entity("Error en login").build();
        } finally {
            em.close();
        }
    }
}
