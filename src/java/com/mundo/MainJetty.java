/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mundo;

import com.example.PersistenceManager;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.webapp.WebAppContext;

public class MainJetty {

    public static void main(String[] args) throws Exception {

        String webappDirLocation = "web/";

        String webPort = System.getenv("PORT");
        if (webPort == null || webPort.isEmpty()) {
            webPort = "8081";
        }

        Server server = new Server(Integer.valueOf(webPort));

        WebAppContext root = new WebAppContext();
        root.setContextPath("/");
        root.setDescriptor(webappDirLocation + "WEB-INF/web.xml");
        root.setResourceBase(webappDirLocation);
        root.setParentLoaderPriority(true);

        // 🔥 inicializa JPA
        PersistenceManager.getInstance().getEntityManagerFactory();

        server.setHandler(root);
        server.start();
        server.join();
    }
}
