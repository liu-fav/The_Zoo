/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import business.network.NetworkDirectory;
import business.employee.EmployeeDirectory;
import business.useraccount.UserAccountDirectory;

/**
 *Manages networks and system level admins
 * 
 * @author Tyrone Redmond II
 */
public class Business {
    private static Business business;
    private NetworkDirectory networkDirectory;
    private EmployeeDirectory employeeDirectory;
    private UserAccountDirectory userAccountDirectory;
    
    public static Business getInstance() {
        if (business == null) {
            business = new Business();
        }
        return business;
    }
    private Business(){
        networkDirectory = new NetworkDirectory();
        employeeDirectory = new EmployeeDirectory();
        userAccountDirectory = new UserAccountDirectory();
    }
    
    public NetworkDirectory getNetworkDirectory() {
        return networkDirectory;
    }
    
    public EmployeeDirectory getEmployeeDirectory() {
        return employeeDirectory;
    }
    
    public UserAccountDirectory getUserAccountDirectory() {
        return userAccountDirectory;
            
    }
}
