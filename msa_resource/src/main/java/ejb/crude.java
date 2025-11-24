/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import entity.Users;
import jakarta.ejb.Singleton;
import jakarta.ejb.Stateless;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Khush
 */
@Singleton
public class crude implements crudeLocal {
    List<Users> mp;
    public crude()
    {
        mp = new ArrayList<>();
        mp.add(new Users("101","khush@gmail.com" , "Khush1234"));
        mp.add(new Users("102","Patel@gmail.com" , "Patel1234"));
        mp.add(new Users("103","ABC@gmail.com" , "ABC1234"));

    }
    
    
    @Override
    public List<Users> display() {
       return mp;
    }

    @Override
    public void Insert(Users um) {
        mp.add(um);
    }

    @Override
    public List<Users> Getdetails(String Id) {
        List<Users> lp = new ArrayList<>();
        for(Users i:mp)
        {
            if(i.getId().equalsIgnoreCase(Id))
            {
                lp.add(i);
            }
        }
        return lp;
    }

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
}
