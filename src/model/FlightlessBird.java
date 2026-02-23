package model;

import java.util.List;

/**
 * Represents flightless birds.
 *
 * Characteristic:
 * "lives on the ground"
 */
public class FlightlessBird extends Bird {

    public FlightlessBird(String type,
                          boolean isExtinct,
                          List<FoodType> preferredFood) {

        super(type,
                "lives on the ground",
                isExtinct,
                0,
                preferredFood);
    }
}