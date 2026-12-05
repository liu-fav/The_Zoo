/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.enterprise;

import business.enterprise.Enterprise.EnterpriseType;
import java.util.ArrayList;

/**
 *
 * @author ladyd
 */
public class EnterpriseDirectory {
    private ArrayList<Enterprise> enterpriseList;
    public EnterpriseDirectory() {
        enterpriseList = new ArrayList<>();
    }

    public ArrayList<Enterprise> getEnterpriseList() {
        return enterpriseList;
    }
    
    //Add Enterprise
    public boolean addEnterprise(Enterprise enterprise) {
        
        if (enterprise == null){
            return false;
        }
        
        if (findEnterprise(enterprise.getEnterpriseID()) != null) {
            return false;
        }
        
        enterpriseList.add(enterprise);
        return true;
    }
    
    // Find Enterprise by ID
    public Enterprise findEnterprise(int enterpriseID) {

        for (Enterprise enterprise : enterpriseList) {

            if (enterprise.getEnterpriseID() == enterpriseID) {
                return enterprise;
            }
        }

        return null;
    }
    
    //Find Enterprise by Type
    public Enterprise findEnterpriseByType(EnterpriseType type) {
        
        if (type == null) {
            return null;
        }
        
        for (Enterprise enterprise : enterpriseList) {
            
            if (enterprise.getEnterpriseType() == type) {
                return enterprise;
            }
        }
        return null;
    }
    
    //Update Enterprise
    public boolean updateEnterprise(int enterpriseID, String name, String country) {
        Enterprise enterprise = findEnterprise(enterpriseID);
        
        if (enterprise == null || name == null || name.trim().isEmpty() || country == null || country.trim().isEmpty()) {        
        return false;
        }
        
        enterprise.setName(name);
        enterprise.setCountry(country);
        return true;
    }
    
    //Delete Enterprise
    public boolean deleteEnterprise(int enterpriseID) {
        Enterprise enterprise = findEnterprise(enterpriseID);
        
        if (enterprise == null) {
            return false;
        }
        
        enterpriseList.remove(enterprise);
        return true;    
       
     
        
    }
    
}
