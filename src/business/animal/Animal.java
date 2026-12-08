package business.animal;

import java.time.LocalDate;
import java.time.Period;

public class Animal {

    private final int animalId;
    private static int counter = 1;

    private String name;
    private String species;
    private AnimalCategory category;
    private LocalDate dateOfBirth;
    private double weightKg;
    private Exhibit exhibit;
    private String originCountry;
    private HealthStatus healthStatus;

    public Animal(String name, String species, AnimalCategory category, LocalDate dateOfBirth,
            double weightKg, Exhibit exhibit, String originCountry) {
        this.animalId = counter++;
        this.name = name;
        this.species = species;
        this.category = category;
        this.dateOfBirth = dateOfBirth;
        this.weightKg = weightKg;
        this.exhibit = exhibit;
        this.originCountry = originCountry;
        this.healthStatus = HealthStatus.HEALTHY;
    }

    public int getAnimalId() { return animalId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecies() { return species; }
    public void setSpecies(String species) { this.species = species; }
    public AnimalCategory getCategory() { return category; }
    public void setCategory(AnimalCategory category) { this.category = category; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public double getWeightKg() { return weightKg; }
    public void setWeightKg(double weightKg) { this.weightKg = weightKg; }
    public Exhibit getExhibit() { return exhibit; }
    public void setExhibit(Exhibit exhibit) { this.exhibit = exhibit; }
    public String getOriginCountry() { return originCountry; }
    public void setOriginCountry(String originCountry) { this.originCountry = originCountry; }
    public HealthStatus getHealthStatus() { return healthStatus; }
    public void setHealthStatus(HealthStatus healthStatus) { this.healthStatus = healthStatus; }

    public int getAgeYears() {
        return dateOfBirth == null ? 0 : Period.between(dateOfBirth, LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return name + " (" + species + ")";
    }
}
