package management;

import model.*;
import org.junit.Test;

import java.util.Arrays;
import java.util.Map;

import static org.junit.Assert.*;

/**
 * Tests Conservatory functionality.
 */
public class ConservatoryTest {

    @Test
    public void testRescueBird() {

        Conservatory conservatory = new Conservatory();

        Bird hawk = new BirdOfPrey(
                "Hawk",
                false,
                Arrays.asList(FoodType.INSECTS, FoodType.SMALL_MAMMALS)
        );

        assertTrue(conservatory.rescueBird(hawk));
    }

    @Test
    public void testCalculateFood() {

        Conservatory conservatory = new Conservatory();

        Bird hawk = new BirdOfPrey(
                "Hawk",
                false,
                Arrays.asList(FoodType.INSECTS, FoodType.SMALL_MAMMALS)
        );

        conservatory.rescueBird(hawk);

        Map<FoodType, Integer> food = conservatory.calculateFood();

        assertEquals(Integer.valueOf(1), food.get(FoodType.INSECTS));
    }
}