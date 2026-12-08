package business.workqueue;

import business.animal.Exhibit;
import java.time.LocalDate;

/**
 * Keeper -> Janitorial Staff: clean an exhibit.
 * Scope: CROSS-ENTERPRISE (Animal Management -> Zoo Maintenance)
 */
public class ExhibitCleaningRequest extends WorkRequest {

    private Exhibit exhibit;
    private String cleaningType;
    private Priority priority;
    private LocalDate scheduledDate;

    public ExhibitCleaningRequest() {
        super();
    }

    public Exhibit getExhibit() { return exhibit; }
    public void setExhibit(Exhibit exhibit) { this.exhibit = exhibit; }

    public String getCleaningType() { return cleaningType; }
    public void setCleaningType(String cleaningType) { this.cleaningType = cleaningType; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public LocalDate getScheduledDate() { return scheduledDate; }
    public void setScheduledDate(LocalDate scheduledDate) { this.scheduledDate = scheduledDate; }
}
