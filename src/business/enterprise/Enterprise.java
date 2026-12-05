/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.enterprise;

import business.employee.EmployeeDirectory;
import business.organization.OrganizationDirectory;
import business.role.Role;
import business.useraccount.UserAccountDirectory;
import business.workqueue.WorkQueue;
import java.util.ArrayList;

/**
 * 
 *Abstract parent class for all zoo enterprises
 * shared attributes, directories, and methods
 * 
 * TODO: Create the following enterprise subclasses:
 * AnimalCareEnterprise.java
 * VeterinaryServicesEnterprise.Java
 * FacilitiesOperationsEnterprise.java
 * 
 * Each subclass needs to 
 * -extend Enterprise
 * -Call the parent constructor
 * -Support its respective organizations and workflows
 * 
 * @author Tyrone Redmond II
 */
public abstract class Enterprise {
    private String name;
    private String country;

    private final int enterpriseID;
    private static int counter = 1;

    private final EnterpriseType enterpriseType;

    private OrganizationDirectory organizationDirectory;
    private EmployeeDirectory employeeDirectory;
    private UserAccountDirectory userAccountDirectory;
    private WorkQueue workQueue;
    
    public enum EnterpriseType {
        AnimalCare("Animal Care"),
        VeterinaryServices("Veterinary Services"),
        FacilitiesOperations("Facilities and Operations");
        private final String value;
        private EnterpriseType(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
        
        @Override
        public String toString() {
            return value;
        }
    }
    
    public Enterprise(String name, EnterpriseType enterpriseType, String country) {
        this.name = name;
        this.enterpriseType = enterpriseType;
        this.country = country;
        organizationDirectory = new OrganizationDirectory();
        employeeDirectory = new EmployeeDirectory();
        userAccountDirectory = new UserAccountDirectory();
        workQueue = new WorkQueue();
        enterpriseID = counter;
        counter++;
    }
    
    public abstract ArrayList<Role> getSupportedRole();
    public int getEnterpriseID() {
        return enterpriseID;
    }
    
    public EnterpriseType getEnterpriseType() {
        return enterpriseType;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public OrganizationDirectory getOrganizationDirectory() {
        return organizationDirectory;
    }
    
    public EmployeeDirectory getEmployeeDirectory() {
        return employeeDirectory;
    }
    
    public UserAccountDirectory getUserAccountDirectory() {
        return userAccountDirectory;
    }
    
    public WorkQueue getWorkQueue() {
        return workQueue;
    }
    
    @Override
    public String toString() {
        return name;
    } 
       

    
}
