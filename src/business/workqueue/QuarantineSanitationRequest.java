package business.workqueue;

import business.animal.Animal;
import java.time.LocalDate;

/**
 * Veterinarian -> Janitorial Staff: disinfect a quarantine area after an infectious case.
 * Scope: CROSS-ENTERPRISE (Veterinary Care -> Zoo Maintenance)
 */
public class QuarantineSanitationRequest extends WorkRequest {

    private Animal animal;
    private String area;
    private String hazardLevel;
    private LocalDate completedOn;

    public QuarantineSanitationRequest() {
        super();
    }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }

    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }

    public String getHazardLevel() { return hazardLevel; }
    public void setHazardLevel(String hazardLevel) { this.hazardLevel = hazardLevel; }

    public LocalDate getCompletedOn() { return completedOn; }
    public void setCompletedOn(LocalDate completedOn) { this.completedOn = completedOn; }
}
