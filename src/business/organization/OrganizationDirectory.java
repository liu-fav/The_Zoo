/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.organization;

import business.organization.Organization.Type;
import java.util.ArrayList;

/**
 *
 * @author Tyrone Redmond II
 */
public class OrganizationDirectory {
    private ArrayList<Organization> organizationList;
    public OrganizationDirectory() {
        organizationList = new ArrayList<>();
    }
    
    public ArrayList<Organization> getOrganizationList() {
        return organizationList;
    }
    
    //Add Organization
    public boolean addOrganizaion(Organization organization) {
        
        if (organization == null) {
            return false;
        }
        
        if (findOrganization(organization.getOrganizationID()) != null) {
            return false;
        }
        
        organizationList.add(organization);
        return true;
    }
    
    //Find Organization by ID
    public Organization findOrganization(int organizationID) {
        
        for (Organization organization : organizationList) {
            
            if (organization.getOrganizationID() == organizationID) {
                return organization;
            }
        }
        return null;        
    }
    
    //Find Organization by Type
    public Organization findOrganizationByType(Type type) {
        
        if (type == null) {
            return null;
        }
        
        for (Organization organization : organizationList) {
            
            if (organization.getType() == type) {
                return organization;
            }
        }
        
        return null;
    }
    
    //Update Organization
    public boolean updateOrganization(int organizationID, String name) {
        Organization organization = findOrganization(organizationID);
        
        if (organization == null || name == null || name.trim().isEmpty()) {
            return false;
        }
        
        organization.setName(name);
        return true;
    }
    
    //Delete Organization
    public boolean deleteOrganization(int organizationID) {
        Organization organization = findOrganization(organizationID);
        
        if (organization == null) {
            return false;
        }
        
        organizationList.remove(organization);
        return true;
    }
}
    

