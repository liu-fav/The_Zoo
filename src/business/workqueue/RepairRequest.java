package business.workqueue;

import business.animal.Exhibit;

/**
 * Keeper / Specialist -> Maintenance Worker: repair an exhibit or equipment.
 * Scope: CROSS-ENTERPRISE (Animal Management -> Zoo Maintenance)
 */
public class RepairRequest extends WorkRequest {

    private Exhibit exhibit;
    private String issueDescription;
    private Priority priority;
    private double estimatedCost;
    private String repairNotes;

    public RepairRequest() {
        super();
    }

    public Exhibit getExhibit() { return exhibit; }
    public void setExhibit(Exhibit exhibit) { this.exhibit = exhibit; }

    public String getIssueDescription() { return issueDescription; }
    public void setIssueDescription(String issueDescription) { this.issueDescription = issueDescription; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public double getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(double estimatedCost) { this.estimatedCost = estimatedCost; }

    public String getRepairNotes() { return repairNotes; }
    public void setRepairNotes(String repairNotes) { this.repairNotes = repairNotes; }
}
