package ui.sysadmin;

import business.Business;
import business.enterprise.AnimalManagement;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.report.ReportService;
import java.awt.CardLayout;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

public class sysAdminViewReportsJPanel extends javax.swing.JPanel {

    private Business business;
    private JPanel CardSequencePanel;

    public sysAdminViewReportsJPanel(JPanel cardSequencePanel, Business business) {
        this.business = business;
        this.CardSequencePanel = cardSequencePanel;
        initComponents();
        refreshTable();
    }

    public void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) directoryTotalsTable.getModel();
        model.setRowCount(0);

        int networkCount = business.getNetworkDirectory().getNetworkList().size();
        int enterpriseCount = 0;
        int organizationCount = 0;
        int employeeCount = business.getEmployeeDirectory().getEmployeeList().size();
        int userAccountCount = business.getUserAccountDirectory().getUserAccountList().size();
        int animalCount = 0;
        int exhibitCount = 0;

        for (Network network : business.getNetworkDirectory().getNetworkList()) {
            for (Enterprise enterprise : network.getEnterpriseDirectory().getEnterpriseList()) {
                enterpriseCount++;
                employeeCount += enterprise.getEmployeeDirectory().getEmployeeList().size();
                userAccountCount += enterprise.getUserAccountDirectory().getUserAccountList().size();

                
                if (enterprise instanceof AnimalManagement) {
                    AnimalManagement animalManagement = (AnimalManagement) enterprise;
                    animalCount += animalManagement.getAnimalDirectory().getAnimalList().size();
                    exhibitCount += animalManagement.getExhibitDirectory().getExhibitList().size();
                }

                
                for (Organization organization : enterprise.getOrganizationDirectory().getOrganizationList()) {
                    organizationCount++;
                    employeeCount += organization.getEmployeeDirectory().getEmployeeList().size();
                    userAccountCount += organization.getUserAccountDirectory().getUserAccountList().size();
                }
            }
        }

        addRow(model, "Network Directory", "Networks", networkCount);
        addRow(model, "Enterprise Directories", "Enterprises", enterpriseCount);
        addRow(model, "Organization Directories", "Organizations", organizationCount);
        addRow(model, "Employee Directories", "Employees", employeeCount);
        addRow(model, "User Account Directories", "User Accounts", userAccountCount);
        addRow(model, "Animal Directories", "Animals", animalCount);
        addRow(model, "Exhibit Directories", "Exhibits", exhibitCount);
        addRow(model, "Work Queues", "Work Requests",
                new ReportService(business).getAllRequests().size());
    }

    private void addRow(DefaultTableModel model, String directory, String itemType, int total) {
        model.addRow(new Object[] { directory, itemType, total });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        directoryTotalsTable = new javax.swing.JTable();
        btnBack = new javax.swing.JButton();
        lblTableName = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(800, 400));
        setLayout(null);

        directoryTotalsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Directory", "Item Type", "Total Items"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        directoryTotalsTable.setFillsViewportHeight(true);
        jScrollPane1.setViewportView(directoryTotalsTable);

        add(jScrollPane1);
        jScrollPane1.setBounds(110, 70, 550, 270);

        btnBack.setText("<< Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        add(btnBack);
        btnBack.setBounds(50, 350, 130, 23);

        lblTableName.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        lblTableName.setText("Directory Totals");
        add(lblTableName);
        lblTableName.setBounds(21, 20, 550, 28);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        ((CardLayout) CardSequencePanel.getLayout())
                .show(CardSequencePanel, "SystemAdminWorkArea");
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JTable directoryTotalsTable;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTableName;
    // End of variables declaration//GEN-END:variables
}
