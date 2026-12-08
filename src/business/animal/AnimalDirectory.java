package business.animal;

import java.time.LocalDate;
import java.util.ArrayList;

public class AnimalDirectory {

    private final ArrayList<Animal> animalList = new ArrayList<>();

    public ArrayList<Animal> getAnimalList() {
        return animalList;
    }

    // Create (register an animal to an exhibit)
    public Animal createAnimal(String name, String species, AnimalCategory category, LocalDate dateOfBirth,
            double weightKg, Exhibit exhibit, String originCountry) {
        if (name == null || name.trim().isEmpty() || species == null || species.trim().isEmpty()
                || category == null || weightKg <= 0) {
            return null;
        }
        Animal animal = new Animal(name.trim(), species.trim(), category, dateOfBirth,
                weightKg, exhibit, originCountry);
        animalList.add(animal);
        return animal;
    }

    // Read
    public Animal findAnimal(int animalId) {
        for (Animal a : animalList) {
            if (a.getAnimalId() == animalId) {
                return a;
            }
        }
        return null;
    }

    public ArrayList<Animal> findByCategory(AnimalCategory category) {
        ArrayList<Animal> result = new ArrayList<>();
        for (Animal a : animalList) {
            if (a.getCategory() == category) {
                result.add(a);
            }
        }
        return result;
    }

    public ArrayList<Animal> findByExhibit(Exhibit exhibit) {
        ArrayList<Animal> result = new ArrayList<>();
        for (Animal a : animalList) {
            if (a.getExhibit() == exhibit) {
                result.add(a);
            }
        }
        return result;
    }

    // Delete (update = setters on Animal)
    public boolean deleteAnimal(int animalId) {
        Animal a = findAnimal(animalId);
        return a != null && animalList.remove(a);
    }
}
