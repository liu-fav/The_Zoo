package ui;

import business.Business;
import business.animal.Animal;
import business.animal.AnimalCategory;
import business.animal.Exhibit;
import business.enterprise.AnimalManagement;
import business.enterprise.Enterprise;
import business.network.Network;
import business.organization.Organization;
import business.useraccount.UserAccount;
import business.util.Validator;
import business.workqueue.AnimalCareTaskRequest;
import business.workqueue.DietAssignmentRequest;
import business.workqueue.EmergencyEscalationRequest;
import business.workqueue.EmergencyMedicalRequest;
import business.workqueue.ExhibitCleaningRequest;
import business.workqueue.HealthExamRequest;
import business.workqueue.Priority;
import business.workqueue.QuarantineSanitationRequest;
import business.workqueue.RepairRequest;
import business.workqueue.RequestStatus;
import business.workqueue.SpecialistAssignmentRequest;
import business.workqueue.WorkRequest;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CreateWorkRequest extends javax.swing.JPanel {

    private JPanel CardSequencePanel;
    private Business business;
    private UserAccount useraccount;
    private String requestType;
    private int typeFieldRow;
    private Map<String, JComponent> typeFields = new LinkedHashMap<>();

    public CreateWorkRequest(JPanel cardSequencePanel, Business business,
            UserAccount useraccount, String requestType) {
        CardSequencePanel = cardSequencePanel;
        this.business = business;
        this.useraccount = useraccount;
        this.requestType = requestType;
        initComponents();
        lblRequestTypeValue.setText(requestType);
        buildTypeFields();
    }

    private void buildTypeFields() {
        if (requestType.equals("Animal Care Task")) {
            addTypeField("Animal", createAnimalCombo());
            addChoiceField("Task Type", "Feeding", "Transport", "Exhibit upkeep");
            addPriorityField();
            addDateField("Due Date");
        } else if (requestType.equals("Specialist Assignment")) {
            addTypeField("Animal", createAnimalCombo());
            addPriorityField();
            addDateField("Due Date");
        } else if (requestType.equals("Emergency Escalation")) {
            addTypeField("Animal", createAnimalCombo());
            addTextField("Clinical Summary");
            addPriorityField();
        } else if (requestType.equals("Health Exam")) {
            addTypeField("Animal", createAnimalCombo());
            addTextField("Symptoms");
            addPriorityField();
        } else if (requestType.equals("Emergency Medical")) {
            addTypeField("Animal", createAnimalCombo());
            addTextField("Location");
        } else if (requestType.equals("Diet Assignment")) {
            addTypeField("Animal", createAnimalCombo());
            addTextField("Diet Plan");
            addTextField("Feedings Per Day", "1");
            addDateField("Start Date");
        } else if (requestType.equals("Exhibit Cleaning")) {
            addTypeField("Exhibit", createExhibitCombo());
            addChoiceField("Cleaning Type", "Routine", "Deep clean");
            addPriorityField();
            addDateField("Scheduled Date");
        } else if (requestType.equals("Repair")) {
            addTypeField("Exhibit", createExhibitCombo());
            addPriorityField();
            addTextField("Estimated Cost", "0");
        } else if (requestType.equals("Quarantine Sanitation")) {
            addTypeField("Animal", createAnimalCombo());
            addTextField("Area");
            addChoiceField("Hazard Level", "Standard", "Biohazard");
        }
        typeFieldsPanel.revalidate();
        typeFieldsPanel.repaint();
    }

    private void addTypeField(String name, JComponent component) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridy = typeFieldRow;
        labelConstraints.anchor = GridBagConstraints.WEST;
        typeFieldsPanel.add(new javax.swing.JLabel(name), labelConstraints);

        GridBagConstraints inputConstraints = new GridBagConstraints();
        inputConstraints.gridy = typeFieldRow;
        inputConstraints.fill = GridBagConstraints.HORIZONTAL;
        typeFieldsPanel.add(component, inputConstraints);

        typeFields.put(name, component);
        typeFieldRow++;
    }

    private void addTextField(String name) {
        addTextField(name, "");
    }

    private void addTextField(String name, String v) {
        JTextField field = new JTextField(v);
        addTypeField(name, field);
    }

    private void addDateField(String name) {
        JTextField field = new JTextField(LocalDate.now().toString());
        field.setToolTipText("Date format: yyyy-MM-dd");
        addTypeField(name, field);
    }

    private void addChoiceField(String name, String... options) {
        addTypeField(name, new JComboBox<>(options));
    }

    private void addPriorityField() {
        addTypeField("Priority", new JComboBox<>(Priority.values()));
    }

    private JComboBox<Animal> createAnimalCombo() {
        JComboBox<Animal> combo = new JComboBox<>();
        if (business != null) {
            for (Network network : business.getNetworkDirectory().getNetworkList()) {
                for (Enterprise enterprise : network.getEnterpriseDirectory().getEnterpriseList()) {
                    if (enterprise instanceof AnimalManagement) {
                       for (Animal animal : ((AnimalManagement) enterprise).getAnimalDirectory().getAnimalList()) {
                            combo.addItem(animal);
                       }
                    }
                }
           }
        }
        return combo;
    }

    private JComboBox<Exhibit> createExhibitCombo() {
        JComboBox<Exhibit> combo = new JComboBox<>();
        if (business != null) {
            for (Network network : business.getNetworkDirectory().getNetworkList()) {
                for (Enterprise enterprise : network.getEnterpriseDirectory().getEnterpriseList()) {
                  if (enterprise instanceof AnimalManagement) {

                      for (Exhibit exhibit: ((AnimalManagement) enterprise).getExhibitDirectory().getExhibitList()) {
                            combo.addItem(exhibit);
                        }
                    }
                }
            }
        }
        return combo;
    }

    private WorkRequest createTypedRequest(String message) {
        //animal care requests
        if (requestType.equals("Animal Care Task")) {
            Animal animal = (Animal) ((JComboBox) typeFields.get("Animal")).getSelectedItem();
            if (animal == null) {
                showValidationError("Select an animal.");
                return null;
            }
            String taskType = (String) ((JComboBox) typeFields.get("Task Type")).getSelectedItem();
            Priority priority = (Priority) ((JComboBox) typeFields.get("Priority")).getSelectedItem();
            LocalDate dueDate = Validator.parseLocalDate(
                    ((JTextField) typeFields.get("Due Date")).getText());
            if (taskType == null || priority == null) {
                return null;
            }
            if (dueDate == null) {
                showValidationError("Due Date must use the yyyy-MM-dd format.");
                return null;
            }
            AnimalCareTaskRequest request = new AnimalCareTaskRequest();
            request.setAnimal(animal);
            request.setTaskType(taskType);
            request.setPriority(priority);
            request.setDueDate(dueDate);
            return request;
        }
        
        //specialist request
        if (requestType.equals("Specialist Assignment")) {
            Animal animal = (Animal) ((JComboBox) typeFields.get("Animal")).getSelectedItem();
            if (animal == null) {
                showValidationError("Select an animal.");
                return null;
            }
            Priority priority = (Priority) ((JComboBox) typeFields.get("Priority")).getSelectedItem();
            LocalDate dueDate = Validator.parseLocalDate(
                    ((JTextField) typeFields.get("Due Date")).getText());
            if (priority == null) {
                return null;
            }
            if (dueDate == null) {
                showValidationError("Due Date must use the yyyy-MM-dd format.");
                return null;
            }
            SpecialistAssignmentRequest request = new SpecialistAssignmentRequest();
            request.setAnimal(animal);
            request.setTaskDescription(message);
            request.setPriority(priority);
            request.setDueDate(dueDate);
            return request;
        }
        
        //emergency request from medical
        if (requestType.equals("Emergency Escalation")) {
            Animal animal = (Animal) ((JComboBox) typeFields.get("Animal")).getSelectedItem();
            if (animal == null) {
                showValidationError("Select an animal.");
                return null;
            }
            String summary = Validator.requiredText(
                    ((JTextField) typeFields.get("Clinical Summary")).getText());
            Priority priority = (Priority) ((JComboBox) typeFields.get("Priority")).getSelectedItem();

            if (summary == null) {
                showValidationError("Clinical Summary is required.");
                return null;
            }
            if (priority == null) {
                return null;
            }
            EmergencyEscalationRequest request = new EmergencyEscalationRequest();
            request.setAnimal(animal);
            request.setClinicalSummary(summary);
            request.setPriority(priority);
            return request;
        }
        //health request
        if (requestType.equals("Health Exam")) {
            Animal animal = (Animal) ((JComboBox) typeFields.get("Animal")).getSelectedItem();
            if (animal == null) {
                showValidationError("Select an animal.");
                return null;
            }
            String symptoms = Validator.requiredText(
                    ((JTextField) typeFields.get("Symptoms")).getText());
            Priority priority = (Priority) ((JComboBox) typeFields.get("Priority")).getSelectedItem();
            if (symptoms == null) {
                showValidationError("Symptoms are required.");
                return null;
            }
            if (priority == null) {
                return null;
            }
            HealthExamRequest request = new HealthExamRequest();
            request.setAnimal(animal);
            request.setSymptoms(symptoms);
            request.setPriority(priority);
            return request;
        }
        //emergency request
        if (requestType.equals("Emergency Medical")) {
            Animal animal = (Animal) ((JComboBox) typeFields.get("Animal")).getSelectedItem();
            if (animal == null) {
                showValidationError("Select an animal.");
                return null;
            }
            String location = Validator.requiredText(
                    ((JTextField) typeFields.get("Location")).getText());
            if (location == null) {
                showValidationError("Location is required.");
                return null;
            }
            EmergencyMedicalRequest request = new EmergencyMedicalRequest();
            request.setAnimal(animal);
            request.setIncidentDescription(message);
            request.setLocation(location);
            return request;
        }
        //request a diet
        if (requestType.equals("Diet Assignment")) {
            Animal animal = (Animal) ((JComboBox) typeFields.get("Animal")).getSelectedItem();
            if (animal == null) {
                showValidationError("Select an animal.");
                return null;
            }
            String dietPlan = Validator.requiredText(
                    ((JTextField) typeFields.get("Diet Plan")).getText());
            if (dietPlan == null) {
                showValidationError("Diet Plan is required.");
                return null;
            }
            Integer feedingsPerDay = Validator.parsePositiveInteger(
                    ((JTextField) typeFields.get("Feedings Per Day")).getText());
            if (feedingsPerDay == null) {
                showValidationError("Feedings Per Day must be a positive whole number.");
                return null;
            }
            LocalDate startDate = Validator.parseLocalDate(
                    ((JTextField) typeFields.get("Start Date")).getText());
            if (startDate == null) {
                showValidationError("Start Date must use the yyyy-MM-dd format.");
                return null;
            }
            DietAssignmentRequest request = new DietAssignmentRequest();
            request.setAnimal(animal);
            request.setDietPlan(dietPlan);
            request.setFeedingsPerDay(feedingsPerDay);
            request.setStartDate(startDate);
            return request;
        }
        //request a cleaning for janitorial
        if (requestType.equals("Exhibit Cleaning")) {
            Exhibit exhibit = (Exhibit) ((JComboBox) typeFields.get("Exhibit")).getSelectedItem();
            if (exhibit == null) {
                showValidationError("Select an exhibit.");
                return null;
            }
            String cleaningType = (String) ((JComboBox) typeFields.get("Cleaning Type")).getSelectedItem();
            Priority priority = (Priority) ((JComboBox) typeFields.get("Priority")).getSelectedItem();
            LocalDate scheduledDate = Validator.parseLocalDate(
                    ((JTextField) typeFields.get("Scheduled Date")).getText());
            if (cleaningType == null || priority == null) {
                return null;
            }
            if (scheduledDate == null) {
                showValidationError("Scheduled Date must use the yyyy-MM-dd format.");
                return null;
            }
            ExhibitCleaningRequest request = new ExhibitCleaningRequest();
            request.setExhibit(exhibit);
            request.setCleaningType(cleaningType);
            request.setPriority(priority);
            request.setScheduledDate(scheduledDate);
            return request;
        }
        //request a repair
        if (requestType.equals("Repair")) {
            Exhibit exhibit = (Exhibit) ((JComboBox) typeFields.get("Exhibit")).getSelectedItem();
            if (exhibit == null) {
                showValidationError("Select an exhibit.");
                return null;
            }
            Priority priority = (Priority) ((JComboBox) typeFields.get("Priority")).getSelectedItem();
            Double estimatedCost = Validator.parseNonNegativeDouble(
                    ((JTextField) typeFields.get("Estimated Cost")).getText());
            if (priority == null) {
                return null;
            }
            if (estimatedCost == null) {
                showValidationError("Estimated Cost must be a non-negative number.");
                return null;
            }
            RepairRequest request = new RepairRequest();
            request.setExhibit(exhibit);
            request.setIssueDescription(message);
            request.setPriority(priority);
            request.setEstimatedCost(estimatedCost);
            return request;
        }
        
        //request sanitation
        if (requestType.equals("Quarantine Sanitation")) {
            Animal animal = (Animal) ((JComboBox) typeFields.get("Animal")).getSelectedItem();
            if (animal == null) {
                showValidationError("Select an animal.");
                return null;
            }
            String area = Validator.requiredText(((JTextField) typeFields.get("Area")).getText());
            String hazardLevel = (String) ((JComboBox) typeFields.get("Hazard Level")).getSelectedItem();
            if (area == null) {
                showValidationError("Area is required.");
                return null;
            }
            if (hazardLevel == null) {
                return null;
            }
            QuarantineSanitationRequest request = new QuarantineSanitationRequest();
            request.setAnimal(animal);
            request.setArea(area);
            request.setHazardLevel(hazardLevel);
            return request;
        }

        return null;
    }

    private Organization.Type getSpeciesOrganizationType(Animal animal) {
        if (animal == null || animal.getCategory() == null) {
            return null;
        }
        if (animal.getCategory() == AnimalCategory.MAMMAL) {
            return Organization.Type.Mammal;
        }
        if (animal.getCategory() == AnimalCategory.REPTILE) {
            return Organization.Type.Reptile;
        }
        if (animal.getCategory() == AnimalCategory.BIRD) {
            return Organization.Type.Bird;
        }
        return null;
    }

    private Organization getDestinationOrganization(WorkRequest request) {

        Organization.Type destinationType = null;

        if (request instanceof AnimalCareTaskRequest) {
            destinationType = getSpeciesOrganizationType(((AnimalCareTaskRequest) request).getAnimal());
        } else if (request instanceof SpecialistAssignmentRequest) {
            destinationType = getSpeciesOrganizationType(((SpecialistAssignmentRequest) request).getAnimal());
        } else if (request instanceof DietAssignmentRequest) {
            destinationType = getSpeciesOrganizationType(((DietAssignmentRequest) request).getAnimal());
        } else if (request instanceof EmergencyEscalationRequest || request instanceof EmergencyMedicalRequest) {
            destinationType = Organization.Type.EmergencyMedical;
        } else if (request instanceof HealthExamRequest) {
            destinationType = Organization.Type.Veterinary;
        } else if (request instanceof ExhibitCleaningRequest || request instanceof QuarantineSanitationRequest) {
            destinationType = Organization.Type.Janitorial;
        } else if (request instanceof RepairRequest) {
            destinationType = Organization.Type.Maintenance;
        }

        if (destinationType == null || business == null) {
            return null;
        }

        Enterprise assignedEnterprise = findAssignedEnterprise();
        if (assignedEnterprise != null) {
            Organization organization = assignedEnterprise.getOrganizationDirectory()
                    .findOrganizationByType(destinationType);
            if (organization != null) {
                return organization;
            }
        }

        for (Network network : business.getNetworkDirectory().getNetworkList()) {
            for (Enterprise enterprise : network.getEnterpriseDirectory().getEnterpriseList()) {
              for (Organization organization : enterprise.getOrganizationDirectory().getOrganizationList()) {
                    if (organization.getType() == destinationType) {
                        return organization;
                    }
                }
            }
        }
        return null;
    }

    private Enterprise findAssignedEnterprise() {
        if (useraccount == null || business == null) {
            return null;
        }
        for (Network network : business.getNetworkDirectory().getNetworkList()) {
            Enterprise enterprise = network.getEnterpriseDirectory()
                    .findEnterprise(useraccount.getEnterpriseID());
            if (enterprise != null) {
                return enterprise;
            }
        }
        return null;
    }

    private void showValidationError(String message) {
        Validator.showValidationError(this, message, "Invalid Work Request");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitle = new javax.swing.JLabel();
        lblRequestType = new javax.swing.JLabel();
        lblRequestTypeValue = new javax.swing.JLabel();
        lblMessage = new javax.swing.JLabel();
        scrollMessage = new javax.swing.JScrollPane();
        txtMessage = new javax.swing.JTextArea();
        scrollTypeFields = new javax.swing.JScrollPane();
        typeFieldsPanel = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        btnCreate = new javax.swing.JButton();

        setBackground(new java.awt.Color(0, 153, 153));
        setPreferredSize(new java.awt.Dimension(800, 400));
        setLayout(null);

        lblTitle.setFont(new java.awt.Font("Arial", 0, 24)); // NOI18N
        lblTitle.setText("Create Work Request");
        add(lblTitle);
        lblTitle.setBounds(20, 12, 570, 30);

        lblRequestType.setText("Request Type:");
        add(lblRequestType);
        lblRequestType.setBounds(30, 52, 100, 20);
        add(lblRequestTypeValue);
        lblRequestTypeValue.setBounds(135, 52, 450, 20);

        lblMessage.setText("Message:");
        add(lblMessage);
        lblMessage.setBounds(30, 110, 100, 20);

        txtMessage.setLineWrap(true);
        txtMessage.setWrapStyleWord(true);
        scrollMessage.setViewportView(txtMessage);

        add(scrollMessage);
        scrollMessage.setBounds(120, 100, 450, 45);

        typeFieldsPanel.setLayout(new java.awt.GridBagLayout());
        scrollTypeFields.setViewportView(typeFieldsPanel);

        add(scrollTypeFields);
        scrollTypeFields.setBounds(70, 160, 680, 180);

        btnBack.setText("<< Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        add(btnBack);
        btnBack.setBounds(240, 360, 110, 25);

        btnCreate.setText("Create Request");
        btnCreate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateActionPerformed(evt);
            }
        });
        add(btnCreate);
        btnCreate.setBounds(410, 360, 135, 25);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        ((java.awt.CardLayout) CardSequencePanel.getLayout()).show(CardSequencePanel, "WorkRequestMainScreen");
    }//GEN-LAST:event_btnBackActionPerformed

    private void btnCreateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateActionPerformed

        String message = Validator.requiredText(txtMessage.getText());
        if (message == null) {
            showValidationError("Enter a message describing the request.");
            return;
        }

        WorkRequest request = createTypedRequest(message);
        if (request == null) {
            return;
        }
        
        if (request instanceof SpecialistAssignmentRequest) {
            SpecialistAssignmentRequest assignment = (SpecialistAssignmentRequest) request;
            
            request.setMessage("SpecialistAssignment - " + assignment.getAnimal().getName());
        }else{
            request.setMessage(message);
            
        }        
        request.setSender(useraccount);
        request.setStatus(RequestStatus.PENDING);
        request.setRequestDate(new Date());

        Organization destinationOrganization = getDestinationOrganization(request);       
        if (destinationOrganization == null) {
            showValidationError("No destination organization is available for this request.");
            return;
        }

        if (!useraccount.getWorkQueue().addWorkRequest(request)) {
            showValidationError("The request could not be added.");
            return;
        }
        if (!destinationOrganization.getWorkQueue().addWorkRequest(request)) {
            useraccount.getWorkQueue().removeWorkRequest(request.getRequestId());
            showValidationError("The request could not be added.");
            return;
        }

        JOptionPane.showMessageDialog(this, "Work Request Created.","Request Created", JOptionPane.INFORMATION_MESSAGE);
        ((java.awt.CardLayout) CardSequencePanel.getLayout()).show(CardSequencePanel, "WorkRequestMainScreen");
    }//GEN-LAST:event_btnCreateActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnCreate;
    private javax.swing.JLabel lblMessage;
    private javax.swing.JLabel lblRequestType;
    private javax.swing.JLabel lblRequestTypeValue;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JScrollPane scrollMessage;
    private javax.swing.JScrollPane scrollTypeFields;
    private javax.swing.JTextArea txtMessage;
    private javax.swing.JPanel typeFieldsPanel;
    // End of variables declaration//GEN-END:variables
}
