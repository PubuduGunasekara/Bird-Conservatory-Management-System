package management;

import model.*;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

/**
 * Tests aviary rules.
 */
public class AviaryTest {

    @Test
    public void testAddBird() {

        Aviary aviary = new Aviary(1);

        Bird hawk = new BirdOfPrey(
                "Hawk",
                false,
                Arrays.asList(FoodType.INSECTS, FoodType.SMALL_MAMMALS)
        );

        assertTrue(aviary.addBird(hawk));
    }

    @Test
    public void testRejectExtinctBird() {

        Aviary aviary = new Aviary(1);

        Bird extinct = new FlightlessBird(
                "Moa",
                true,
                Arrays.asList(FoodType.BERRIES, FoodType.SEEDS)
        );

        assertFalse(aviary.addBird(extinct));
    }
}