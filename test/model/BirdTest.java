package model;

import org.junit.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests general Bird functionality.
 */
public class BirdTest {

    @Test
    public void testCreateBirdOfPrey() {

        Bird bird = new BirdOfPrey(
                "Hawk",
                false,
                Arrays.asList(FoodType.INSECTS, FoodType.SMALL_MAMMALS)
        );

        assertEquals("sharp, hooked beaks with visible nostrils",
                bird.getCharacteristic());

        assertEquals(2, bird.getNumberOfWings());
    }

    @Test
    public void testCreateOwl() {
        List<FoodType> food =
                Arrays.asList(FoodType.SMALL_MAMMALS, FoodType.INSECTS);

        Owl owl =
                new Owl("barn owl", false, food);

        assertEquals("barn owl", owl.getType());
        assertEquals("facial disks that frame the eyes and bill",
                owl.getCharacteristic());
        assertFalse(owl.isExtinct());
        assertEquals(2, owl.getNumberOfWings());
        assertEquals(food, owl.getPreferredFood());
    }

    @Test
    public void testCreatePigeon() {
        List<FoodType> food =
                Arrays.asList(FoodType.SEEDS,
                        FoodType.NUTS,
                        FoodType.BERRIES);

        Pigeon pigeon =
                new Pigeon("passenger pigeon", true, food);

        assertEquals("passenger pigeon", pigeon.getType());
        assertEquals("feeds young bird milk similar to mammal milk",
                pigeon.getCharacteristic());
        assertTrue(pigeon.isExtinct());
        assertEquals(2, pigeon.getNumberOfWings());
        assertEquals(food, pigeon.getPreferredFood());
    }

    @Test
    public void testCreateFlightlessBird() {
        List<FoodType> food =
                Arrays.asList(FoodType.INSECTS,
                        FoodType.LARVAE,
                        FoodType.BERRIES);

        FlightlessBird kiwi =
                new FlightlessBird("kiwi", false, food);

        assertEquals("kiwi", kiwi.getType());
        assertEquals("lives on the ground",
                kiwi.getCharacteristic());
        assertEquals(0, kiwi.getNumberOfWings());
        assertFalse(kiwi.isExtinct());
        assertEquals(food, kiwi.getPreferredFood());
    }

    @Test
    public void testCreateExtinctFlightlessBird() {
        List<FoodType> food =
                Arrays.asList(FoodType.VEGETATION,
                        FoodType.BUDS);

        FlightlessBird moa =
                new FlightlessBird("moa", true, food);

        assertEquals("moa", moa.getType());
        assertEquals("lives on the ground",
                moa.getCharacteristic());
        assertTrue(moa.isExtinct());
        assertEquals(0, moa.getNumberOfWings());
        assertEquals(food, moa.getPreferredFood());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPreferredFoodTooFew() {

        new BirdOfPrey(
                "Eagle",
                false,
                Arrays.asList(FoodType.FISH)
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void testPreferredFoodTooMany() {

        new BirdOfPrey(
                "Eagle",
                false,
                Arrays.asList(
                        FoodType.FISH,
                        FoodType.BERRIES,
                        FoodType.SEEDS,
                        FoodType.INSECTS,
                        FoodType.NUTS)
        );
    }

    @Test
    public void testPolymorphism() {
        Bird b1 =
                new BirdOfPrey("eagle", false,
                        Arrays.asList(FoodType.FISH,
                                FoodType.SMALL_MAMMALS));

        Bird b2 =
                new FlightlessBird("emu", false,
                        Arrays.asList(FoodType.VEGETATION,
                                FoodType.INSECTS));

        assertEquals("eagle", b1.getType());
        assertEquals("emu", b2.getType());
        assertFalse(b1.isExtinct());
        assertFalse(b2.isExtinct());
    }
}