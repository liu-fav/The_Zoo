package business.workqueue;

import business.animal.Animal;
import java.time.LocalDate;

/**
 * Veterinarian -> Keeper: a diet plan the keeper must follow when feeding.
 * Scope: CROSS-ENTERPRISE (Veterinary Care -> Animal Management)
 */
public class DietAssignmentRequest extends WorkRequest {

    private Animal animal;
    private String dietPlan;
    private int feedingsPerDay;
    private LocalDate startDate;
    private String keeperFeedback;

    public DietAssignmentRequest() {
        super();
    }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }

    public String getDietPlan() { return dietPlan; }
    public void setDietPlan(String dietPlan) { this.dietPlan = dietPlan; }

    public int getFeedingsPerDay() { return feedingsPerDay; }
    public void setFeedingsPerDay(int feedingsPerDay) { this.feedingsPerDay = feedingsPerDay; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public String getKeeperFeedback() { return keeperFeedback; }
    public void setKeeperFeedback(String keeperFeedback) { this.keeperFeedback = keeperFeedback; }
}
