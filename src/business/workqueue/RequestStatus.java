/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.workqueue;

/**
 *
 * @author Tyrone Redmond II
 */
public enum RequestStatus {
    
    PENDING("pending"),
    ASSIGNED("Assigned"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed"),
    REJECTED("Rejected"),
    CANCELLED("Cancelled");
    
    private final String value;
    
    private RequestStatus(String value) {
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
