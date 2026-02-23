package model;

import java.util.List;

/**
 * Represents birds that live near water.
 *
 * This class extends Bird and adds a body of water.
 */
public class WaterBird extends Bird {

    private WaterBody bodyOfWater;

    public WaterBird(String type,
                     String characteristic,
                     boolean isExtinct,
                     List<FoodType> preferredFood,
                     WaterBody bodyOfWater) {

        super(type, characteristic, isExtinct, 2, preferredFood);
        this.bodyOfWater = bodyOfWater;
    }

    public WaterBody getBodyOfWater() {
        return bodyOfWater;
    }
}