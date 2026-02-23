package model;

import org.junit.Test;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Tests water bird subclasses.
 */
public class WaterBirdTest {

    @Test
    public void testCreateWaterfowl() {

        Waterfowl duck = new Waterfowl(
                "Duck",
                false,
                Arrays.asList(FoodType.FISH, FoodType.VEGETATION),
                WaterBody.FRESHWATER
        );

        assertEquals("lives near fresh or saltwater sources",
                duck.getCharacteristic());

        assertEquals(WaterBody.FRESHWATER,
                duck.getBodyOfWater());
    }

    @Test
    public void testCreateShorebird() {

        List<FoodType> food =
                Arrays.asList(FoodType.FISH,
                        FoodType.AQUATIC_INVERTEBRATES);

        Shorebird puffin =
                new Shorebird("horned puffin",
                        false,
                        food,
                        WaterBody.OCEAN);

        assertEquals("horned puffin", puffin.getType());
        assertEquals("lives near wetlands, freshwater, saltwater shores, or ocean",
                puffin.getCharacteristic());
        assertEquals(WaterBody.OCEAN, puffin.getBodyOfWater());
        assertEquals(food, puffin.getPreferredFood());
    }
}