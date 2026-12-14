/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package ui.headzookeeper;

import business.animal.Animal;
import business.animal.AnimalCategory;
import business.animal.AnimalDirectory;
import business.animal.Exhibit;
import business.animal.ExhibitDirectory;
import business.animal.HealthStatus;
import business.enterprise.AnimalManagement;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import business.workqueue.WorkRequest;
import business.workqueue.AnimalCareTaskRequest;
import business.workqueue.DietAssignmentRequest;
import business.workqueue.EmergencyEscalationRequest;
import business.workqueue.EmergencyMedicalRequest;
import business.workqueue.HealthExamRequest;
import business.workqueue.QuarantineSanitationRequest;
import business.workqueue.SpecialistAssignmentRequest;
import business.Business;
import business.report.ReportService;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * 
 */
public class headZooKeeperManageAnimalsJPanel extends javax.swing.JPanel {
    private JPanel CardSequencePanel;
    private AnimalDirectory animalDirectory;
    private ExhibitDirectory exhibitDirectory;
    private final ArrayList<Animal> rowAnimals = new ArrayList<>();
    private AnimalManagement enterprise;

    /**
     * Creates new form headZooKeeperManageAnimalsJPanel
     */
    public headZooKeeperManageAnimalsJPanel(JPanel CardSequencePanel, AnimalManagement enterprise) {
        this.CardSequencePanel = CardSequencePanel;
        this.enterprise = enterprise;
        this.animalDirectory = enterprise.getAnimalDirectory();
        this.exhibitDirectory = enterprise.getExhibitDirectory();
        
        initComponents();
        configureTable();
        refreshTable();        
    }
    
