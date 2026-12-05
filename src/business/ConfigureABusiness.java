/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business;

import business.network.Network;

/**
 *
 * @author Tyrone Redmond II
 */
public class ConfigureABusiness {
    
    public static Business configure(){
        
        Business business = Business.getInstance();
        
      
        
        if (!business.getNetworkDirectory()
                .getNetworkList().isEmpty()) {
            return business;
        }
        
        // Configure network
        Network network = business.getNetworkDirectory().createNetwork("Hedgehog Zoo");
        
        
        // Cnfigure enterprises
        // Configure organizations
        // Configure employees
        // Configure user accounts
        
        return business;
    }
    
}
