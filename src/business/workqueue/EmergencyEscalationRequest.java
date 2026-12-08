package business.workqueue;

import business.animal.Animal;

/**
 * Veterinarian -> Emergency Medical Staff: escalate a case the vet cannot handle alone.
 * Scope: CROSS-ORGANIZATION (Veterinary Staff -> Emergency Medical)
 */
public class EmergencyEscalationRequest extends WorkRequest {

    private Animal animal;
    private String clinicalSummary;
    private Priority priority;
    private String outcome;

    public EmergencyEscalationRequest() {
        super();
    }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }

    public String getClinicalSummary() { return clinicalSummary; }
    public void setClinicalSummary(String clinicalSummary) { this.clinicalSummary = clinicalSummary; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getOutcome() { return outcome; }
    public void setOutcome(String outcome) { this.outcome = outcome; }
}
