/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package client;

import entity.Users;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

/**
 *
 * @author Khush
 */
@RegisterRestClient(baseUri = "http://localhost:8083/msa_resource/rest/users")
public interface client {
//    @RolesAllowed({"ADMIN")
    @GET
    @Path("/display")
    @Produces(MediaType.APPLICATION_JSON)
    List<Users> display();
    
    @GET 
    @Path("/getdetails/{Id}")
    @Produces(MediaType.APPLICATION_JSON)
    List<Users> get(@PathParam("Id") String Id);
    
    @POST
    @Path("/insert")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Users ins(Users um);
}
