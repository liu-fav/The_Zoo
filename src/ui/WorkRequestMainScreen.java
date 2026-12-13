package ui;

import business.Business;
import business.role.Role;
import business.useraccount.UserAccount;
import java.awt.CardLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class WorkRequestMainScreen extends javax.swing.JPanel {

    private JPanel CardSequencePanel;
    private Business business;
    private UserAccount useraccount;
    private String prevCardName;

    public WorkRequestMainScreen(JPanel cardSequencePanel, Business business,UserAccount useraccount, String prevCardName) {
        CardSequencePanel = cardSequencePanel;
        this.business = business;
        this.useraccount = useraccount;
        this.prevCardName = prevCardName;
        initComponents();
        String[] requestTypes;
        if ((useraccount.getRole().getType() == Role.RoleType.JanitorialStaff 
                || useraccount.getRole().getType() == Role.RoleType.MaintenanceWorker)) {
            requestTypes = new String[] { "Exhibit Cleaning", "Repair","Quarantine Sanitation"};
        } else if (useraccount.getRole().getType() == Role.RoleType.MammalKeeper
                || useraccount.getRole().getType() == Role.RoleType.ReptileKeeper
                || useraccount.getRole().getType() == Role.RoleType.BirdKeeper) {
            requestTypes = new String[] { "Animal Care Task", "Emergency Medical", "Exhibit Cleaning", "Repair" };
        } else {
            requestTypes = new String[] {
                "Animal Care Task",
                "Specialist Assignment",
                "Emergency Escalation",
                "Health Exam",
                "Emergency Medical",
                "Diet Assignment",
                "Exhibit Cleaning",
                "Repair",
                "Quarantine Sanitation"
            };
        }
        cmbRequestType.setModel(new DefaultComboBoxModel<>(requestTypes));
        cmbRequestType.setSelectedIndex(-1);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblRequestType = new javax.swing.JLabel();
        cmbRequestType = new javax.swing.JComboBox<>();
        btnContinue = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setBackground(new java.awt.Color(0, 153, 153));
        setMinimumSize(new java.awt.Dimension(800, 400));
        setLayout(null);

        lblTitle.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        lblTitle.setText("Create Work Request");
        add(lblTitle);
        lblTitle.setBounds(24, 24, 550, 32);

        lblRequestType.setText("Request Type");
        add(lblRequestType);
        lblRequestType.setBounds(70, 125, 120, 25);
        add(cmbRequestType);
        cmbRequestType.setBounds(200, 125, 340, 25);

        btnContinue.setText("Continue");
        btnContinue.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnContinueActionPerformed(evt);
            }
        });
        add(btnContinue);
        btnContinue.setBounds(430, 170, 110, 25);

        btnBack.setText("<< Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        add(btnBack);
        btnBack.setBounds(200, 180, 110, 25);
    }// </editor-fold>//GEN-END:initComponents

    private void btnContinueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnContinueActionPerformed
        String requestType = (String) cmbRequestType.getSelectedItem();
        if (requestType == null) {
            JOptionPane.showMessageDialog(this, "Select a request type.","Request Type Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        for (java.awt.Component card : CardSequencePanel.getComponents()) {
            if ("CreateWorkRequest".equals(card.getName())) {
                CardSequencePanel.remove(card);
                break;
            }
        }

        CreateWorkRequest requestForm = new CreateWorkRequest(CardSequencePanel, business, useraccount, requestType);
        requestForm.setName("CreateWorkRequest");
        CardSequencePanel.add(requestForm, "CreateWorkRequest");
        ((CardLayout) CardSequencePanel.getLayout()).show(CardSequencePanel, "CreateWorkRequest");
        CardSequencePanel.revalidate();
        CardSequencePanel.repaint();
    }//GEN-LAST:event_btnContinueActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        if (prevCardName == null) {
            CardSequencePanel.removeAll();
            CardSequencePanel.revalidate();
            CardSequencePanel.repaint();
            return;
        }
        ((CardLayout) CardSequencePanel.getLayout()).show(CardSequencePanel, prevCardName);
    }//GEN-LAST:event_btnBackActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnContinue;
    private javax.swing.JComboBox<String> cmbRequestType;
    private javax.swing.JLabel lblRequestType;
    private javax.swing.JLabel lblTitle;
    // End of variables declaration//GEN-END:variables
}
