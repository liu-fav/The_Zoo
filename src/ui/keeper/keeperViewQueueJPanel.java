package ui.keeper;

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
import java.awt.CardLayout;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import business.workqueue.AnimalCareTaskRequest;
import business.workqueue.DietAssignmentRequest;
        

public class keeperViewQueueJPanel extends javax.swing.JPanel {

    private JPanel CardSequencePanel;
    private Business business;
    private UserAccount useraccount;
    private String queueView;
    private Organization keeperOrganization;

    public keeperViewQueueJPanel(JPanel cardSequencePanel, Business business, UserAccount useraccount, String queueView) {
        CardSequencePanel = cardSequencePanel;
        this.business = business;
        this.useraccount = useraccount;
        this.queueView = queueView;
        keeperOrganization = findKeeperOrganization();
        initComponents();
        //listener for clicking around a table.
        UserAccountTable.getSelectionModel().addListSelectionListener(event -> updateActionButtons());
        refreshTable();
    }

    public void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) UserAccountTable.getModel();
        if ("COMPLETED".equals(queueView)) {
            model.setColumnIdentifiers(new Object[] {"Request ID", "Date Completed", "Details", "Status", "Assigned"});
        } else {
            model.setColumnIdentifiers(new Object[] {"Request ID", "Date Requested", "Details", "Status", "Assigned"});
        }
        model.setRowCount(0);

        if ("ORGANIZATION".equals(queueView) && keeperOrganization == null) {
            jLabel2.setText("Keeper organization not found for this account");
            updateActionButtons();
            return;
        }

        List<WorkRequest> requests;
        if ("ORGANIZATION".equals(queueView)) {
            jLabel2.setText("Keeper Organization Queue");
            requests = keeperOrganization.getWorkQueue().getWorkRequestList();
        } else if ("ASSIGNED".equals(queueView)) {
            jLabel2.setText("My Assigned Keeper Tasks");
            if (useraccount == null) {
                updateActionButtons();
                return;
            }
            requests = useraccount.getWorkQueue().getWorkRequestList();
        } else if ("COMPLETED".equals(queueView)) {
            jLabel2.setText("My Completed Keeper Tasks");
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
            if (!"ORGANIZATION".equals(queueView) && request.getReciever() != useraccount) {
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

            model.addRow(new Object[] {
                request.getRequestId(),
                taskDate,
                request.getMessage() == null ? "" : request.getMessage(),
                request.getStatus() == null ? "" : request.getStatus().toString(),
                request.getReciever() == null ? "" : request.getReciever().getUsername()
            });
        }
        updateActionButtons();
    }

    private void updateActionButtons() {
        WorkRequest request = getSelectedRequest();
        boolean canModifyOrganizationQueue = "ORGANIZATION".equals(queueView)
                && useraccount != null;
        boolean canCompleteTask = canModifyOrganizationQueue || ("ASSIGNED".equals(queueView) && useraccount != null);
        btnTakeTask.setEnabled(canModifyOrganizationQueue && isTakeable(request));
        btnCompleteTask.setEnabled(canCompleteTask && isTaken(request));
    }

    private WorkRequest getSelectedRequest() {
        int selectedRow = UserAccountTable.getSelectedRow();
        if (selectedRow < 0) {
            return null;
        }
        int modelRow = UserAccountTable.convertRowIndexToModel(selectedRow);
        Object requestId = UserAccountTable.getModel().getValueAt(modelRow, 0);
        if (!(requestId instanceof Integer)) {
            return null;
        }
        if ("ORGANIZATION".equals(queueView)) {
            return keeperOrganization == null ? null : keeperOrganization.getWorkQueue().findWorkRequest((Integer) requestId);
        }
        return useraccount == null ? null : useraccount.getWorkQueue().findWorkRequest((Integer) requestId);
    }
    
    private boolean isKeeperRequest(WorkRequest request)  {
        return request instanceof AnimalCareTaskRequest || request instanceof DietAssignmentRequest;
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
        setPreferredSize(new java.awt.Dimension(800, 400));
        setLayout(null);

        Back.setText("<< Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });
        add(Back);
        Back.setBounds(110, 360, 130, 23);

        jLabel2.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        jLabel2.setText("Maintenance Organization Queue");
        add(jLabel2);
        jLabel2.setBounds(21, 20, 580, 28);

        UserAccountTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Request ID", "Date Requested", "Details", "Status", "Assigned"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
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
        jScrollPane1.setBounds(110, 70, 560, 280);

        btnCompleteTask.setText("Complete Task");
        btnCompleteTask.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCompleteTaskActionPerformed(evt);
            }
        });
        add(btnCompleteTask);
        btnCompleteTask.setBounds(540, 360, 130, 23);

        btnTakeTask.setText("Take Task");
        btnTakeTask.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTakeTaskActionPerformed(evt);
            }
        });
        add(btnTakeTask);
        btnTakeTask.setBounds(400, 360, 130, 23);
    }// </editor-fold>//GEN-END:initComponents

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        ((CardLayout) CardSequencePanel.getLayout()).show(CardSequencePanel, "KeeperWorkArea");
    }//GEN-LAST:event_BackActionPerformed

    private void btnCompleteTaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCompleteTaskActionPerformed
        WorkRequest request = getSelectedRequest();
        if (!isTaken(request) || (!"ORGANIZATION".equals(queueView) && !"ASSIGNED".equals(queueView))) {
            JOptionPane.showMessageDialog(this,"Select a task assigned to you before it was completed.","Task Not Assigned", JOptionPane.WARNING_MESSAGE);
            updateActionButtons();
            return;
        }

        request.setStatus(RequestStatus.COMPLETED);
        request.setResolveDate(new Date());
        refreshTable();
    }//GEN-LAST:event_btnCompleteTaskActionPerformed

    private void btnTakeTaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTakeTaskActionPerformed
        WorkRequest request = getSelectedRequest();
        if (!isTakeable(request) || !"ORGANIZATION".equals(queueView) || useraccount == null) {
            JOptionPane.showMessageDialog(this,"Select a pending, unassigned task to take.","Task Unavailable", JOptionPane.WARNING_MESSAGE);
            updateActionButtons();
            return;
        }

        if (useraccount.getWorkQueue().findWorkRequest(request.getRequestId()) == null && !useraccount.getWorkQueue().addWorkRequest(request)) {
            JOptionPane.showMessageDialog(this,"The task could not be added to your work queue.","Assignment Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }

        request.setReciever(useraccount);
        request.setStatus(RequestStatus.ASSIGNED);
        refreshTable();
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
