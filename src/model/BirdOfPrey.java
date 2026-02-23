package model;

import java.util.List;

/**
 * Represents birds of prey.
 *
 * Characteristic:
 * "sharp, hooked beaks with visible nostrils"
 */
public class BirdOfPrey extends Bird {

    public BirdOfPrey(String type,
                      boolean isExtinct,
                      List<FoodType> preferredFood) {

        super(type,
                "sharp, hooked beaks with visible nostrils",
                isExtinct,
                2,
                preferredFood);
    }
}