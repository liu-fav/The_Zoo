package business.animal;

public enum AnimalCategory {
    MAMMAL("Mammal"),
    REPTILE("Reptile"),
    BIRD("Bird");

    private final String value;

    AnimalCategory(String value) {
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
