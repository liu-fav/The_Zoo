package ui.headzookeeper;

import ui.keeper.*;
import ui.maintenance.*;
import business.Business;
import business.network.Network;
import business.enterprise.Enterprise;
import business.organization.BirdOrganization;
import business.organization.MaintenanceOrganization;
import business.organization.MammalOrganization;
import business.organization.Organization;
import business.organization.ReptileOrganization;
import business.useraccount.UserAccount;
import business.workqueue.RequestStatus;
import business.workqueue.WorkRequest;
import business.workqueue.SpecialistAssignmentRequest;
import java.awt.CardLayout;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import business.workqueue.AnimalCareTaskRequest;
import business.workqueue.DietAssignmentRequest;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import business.workqueue.Priority;
        
        

public class headZooKeeperViewQueueJPanel extends javax.swing.JPanel {
    private JPanel CardSequencePanel;
    private Business business;
    private UserAccount useraccount;
    private String queueView;
    private Organization keeperOrganization;
    //Head Zoo Keeper enterprise and organization
    private Enterprise headKeeperEnterprise;
    private List<Organization> keeperOrganizations;

    public headZooKeeperViewQueueJPanel(JPanel cardSequencePanel, Business business, UserAccount useraccount, String queueView) {
        CardSequencePanel = cardSequencePanel;
        this.business = business;
        this.useraccount = useraccount;
        this.queueView = queueView;
        keeperOrganization = findKeeperOrganization();
        headKeeperEnterprise = findHeadKeeperEnterprise();
        keeperOrganizations = findKeeperOrganizations();
        System.out.print("Head Keeper Enterprise: " + headKeeperEnterprise);
        System.out.println("Keeper Organizations Found: " + keeperOrganizations.size());
        System.out.println("Combined Work Requests: " + getOrganizationRequests().size());
        initComponents();
        //listener for clicking around a table.
        UserAccountTable.getSelectionModel().addListSelectionListener(event -> updateActionButtons());
        refreshTable();
    }

