/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package business.workqueue;

import java.util.ArrayList;

/**
 *
 * @author Tyrone Redmond II
 */
public class WorkQueue {
    private ArrayList<WorkRequest> workRequestList;
    
    public WorkQueue() {
        workRequestList = new ArrayList<>();
    }
    
    public ArrayList<WorkRequest> getWorkRequestList() {
        return workRequestList;
    }
    
    //Add Work Request
    public boolean addWorkRequest(WorkRequest request) {
        
        if (request == null) {
            return false;
        }
    
        if (findWorkRequest(request.getRequestId()) != null) {
            return false;
        }
    
        workRequestList.add(request);    
        return true;
    }
    
    //Find Work Request
    public WorkRequest findWorkRequest(int requestId) {
        
        for (WorkRequest request : workRequestList) {
            
            if (request.getRequestId() == requestId) {
                return request;
            }
        }
        return null;
    }
    
    //Remove Work Request
    public boolean removeWorkRequest(int requestId) {
        
        WorkRequest request = findWorkRequest(requestId);
        
        if (request == null) {
            return false;
        }
        
        workRequestList.remove(request);
        return true;
    }
    
    //Filter Work Request by Status
    public ArrayList<WorkRequest> getRequestsByStatus(RequestStatus status) {
        
        ArrayList<WorkRequest> filteredList = new ArrayList<>();

        for (WorkRequest request : workRequestList) {

            if (request.getStatus() == status) {
                filteredList.add(request);
            }
        }

        return filteredList;
    }
}

    
    

