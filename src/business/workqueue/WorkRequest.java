/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.workqueue;

import business.useraccount.UserAccount;
import java.util.Date;

/**
 *
 * @author Tyrone Redmond II
 */
public class WorkRequest {
    
    private final int requestId;
    private static int count = 1;
    
    private String message;
    private UserAccount sender;
    private UserAccount receiver;
    private RequestStatus status;
    private Date requestDate;
    private Date resolveDate;
    
    public WorkRequest() {
        requestId = count;
        count++;
        
        requestDate = new Date();
        status = RequestStatus.PENDING;        
    }
    
    public int getRequestId() {
        return requestId;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;        
    }
    
    public UserAccount getSender() {
        return sender;
    }
    
    public void setSender(UserAccount sender) {
        this.sender = sender;
    }
    
    public UserAccount getReciever() {
        return receiver;
    }
    
    public  void setReciever(UserAccount receiver) {
        this.receiver = receiver;
    }
    
    public RequestStatus getStatus() {
        return status;
    }

    public void setStatus(RequestStatus status) {
        this.status = status;
    }

    public Date getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(Date requestDate) {
        this.requestDate = requestDate;
    }

    public Date getResolveDate() {
        return resolveDate;
    }

    public void setResolveDate(Date resolveDate) {
        this.resolveDate = resolveDate;
    }

    @Override
    public String toString() {
        return this.message;
    }
}
    

