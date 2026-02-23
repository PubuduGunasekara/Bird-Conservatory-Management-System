package model;

import java.util.List;

/**
 * Represents a general bird in the conservatory.
 *
 * This class encapsulates common properties shared by
 * all bird classifications described in the assignment.
 *
 * It follows the UML diagram exactly.
 */
public abstract class Bird {

    private String type;
    private String characteristic;
    private boolean isExtinct;
    private int numberOfWings;
    private List<FoodType> preferredFood;

    /**
     * Constructs a Bird object.
     *
     * @param type name of bird (e.g., duck, hawk)
     * @param characteristic defining characteristic of classification
     * @param isExtinct true if extinct
     * @param numberOfWings number of wings
     * @param preferredFood list of 2-4 food items
     * @throws IllegalArgumentException if food list not 2-4 items
     */
    public Bird(String type,
                String characteristic,
                boolean isExtinct,
                int numberOfWings,
                List<FoodType> preferredFood) {

        if (preferredFood == null ||
                preferredFood.size() < 2 ||
                preferredFood.size() > 4) {
            throw new IllegalArgumentException(
                    "Preferred food must contain between 2 and 4 items.");
        }

        this.type = type;
        this.characteristic = characteristic;
        this.isExtinct = isExtinct;
        this.numberOfWings = numberOfWings;
        this.preferredFood = preferredFood;
    }

    public String getType() {
        return type;
    }

    public String getCharacteristic() {
        return characteristic;
    }

    public boolean isExtinct() {
        return isExtinct;
    }

    public int getNumberOfWings() {
        return numberOfWings;
    }

    public List<FoodType> getPreferredFood() {
        return preferredFood;
    }

    /**
     * Returns full description of bird.
     */
    public String getDescription() {
        return type + " - " + characteristic;
    }
}