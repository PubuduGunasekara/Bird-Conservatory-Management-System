package model;

import org.junit.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests Parrot-specific functionality.
 */
public class ParrotTest {

    @Test
    public void testCreateParrot() {

        Parrot parrot = new Parrot(
                "Gray Parrot",
                false,
                Arrays.asList(FoodType.SEEDS, FoodType.FRUIT),
                50,
                "Hello!"
        );

        assertEquals(50, parrot.getVocabularySize());
        assertEquals("Hello!", parrot.getFavoriteSaying());

        assertEquals("short, curved beak, intelligence, ability to mimic",
                parrot.getCharacteristic());
    }

    @Test
    public void testPreferredFoodMaximum() {
        List<FoodType> food = Arrays.asList(
                FoodType.VEGETATION,
                FoodType.SEEDS,
                FoodType.INSECTS,
                FoodType.BUDS
        );

        Parrot parrot = new Parrot(
                "macaw",
                false,
                food,
                50,
                "Hello!"
        );

        assertEquals(food, parrot.getPreferredFood());
    }

}