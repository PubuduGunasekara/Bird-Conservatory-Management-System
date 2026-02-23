package model;

import java.util.List;

/**
 * Represents a parrot.
 *
 * Additional attributes:
 * - vocabulary size
 * - favorite saying
 */
public class Parrot extends Bird {

    private int vocabularySize;
    private String favoriteSaying;

    public Parrot(String type,
                  boolean isExtinct,
                  List<FoodType> preferredFood,
                  int vocabularySize,
                  String favoriteSaying) {

        super(type,
                "short, curved beak, intelligence, ability to mimic",
                isExtinct,
                2,
                preferredFood);

        this.vocabularySize = vocabularySize;
        this.favoriteSaying = favoriteSaying;
    }

    public int getVocabularySize() {
        return vocabularySize;
    }

    public String getFavoriteSaying() {
        return favoriteSaying;
    }
}