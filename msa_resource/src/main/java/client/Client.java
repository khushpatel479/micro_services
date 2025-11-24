/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client;

import ejb.crudeLocal;
import entity.Users;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import jakarta.ejb.EJB;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PathParam;
/**
 *
 * @author Khush
 */
//    @RolesAllowed({"ADMIN"})


@Path("/users")
public class Client {
    @EJB
    crudeLocal cl;
    @GET
    @Path("/display")
    @Produces(MediaType.APPLICATION_JSON)
    public Response display()
    {
        List<Users> im = cl.display();
        return Response.ok(im).build();
    }
    
    @GET
    @Path("/getdetails/{Id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getdetails(@PathParam("Id") String Id)
    {
        List<Users> pl = cl.Getdetails(Id);
        return Response.ok(pl).build();
    }
    
    @POST
    @Path("/insert")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response insert(Users op)
    {
        cl.Insert(op);
        return Response.ok(op).build();
    }
    
    
    
}
