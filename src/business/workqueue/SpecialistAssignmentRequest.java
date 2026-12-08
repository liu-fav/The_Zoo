package business.workqueue;

import business.animal.Animal;
import java.time.LocalDate;

/**
 * Head Zoo Keeper (enterprise level) -> Specialist: routes a task to the correct species organization.
 * Scope: CROSS-ORGANIZATION (enterprise -> Mammal / Reptile / Bird org)
 */
public class SpecialistAssignmentRequest extends WorkRequest {

    private Animal animal;
    private String taskDescription;
    private Priority priority;
    private LocalDate dueDate;

    public SpecialistAssignmentRequest() {
        super();
    }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }

    public String getTaskDescription() { return taskDescription; }
    public void setTaskDescription(String taskDescription) { this.taskDescription = taskDescription; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}
