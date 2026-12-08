package business.animal;

public enum HealthStatus {
    HEALTHY("Healthy"),
    UNDER_OBSERVATION("Under Observation"),
    IN_TREATMENT("In Treatment"),
    QUARANTINED("Quarantined"),
    CRITICAL("Critical");

    private final String value;

    HealthStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
