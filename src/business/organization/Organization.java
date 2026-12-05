/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.organization;

import business.employee.EmployeeDirectory;
import business.role.Role;
import business.useraccount.UserAccountDirectory;
import business.workqueue.WorkQueue;
import java.util.ArrayList;

/**
 *
 * @author Tyrone Redmond II
 */
public abstract class Organization {
    
    private String name;
    private WorkQueue workQueue;
    private EmployeeDirectory employeeDirectory;
    private UserAccountDirectory userAccountDirectory;
    
    private final int organizationID;
    private static int counter = 1;
    private final Type type;
    
    public enum Type {
        Admin("Admin Organization"),
        
        //Animal Care
        Mammal("Mammal Management"),
        Reptile("Reptile Management"),
        Bird("Bird Management"),
        
        //Veterinary Services
        Veterinary("Veterinary Staff"),
        EmergencyMedical("Emergency Medical"),
        
        //Facilities and Operations
        Janitorial("Janitorial Services"),
        Maintenance("Maintenance");
        
        private final String value;
        private Type(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
        
        @Override 
        public String toString(){
            return value;
        }
    }
    
    public Organization(String name, Type type) {
        this.name = name;
        this.type = type;
        workQueue = new WorkQueue();
        employeeDirectory = new EmployeeDirectory();
        userAccountDirectory = new UserAccountDirectory();
        organizationID = counter;
        counter++;
    }
    
    public abstract ArrayList<Role> getSupportRole();
    public int getOrganizationID() {
        return organizationID;
    }
    
    public Type getType() {
        return type;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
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
    
    public void setWorkQueue(WorkQueue workQueue) {
        this.workQueue = workQueue;
    }
    
    @Override
    public String toString() {
        return name;
    }
    
}
