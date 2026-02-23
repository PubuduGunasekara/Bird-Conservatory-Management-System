package model;

import java.util.List;

/**
 * Represents pigeons (doves).
 *
 * Characteristic:
 * "feeds young bird milk similar to mammal milk"
 */
public class Pigeon extends Bird {

    public Pigeon(String type,
                  boolean isExtinct,
                  List<FoodType> preferredFood) {

        super(type,
                "feeds young bird milk similar to mammal milk",
                isExtinct,
                2,
                preferredFood);
    }
}