    private void configureTable() {
        tblAnimals.getColumnModel().getColumn(3)
                .setCellEditor(new DefaultCellEditor(new JComboBox<>(AnimalCategory.values())));
        tblAnimals.getColumnModel().getColumn(6)
                .setCellEditor(new DefaultCellEditor(new JComboBox<>(exhibitDirectory.getExhibitList().toArray(new Exhibit[0]))));
        tblAnimals.getColumnModel().getColumn(8)
            .setCellEditor(new DefaultCellEditor(new JComboBox<>(HealthStatus.values())));
        tblAnimals.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);      
    }
    
    public void refreshTable() {
        DefaultTableModel model = (DefaultTableModel) tblAnimals.getModel();
        model.setRowCount(0);
        rowAnimals.clear();
        
        for (Animal animal : animalDirectory.getAnimalList()) {
            addAnimalToTable(animal);
        }
        configureTable();
    }
    
    private void addAnimalToTable(Animal animal) {
        DefaultTableModel model = (DefaultTableModel) tblAnimals.getModel();
        
        model.addRow(new Object[] {
            animal.getAnimalId(),
            animal.getName(),
            animal.getSpecies(),
            animal.getCategory(),
            animal.getDateOfBirth() == null
                ? "" : animal.getDateOfBirth().toString(),
            animal.getWeightKg(),
            animal.getExhibit(),
            animal.getOriginCountry(),
            animal.getHealthStatus()
        });
        rowAnimals.add(animal);        
    }
    
    private boolean isAnimalInUse(Animal animal) {
        ReportService reportService = new ReportService(Business.getInstance());
        
        for (WorkRequest request : reportService.getAllRequests()) {
            if (request instanceof AnimalCareTaskRequest && ((AnimalCareTaskRequest) request).getAnimal() == animal) {
                return true;
            }
            if (request instanceof DietAssignmentRequest && ((DietAssignmentRequest) request).getAnimal() == animal) {
                return true;
            }
            if (request instanceof EmergencyEscalationRequest && ((EmergencyEscalationRequest) request).getAnimal() == animal) {
                return true;
            }
            if (request instanceof EmergencyMedicalRequest && ((EmergencyMedicalRequest) request).getAnimal() == animal) {
                return true;
            }
            if (request instanceof HealthExamRequest && ((HealthExamRequest) request).getAnimal() == animal) {
                return true;
            }
            if (request instanceof SpecialistAssignmentRequest && ((SpecialistAssignmentRequest) request).getAnimal() == animal) {
                return true;
            }
            if (request instanceof QuarantineSanitationRequest && ((QuarantineSanitationRequest) request).getAnimal() == animal) {
                return true;
            }
        }               
        return false;            
               
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblAnimals = new javax.swing.JTable();
        btnCreate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnSaveChanges = new javax.swing.JButton();
        btnDiscardChanges = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setBackground(new java.awt.Color(0, 153, 153));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitle.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        lblTitle.setText("Manage Animals");
        add(lblTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(34, 6, -1, -1));

        tblAnimals.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Animal ID", "Name", "Species", "Category", "Date of Birth", "Weight (kg)", "Exhibit", "Origin Country", "Health Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class, java.lang.String.class, java.lang.Double.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, true, true, true, true, true, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblAnimals);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(14, 52, 730, 228));

        btnCreate.setText("Create");
        btnCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateActionPerformed(evt);
            }
        });
        add(btnCreate, new org.netbeans.lib.awtextra.AbsoluteConstraints(34, 298, -1, -1));

        btnDelete.setText("Delete");
        btnDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDeleteActionPerformed(evt);
            }
        });
        add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(632, 298, -1, -1));

        btnSaveChanges.setText("Save Changes");
        btnSaveChanges.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveChangesActionPerformed(evt);
            }
        });
        add(btnSaveChanges, new org.netbeans.lib.awtextra.AbsoluteConstraints(213, 333, -1, -1));

        btnDiscardChanges.setText("Discard Changes");
        btnDiscardChanges.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDiscardChangesActionPerformed(evt);
            }
        });
        add(btnDiscardChanges, new org.netbeans.lib.awtextra.AbsoluteConstraints(328, 333, -1, -1));

        btnBack.setText("<<<Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        add(btnBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(34, 374, -1, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        if (tblAnimals.isEditing()) {
            tblAnimals.getCellEditor().cancelCellEditing();
        }
        ((CardLayout) CardSequencePanel.getLayout())
            .show(CardSequencePanel, "HeadZooKeeperWorkArea");
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnDiscardChangesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDiscardChangesActionPerformed
        if (tblAnimals.isEditing()) {
            tblAnimals.getCellEditor().cancelCellEditing();
        }
        refreshTable();
    }//GEN-LAST:event_btnDiscardChangesActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (tblAnimals.isEditing()) {
            tblAnimals.getCellEditor().cancelCellEditing();
        }
        int selectedViewRow = tblAnimals.getSelectedRow();
        if (selectedViewRow < 0) {           
            JOptionPane.showMessageDialog(this,
                    "Select an animal to delete.",
                    "No Animal Selected",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        int selectedRow = tblAnimals.convertRowIndexToModel(selectedViewRow);
        Animal animal = rowAnimals.get(selectedRow);
        if (isAnimalInUse(animal)) {
            JOptionPane.showMessageDialog(this, "This animal has associated work requests " + "and cannot be deleted.", 
                    "Animal Is IN Use", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirmation = JOptionPane.showConfirmDialog(this, "Delete animal \"" + animal.getName() + "\"?",
                "Confirm Animal Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmation != JOptionPane.YES_OPTION) {
            return;
        }
        animalDirectory.deleteAnimal(animal.getAnimalId());
        refreshTable();
        JOptionPane.showMessageDialog(this, "Animal deleted Successfully");
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnSaveChangesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveChangesActionPerformed
        if (tblAnimals.isEditing()) {
            if (!tblAnimals.getCellEditor().stopCellEditing()) {
                return;
            }
        }
        DefaultTableModel model = (DefaultTableModel) tblAnimals.getModel();
        Map<Exhibit, Integer> exhibitCounts = new HashMap<>();
        
        //Validate rows before saving
        for (int i = 0; i < model.getRowCount(); i++) {
            try {
                String name = model.getValueAt(i, 1).toString().trim();
                String species = model.getValueAt(i, 2).toString().trim();
                
                AnimalCategory category = (AnimalCategory) model.getValueAt(i, 3);
                LocalDate dob = LocalDate.parse(model.getValueAt(i, 4).toString());
                double weight = Double.parseDouble(model.getValueAt(i, 5).toString());
                Exhibit exhibit = (Exhibit) model.getValueAt(i, 6);
                String origin = model.getValueAt(i, 7).toString().trim();
                HealthStatus health = (HealthStatus) model.getValueAt(i, 8);
                
                if (name.isEmpty() || species.isEmpty() || origin.isEmpty()
                        || category == null || exhibit == null || health == null) {
                    throw new IllegalArgumentException("All fields are required.");
                }
                if (!Double.isFinite(weight) || weight <= 0) {
                    throw new IllegalArgumentException("weight must be a positive number.");
                }
                if (dob.isAfter(LocalDate.now())) {
                    throw new IllegalArgumentException("Date of Birth cannot be in the futgure.");
                }
                if (category != exhibit.getCategory()) {
                    throw new IllegalArgumentException("Animal category must match exhibit category.");
                }
                int count = exhibitCounts.getOrDefault(exhibit, 0) + 1;
                exhibitCounts.put(exhibit, count);
                if (count > exhibit.getCapacity()) {
                    throw new IllegalArgumentException("Exhibit capacity exceeded: " + exhibit.getName());
                }
            }catch (Exception e) {
                JOptionPane.showMessageDialog(this,"Invalid data for Animal ID " + model.getValueAt(i, 0)
                        + ": " + e.getMessage(),"Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        
        //Save changes after all rows pass validation
        for (int i = 0; i < model.getRowCount(); i++) {
            Animal animal = rowAnimals.get(i);
            animal.setName(model.getValueAt(i, 1).toString().trim());
            animal.setSpecies(model.getValueAt(i, 2).toString().trim());
            animal.setCategory((AnimalCategory) model.getValueAt(i, 3));
            animal.setDateOfBirth(LocalDate.parse(model.getValueAt(i, 4).toString()));
            animal.setWeightKg(Double.parseDouble(model.getValueAt(i, 5).toString()));
            animal.setExhibit((Exhibit) model.getValueAt(i, 6));
            animal.setOriginCountry(model.getValueAt(i, 7).toString().trim());
            animal.setHealthStatus((HealthStatus) model.getValueAt(i, 8));
    }
        refreshTable();
        JOptionPane.showMessageDialog(this, "Animal changes saved successfully.");                 
        
        
        
    }//GEN-LAST:event_btnSaveChangesActionPerformed

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed
        for (java.awt.Component component : CardSequencePanel.getComponents()) {
            if ("HeadZooKeeperCreateAnimal".equals(component.getName())) {
                CardSequencePanel.remove(component);
                break;
            }
        }
        
        headZooKeeperCreateAnimalJPanel createPanel = new headZooKeeperCreateAnimalJPanel(
                CardSequencePanel, enterprise, this);
        createPanel.setName("HeadZooKeeperCreateAnimal");
        
        CardSequencePanel.add(createPanel, "HeadZooKeeperCreateAnimal");
        ((CardLayout) CardSequencePanel.getLayout()).show(CardSequencePanel, "HeadZooKeeperCreateAnimal");
        
        CardSequencePanel.revalidate();
        CardSequencePanel.repaint();
        
    }//GEN-LAST:event_btnCreateActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnCreate;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnDiscardChanges;
    private javax.swing.JButton btnSaveChanges;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tblAnimals;
    // End of variables declaration//GEN-END:variables
}
