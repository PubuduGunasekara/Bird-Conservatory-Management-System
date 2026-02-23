package model;

import java.util.List;

/**
 * Represents waterfowl.
 *
 * Characteristic:
 * "lives near fresh or saltwater sources"
 */
public class Waterfowl extends WaterBird {

    public Waterfowl(String type,
                     boolean isExtinct,
                     List<FoodType> preferredFood,
                     WaterBody bodyOfWater) {

        super(type,
                "lives near fresh or saltwater sources",
                isExtinct,
                preferredFood,
                bodyOfWater);
    }
}