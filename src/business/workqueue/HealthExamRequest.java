package business.workqueue;

import business.animal.Animal;

/**
 * Keeper -> Veterinarian: routine or symptom-based health exam.
 * Scope: CROSS-ENTERPRISE (Animal Management -> Veterinary Care)
 */
public class HealthExamRequest extends WorkRequest {

    private Animal animal;
    private String symptoms;
    private Priority priority;
    private String diagnosis;
    private String treatmentPlan;

    public HealthExamRequest() {
        super();
    }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }

    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getTreatmentPlan() { return treatmentPlan; }
    public void setTreatmentPlan(String treatmentPlan) { this.treatmentPlan = treatmentPlan; }
}
