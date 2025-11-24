/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import entity.Users;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author Khush
 */
@Local
public interface crudeLocal {
    public List<Users> display();
    public void Insert(Users um);
    public List<Users> Getdetails(String Id);
}
