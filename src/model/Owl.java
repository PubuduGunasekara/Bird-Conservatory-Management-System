package model;

import java.util.List;

/**
 * Represents an owl.
 *
 * Characteristic:
 * "facial disks that frame the eyes and bill"
 */
public class Owl extends Bird {

    public Owl(String type,
               boolean isExtinct,
               List<FoodType> preferredFood) {

        super(type,
                "facial disks that frame the eyes and bill",
                isExtinct,
                2,
                preferredFood);
    }
}