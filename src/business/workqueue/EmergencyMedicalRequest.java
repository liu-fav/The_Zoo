package business.workqueue;

import business.animal.Animal;

/**
 * Keeper -> Emergency Medical Staff: urgent injury or illness.
 * Scope: CROSS-ENTERPRISE (Animal Management -> Veterinary Care)
 */
public class EmergencyMedicalRequest extends WorkRequest {

    private Animal animal;
    private String incidentDescription;
    private String location;
    private String responseNotes;

    public EmergencyMedicalRequest() {
        super();
    }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }

    public String getIncidentDescription() { return incidentDescription; }
    public void setIncidentDescription(String incidentDescription) { this.incidentDescription = incidentDescription; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getResponseNotes() { return responseNotes; }
    public void setResponseNotes(String responseNotes) { this.responseNotes = responseNotes; }
}
