/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.role;

import business.Business;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.useraccount.UserAccount;
import javax.swing.JPanel;

/**
 *
 * @author Tyrone Redmond II
 */
public abstract class Role {
    
    public enum RoleType {
        //Admin Role
        SystemAdmin("System Administrator"),
        EnterpriseAdmin("Enterprise Administrator"),
        
        //Animal Management Enterprise
        HeadZookeeper("Head Zookeeper"),
        MammalSpecialist("Mammal Specialist"),
        ReptileSpecialist("Reptile Specialist"),
        BirdSpecialist("Bird Specialist"),
        MammalKeeper("Mammal Keeper"),
        ReptileKeeper("Reptile Keeper"),
        BirdKeeper("Bird Keeper"),
        
        //Veterinary Care Enterprise
        Veterinarian("Veterinarian"),
        EmergencyMedical("Emergency Medical Staff"),
        
        //Zoo Maintenance Enterprise
        JanitorialStaff("Janitorial Staff"),
        MaintenanceWorker("Maintenance Worker");
        
        private final String value;
        
        private RoleType(String value) {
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
    
    private final RoleType type;
    
    protected Role(RoleType type) {
        this.type = type;
    }
    
    public RoleType getType() {
        return type;
    }
    
    public abstract JPanel createWorkArea(JPanel userProcessContainer, UserAccount account,
            Organization organization, Enterprise enterprise, Network network, Business business);
            
     
    @Override
    public String toString() {
        return (type != null) ? this.type.getValue(): this.getClass().getSimpleName();
    }
}