    public void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) UserAccountTable.getModel();
        if ("COMPLETED".equals(queueView)) {
            model.setColumnIdentifiers(new Object[] {"Request ID", "Date Completed", "Details", "Status", "Assigned",
            "Task Description", "Priority", "Due Date"});
        } else {
            model.setColumnIdentifiers(new Object[] {"Request ID", "Date Requested", "Details", "Status", "Assigned",
            "Task Description", "Priority", "Due Date"});
        }
        model.setRowCount(0);

        if ("ORGANIZATION".equals(queueView) && keeperOrganizations.isEmpty()) {
            jLabel2.setText("Animal Management organizations not found");
            updateActionButtons();
            return;
        }

        List<WorkRequest> requests;
        if ("ORGANIZATION".equals(queueView)) {
            jLabel2.setText("Animal Management Queues");
            requests = getOrganizationRequests();
        } else if ("ASSIGNED".equals(queueView)) {
            jLabel2.setText("Assigned Specialist Tasks");
            if (useraccount == null) {
                updateActionButtons();
                return;
            }
            requests = useraccount.getWorkQueue().getWorkRequestList();
        } else if ("COMPLETED".equals(queueView)) {
            jLabel2.setText("Completed Specialist Tasks");
            if (useraccount == null) {
                updateActionButtons();
                return;
            }
            requests = useraccount.getWorkQueue().getWorkRequestList();
        }else{
            return;
        }

        for (WorkRequest request : requests) {
            if (request == null) {
                continue;
            }
            if (!isKeeperRequest(request)) {
                continue;
            }           
            if ("ORGANIZATION".equals(queueView) && request.getStatus() == RequestStatus.COMPLETED) {
                continue;
            }
            if (!"ORGANIZATION".equals(queueView) && request.getSender() != useraccount) {
                continue;
            }
            if (!"ORGANIZATION".equals(queueView) && !(request instanceof SpecialistAssignmentRequest)) {
                continue;
            }
            if ("COMPLETED".equals(queueView) && request.getStatus() != RequestStatus.COMPLETED) {
                continue;
            }
            if ("ASSIGNED".equals(queueView) && request.getStatus() != RequestStatus.ASSIGNED && request.getStatus() != RequestStatus.IN_PROGRESS) {
                continue;
            }

            String taskDate;
            if ("COMPLETED".equals(queueView)) {
                taskDate = request.getResolveDate() == null ? "" : request.getResolveDate().toString();
            } else {
                taskDate = request.getRequestDate() == null ? "" : request.getRequestDate().toString();
            }
            
            String taskDescription = "";
            String priority = "";
            String dueDate = "";
            
            if (request instanceof SpecialistAssignmentRequest) {
                SpecialistAssignmentRequest assignment = (SpecialistAssignmentRequest) request;
                taskDescription = assignment.getTaskDescription();
                priority = assignment.getPriority() == null ? "" : assignment.getPriority().toString();
                dueDate = assignment.getDueDate() == null ? "" : assignment.getDueDate().toString();
            }
           
            model.addRow(new Object[] {
                request.getRequestId(),
                taskDate,
                request.getMessage() == null ? "" : request.getMessage(),
                request.getStatus() == null ? "" : request.getStatus().toString(),
                request.getReciever() == null ? "" : request.getReciever().getUsername(), taskDescription, priority, dueDate
            });
        }
        updateActionButtons();
    }

    private void updateActionButtons() {
        WorkRequest request = getSelectedOrganizationRequest();
        boolean canModify = "ORGANIZATION".equals(queueView)
                && useraccount != null;
        btnTakeTask.setEnabled(canModify && canUpdateRequest(request));
        btnCompleteTask.setEnabled(canModify && canDeleteRequest(request));
    }

    private WorkRequest getSelectedOrganizationRequest() {
        int selectedRow = UserAccountTable.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }
        int modelRow = UserAccountTable.convertRowIndexToModel(selectedRow);
        Object requestId = UserAccountTable.getModel().getValueAt(modelRow, 0);
        if (!(requestId instanceof Integer)) {
            return null;
        }
        for (Organization organization : keeperOrganizations) {
            WorkRequest request = organization.getWorkQueue().findWorkRequest((Integer) requestId);
            if (request != null) {
                return request;
            }
        }
        return null;
    }
    
    private boolean canUpdateRequest(WorkRequest request) {
        return request instanceof SpecialistAssignmentRequest
                && request.getSender() == useraccount
                && request.getStatus() == RequestStatus.PENDING
                && request.getReciever() == null;
    }
    
    private boolean canDeleteRequest(WorkRequest request) {
        return canUpdateRequest(request);
    }
    
    private boolean isKeeperRequest(WorkRequest request)  {
        return request instanceof AnimalCareTaskRequest || request instanceof DietAssignmentRequest
                || request instanceof SpecialistAssignmentRequest;
    }

    private boolean isTakeable(WorkRequest request) {
        return request != null&& isKeeperRequest(request) && request.getStatus() == RequestStatus.PENDING && request.getReciever() == null;
    }

    private boolean isTaken(WorkRequest request) {
        return request != null && isKeeperRequest(request) && request.getReciever() == useraccount && (request.getStatus() == RequestStatus.ASSIGNED || request.getStatus() == RequestStatus.IN_PROGRESS);
    }

    private Organization findKeeperOrganization() {
        if (useraccount == null) {
            return null;
        }
        for (Network network : business.getNetworkDirectory().getNetworkList()) {
            for (Enterprise enterprise : network.getEnterpriseDirectory().getEnterpriseList()) {
                for (Organization organization : enterprise.getOrganizationDirectory().getOrganizationList()) {
                    if ((organization instanceof MammalOrganization || organization instanceof ReptileOrganization 
                            || organization instanceof BirdOrganization) && organization.getUserAccountDirectory()
                                    .getUserAccountList().contains(useraccount)) {                            
                        return organization;
                    }
                }
            }
        }
        return null;
    }
    
    private List<WorkRequest> getOrganizationRequests() {
        List<WorkRequest> requests = new ArrayList<>();
        
        for (Organization organization : keeperOrganizations) {
            for (WorkRequest request : organization.getWorkQueue().getWorkRequestList()) {
                if (request != null && !requests.contains(request)) {
                    requests.add(request);
                }
            }
        }
        return requests;
    }
    
    private Enterprise findHeadKeeperEnterprise() {
        if (business == null || useraccount == null) {
            return null;
        }
        for (Network network : business.getNetworkDirectory().getNetworkList()) {
            for (Enterprise enterprise : network.getEnterpriseDirectory().getEnterpriseList()) {
                if (enterprise.getUserAccountDirectory().getUserAccountList().contains(useraccount)) {
                    return enterprise;
                }
            }
        }
        return null;
    }
    
    private List<Organization> findKeeperOrganizations() {
        List<Organization> organizations = new ArrayList<>();
        if (headKeeperEnterprise == null) {
            return organizations;
        }
        for (Organization organization : headKeeperEnterprise.getOrganizationDirectory().getOrganizationList()) {
            if (organization instanceof MammalOrganization || organization instanceof BirdOrganization
                    ||organization instanceof ReptileOrganization) {
                organizations.add(organization);
                }
            }
        return organizations;
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Back = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        UserAccountTable = new javax.swing.JTable();
        btnCompleteTask = new javax.swing.JButton();
        btnTakeTask = new javax.swing.JButton();

        setBackground(new java.awt.Color(0, 153, 153));
        setLayout(null);

        Back.setText("<< Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });
        add(Back);
        Back.setBounds(30, 370, 130, 23);

        jLabel2.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel2.setText("Maintenance Organization Queue");
        add(jLabel2);
        jLabel2.setBounds(21, 20, 580, 28);

        UserAccountTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Request ID", "Date Requested", "Details", "Status", "Assigned", "Task Description", "Priority", "Due Date"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        UserAccountTable.setFillsViewportHeight(true);
        jScrollPane1.setViewportView(UserAccountTable);

        add(jScrollPane1);
        jScrollPane1.setBounds(30, 70, 760, 280);

        btnCompleteTask.setText("Delete Request");
        btnCompleteTask.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCompleteTaskActionPerformed(evt);
            }
        });
        add(btnCompleteTask);
        btnCompleteTask.setBounds(460, 370, 130, 23);

        btnTakeTask.setText("Update Request");
        btnTakeTask.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTakeTaskActionPerformed(evt);
            }
        });
        add(btnTakeTask);
        btnTakeTask.setBounds(320, 370, 130, 23);
    }// </editor-fold>//GEN-END:initComponents

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        ((CardLayout) CardSequencePanel.getLayout()).show(CardSequencePanel, "HeadZooKeeperWorkArea");
    }//GEN-LAST:event_BackActionPerformed

    private void btnCompleteTaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompleteTaskActionPerformed
        WorkRequest request = getSelectedOrganizationRequest();
        if (!"ORGANIZATION".equals(queueView) || !canDeleteRequest(request)) {
            JOptionPane.showMessageDialog(this,"Select a pending Specialist assignment that you created.");            
            return;
        }
        int result = JOptionPane.showConfirmDialog(this,"Are you sure you want to delete Request #"
                    + request.getRequestId() + "?",
                "Confirm Delete",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        if (result != JOptionPane.YES_OPTION) {
            return;
        }
        
        int requestId = request.getRequestId();
        
        //Remove from Head zoo keepers's personal squeue
        useraccount.getWorkQueue().removeWorkRequest(requestId);
        
        //Remove from animal organization queues
        for (Organization organization : keeperOrganizations) {
            organization.getWorkQueue().removeWorkRequest(requestId);
        }
        
        refreshTable();
        JOptionPane.showMessageDialog(this, "Specialist assignment deleted Successfully.");       
             
    }//GEN-LAST:event_btnCompleteTaskActionPerformed

    private void btnTakeTaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTakeTaskActionPerformed
        WorkRequest request = getSelectedOrganizationRequest();
        if (!"ORGANIZATION".equals(queueView) || !canUpdateRequest(request)) {
            JOptionPane.showMessageDialog(this,"Select a pending Specialist assignment that you created.");            
            return;
        }
        
        SpecialistAssignmentRequest assignment = (SpecialistAssignmentRequest) request;        
        JTextArea descriptionField = new JTextArea(assignment.getTaskDescription(), 4, 25);        
        JComboBox<Priority> priorityField = new JComboBox<>(Priority.values());        
        priorityField.setSelectedItem(assignment.getPriority());        
        JTextField dueDateField = new JTextField(assignment.getDueDate() == null? "" : assignment.getDueDate().toString());        
        Object[] fields = {
            "Task Description:", descriptionField,
            "Priority:", priorityField,
            "Due Date (YYYY-MM-DD):", dueDateField
        };
        
        int result = JOptionPane.showConfirmDialog(this, fields, "Update Specialist Assignment",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) {
            return;
        }
        
        try {
            String description = descriptionField.getText().trim();
            if (description.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Task description cannot be empty.");
                return;
            }
            
            LocalDate dueDate = LocalDate.parse(dueDateField.getText().trim());
            assignment.setTaskDescription(description);
            assignment.setPriority((Priority) priorityField.getSelectedItem());
            assignment.setDueDate(dueDate);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Specialist assignment updated successfully.");
            
        }catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid date in YYYY-MM-DD format.");
        }                 
        
  
    }//GEN-LAST:event_btnTakeTaskActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JTable UserAccountTable;
    private javax.swing.JButton btnCompleteTask;
    private javax.swing.JButton btnTakeTask;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
