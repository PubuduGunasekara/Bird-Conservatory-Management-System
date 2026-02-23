package model;

import java.util.List;

/**
 * Represents shorebirds.
 *
 * Characteristic:
 * "lives near wetlands, freshwater, saltwater shores, or ocean"
 */
public class Shorebird extends WaterBird {

    public Shorebird(String type,
                     boolean isExtinct,
                     List<FoodType> preferredFood,
                     WaterBody bodyOfWater) {

        super(type,
                "lives near wetlands, freshwater, saltwater shores, or ocean",
                isExtinct,
                preferredFood,
                bodyOfWater);
    }
}