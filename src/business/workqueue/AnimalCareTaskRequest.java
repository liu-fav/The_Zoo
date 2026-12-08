package business.workqueue;

import business.animal.Animal;
import java.time.LocalDate;

/**
 * Specialist -> Keeper (same species organization): feeding, transport or exhibit task.
 * Scope: WITHIN ORGANIZATION
 */
public class AnimalCareTaskRequest extends WorkRequest {

    private Animal animal;
    private String taskType;
    private String taskDescription;
    private Priority priority;
    private LocalDate dueDate;
    private String completionNotes;

    public AnimalCareTaskRequest() {
        super();
    }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }

    public String getTaskType() { return taskType; }
    public void setTaskType(String taskType) { this.taskType = taskType; }

    public String getTaskDescription() { return taskDescription; }
    public void setTaskDescription(String taskDescription) { this.taskDescription = taskDescription; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public String getCompletionNotes() { return completionNotes; }
    public void setCompletionNotes(String completionNotes) { this.completionNotes = completionNotes; }
}
