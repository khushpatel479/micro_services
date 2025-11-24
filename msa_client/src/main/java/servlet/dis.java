/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlet;

import entity.Users;
import jakarta.inject.Inject;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Khush
 */
@WebServlet(name = "dis", urlPatterns = {"/dis"})
public class dis extends HttpServlet {
@Inject
client.client ml;
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet dis</title>");
            out.println("</head>");
            List<Users> dip = new ArrayList<>();
            dip = ml.display();
            
           
            
            out.println("<body>");
            out.println("<h1>Servlet dis at " + request.getContextPath() + "</h1>");
             for(Users i:dip)
            {
                            out.println("<h1>"+i.getId()+"</h1>");
                                                        out.println("<h1>"+i.getUname()+"</h1>");
                            out.println("<h1>"+i.getPassword()+"</h1>");


            }
             
             
             out.print("<form method='POST'>");
             out.print("<input type='text' name='id' placeholder='Id'/>");
             out.print("<input type='text' name='uname' placeholder='uname'/>");
             out.print("<input type='text' name='pass' placeholder='pass'/>");
             out.print("<input type='submit'/>");


             out.print("</form>");

             
             
             
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
//        processRequest(request, response);
        String id = request.getParameter("id");
        String uname = request.getParameter("uname");
        String pass= request.getParameter("pass");
        
        Users pl = new Users();
        pl.setId(id);
        pl.setUname(uname);
        pl.setPassword(pass);
        ml.ins(pl);
        response.sendRedirect("dis");

    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
