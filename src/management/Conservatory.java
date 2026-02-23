package management;

import model.Bird;
import model.FoodType;

import java.util.*;

/**
 * Represents the conservatory containing up to 20 aviaries.
 *
 * Responsible for:
 * - Rescuing birds
 * - Assigning birds
 * - Calculating food requirements
 * - Producing index and map views
 */
public class Conservatory {

    private List<Aviary> aviaries;

    /**
     * Constructs a conservatory with 20 aviaries.
     */
    public Conservatory() {

        aviaries = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            aviaries.add(new Aviary(i));
        }
    }

    /**
     * Returns all aviaries in the conservatory.
     *
     * Intended for use when iterating aviaries to display signs or
     * perform operations on individual aviary objects.
     *
     * @return the full list of 20 aviaries
     */
    public List<Aviary> getAviaries() {
        return aviaries;
    }

    /**
     * Attempts to assign a bird to the first compatible aviary.
     *
     * @param bird bird to assign
     * @return true if assigned
     */
    public boolean rescueBird(Bird bird) {

        for (Aviary aviary : aviaries) {
            if (aviary.addBird(bird)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates total food quantities required.
     *
     * @return map of food type and count
     */
    public Map<FoodType, Integer> calculateFood() {

        Map<FoodType, Integer> foodMap = new HashMap<>();

        for (Aviary aviary : aviaries) {
            for (Bird bird : aviary.getBirds()) {
                for (FoodType food : bird.getPreferredFood()) {
                    foodMap.put(food,
                            foodMap.getOrDefault(food, 0) + 1);
                }
            }
        }

        return foodMap;
    }

    /**
     * Returns index of all birds in alphabetical order.
     */
    public String printIndex() {

        List<String> list = new ArrayList<>();

        for (Aviary aviary : aviaries) {
            for (Bird bird : aviary.getBirds()) {
                list.add(bird.getType() +
                        " - Aviary " + aviary.getId());
            }
        }

        Collections.sort(list);
        return String.join("\n", list);
    }

    /**
     * Looks up which aviary a bird is housed in by matching its type name.
     *
     * Searches all aviaries for a bird whose type (as returned by
     * {@code getType()}) matches the given name, case-insensitively.
     *
     * @param birdType the type name of the bird to search for
     *                 (e.g., "Mallard Duck")
     * @return a string stating which aviary the bird is in, or a message
     *         indicating the bird was not found in any aviary
     */
    public String lookupBird(String birdType) {

        for (Aviary aviary : aviaries) {
            for (Bird bird : aviary.getBirds()) {
                if (bird.getType().equalsIgnoreCase(birdType)) {
                    return birdType + " is in Aviary " + aviary.getId() + ".";
                }
            }
        }

        return birdType + " was not found in any aviary.";
    }

    /**
     * Returns a map of all occupied aviaries and the birds they house,
     * listed by aviary location number.
     *
     * @return a formatted multi-line string listing each occupied aviary
     *         and its birds; empty string if no birds have been rescued
     */
    public String printMap() {

        StringBuilder sb = new StringBuilder();

        for (Aviary aviary : aviaries) {
            if (!aviary.getBirds().isEmpty()) {
                sb.append("Aviary ").append(aviary.getId()).append(": ");

                List<String> names = new ArrayList<>();
                for (Bird bird : aviary.getBirds()) {
                    names.add(bird.getType());
                }
                sb.append(String.join(", ", names));
                sb.append("\n");
            }
        }

        return sb.toString();
    }
}