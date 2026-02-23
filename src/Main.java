import management.Aviary;
import management.Conservatory;
import model.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * Entry point for the Bird Conservatory application.
 *
 * Demonstrates the complete conservatory system: rescuing birds of every
 * classification, enforcing aviary assignment rules, printing individual
 * aviary signs via printSign(), a conservatory map, an alphabetical index,
 * a food supply report, and guest bird lookups via lookupBird().
 *
 * Run this class to produce a runnable JAR file.
 */
public class Main {

    public static void main(String[] args) {

        printBanner("Welcome to the Bird Conservatory System");

        Conservatory conservatory = new Conservatory();

        // ── Birds of Prey ────────────────────────────────────────────────────
        BirdOfPrey hawk = new BirdOfPrey(
                "Red-tailed Hawk",
                false,
                Arrays.asList(FoodType.SMALL_MAMMALS, FoodType.OTHER_BIRDS,
                        FoodType.INSECTS, FoodType.FISH));

        BirdOfPrey eagle = new BirdOfPrey(
                "Bald Eagle",
                false,
                Arrays.asList(FoodType.FISH, FoodType.SMALL_MAMMALS,
                        FoodType.OTHER_BIRDS));

        BirdOfPrey osprey = new BirdOfPrey(
                "Osprey",
                false,
                Arrays.asList(FoodType.FISH, FoodType.SMALL_MAMMALS));

        // ── Owls ─────────────────────────────────────────────────────────────
        Owl barnOwl = new Owl(
                "Barn Owl",
                false,
                Arrays.asList(FoodType.SMALL_MAMMALS, FoodType.INSECTS));

        Owl greatHornedOwl = new Owl(
                "Great Horned Owl",
                false,
                Arrays.asList(FoodType.SMALL_MAMMALS, FoodType.OTHER_BIRDS,
                        FoodType.INSECTS));

        // ── Parrots ──────────────────────────────────────────────────────────
        Parrot grayParrot = new Parrot(
                "Gray Parrot",
                false,
                Arrays.asList(FoodType.SEEDS, FoodType.NUTS,
                        FoodType.FRUIT, FoodType.BERRIES),
                95,
                "Polly wants a cracker!");

        Parrot roseRingedParakeet = new Parrot(
                "Rose-ringed Parakeet",
                false,
                Arrays.asList(FoodType.SEEDS, FoodType.FRUIT, FoodType.BUDS),
                40,
                "Hello, beautiful!");

        Parrot cockatoo = new Parrot(
                "Sulfur-crested Cockatoo",
                false,
                Arrays.asList(FoodType.SEEDS, FoodType.NUTS, FoodType.VEGETATION),
                75,
                "Cockatoo wants a dance!");

        // ── Pigeons / Doves ──────────────────────────────────────────────────
        Pigeon mourningDove = new Pigeon(
                "Mourning Dove",
                false,
                Arrays.asList(FoodType.SEEDS, FoodType.BERRIES));

        Pigeon passengerPigeon = new Pigeon(
                "Passenger Pigeon",
                true,   // extinct — must be rejected from all aviaries
                Arrays.asList(FoodType.SEEDS, FoodType.BERRIES, FoodType.NUTS));

        Pigeon rockPigeon = new Pigeon(
                "Rock Pigeon",
                false,
                Arrays.asList(FoodType.SEEDS, FoodType.VEGETATION,
                        FoodType.INSECTS));

        // ── Shorebirds ───────────────────────────────────────────────────────
        Shorebird hornedPuffin = new Shorebird(
                "Horned Puffin",
                false,
                Arrays.asList(FoodType.FISH, FoodType.AQUATIC_INVERTEBRATES),
                WaterBody.OCEAN);

        Shorebird africanJacana = new Shorebird(
                "African Jacana",
                false,
                Arrays.asList(FoodType.INSECTS, FoodType.AQUATIC_INVERTEBRATES,
                        FoodType.FISH),
                WaterBody.FRESHWATER);

        Shorebird greatAuk = new Shorebird(
                "Great Auk",
                true,   // extinct — must be rejected from all aviaries
                Arrays.asList(FoodType.FISH, FoodType.AQUATIC_INVERTEBRATES),
                WaterBody.OCEAN);

        // ── Waterfowl ────────────────────────────────────────────────────────
        Waterfowl mallardDuck = new Waterfowl(
                "Mallard Duck",
                false,
                Arrays.asList(FoodType.SEEDS, FoodType.VEGETATION,
                        FoodType.AQUATIC_INVERTEBRATES, FoodType.INSECTS),
                WaterBody.FRESHWATER);

        Waterfowl trumpeterSwan = new Waterfowl(
                "Trumpeter Swan",
                false,
                Arrays.asList(FoodType.VEGETATION, FoodType.AQUATIC_INVERTEBRATES,
                        FoodType.SEEDS),
                WaterBody.FRESHWATER);

        Waterfowl canadaGoose = new Waterfowl(
                "Canada Goose",
                false,
                Arrays.asList(FoodType.VEGETATION, FoodType.SEEDS, FoodType.INSECTS),
                WaterBody.FRESHWATER);

        // ── Flightless Birds ─────────────────────────────────────────────────
        FlightlessBird emu = new FlightlessBird(
                "Emu",
                false,
                Arrays.asList(FoodType.VEGETATION, FoodType.INSECTS,
                        FoodType.SEEDS, FoodType.FRUIT));

        FlightlessBird kiwi = new FlightlessBird(
                "Kiwi",
                false,
                Arrays.asList(FoodType.INSECTS, FoodType.LARVAE,
                        FoodType.FRUIT));

        FlightlessBird moa = new FlightlessBird(
                "Moa",
                true,   // extinct — must be rejected from all aviaries
                Arrays.asList(FoodType.VEGETATION, FoodType.FRUIT, FoodType.SEEDS));

        // ── Rescue all birds ─────────────────────────────────────────────────
        printBanner("Rescuing Birds into the Conservatory");

        List<Bird> allBirds = Arrays.asList(
                hawk, eagle, osprey,
                barnOwl, greatHornedOwl,
                grayParrot, roseRingedParakeet, cockatoo,
                mourningDove, passengerPigeon, rockPigeon,
                hornedPuffin, africanJacana, greatAuk,
                mallardDuck, trumpeterSwan, canadaGoose,
                emu, kiwi, moa
        );

        for (Bird bird : allBirds) {
            boolean rescued = conservatory.rescueBird(bird);
            System.out.printf("  %-30s | extinct=%-5b | rescued=%s%n",
                    bird.getType(),
                    bird.isExtinct(),
                    rescued ? "YES" : "NO  (extinct or no compatible aviary)");
        }

        // ── Mixing rule demonstration ─────────────────────────────────────────
        // Per the spec, only FlightlessBird, BirdOfPrey, and Waterfowl are
        // restricted. Owls and Parrots are "open" types and may share an aviary.
        printBanner("Mixing Rule Demonstration");

        Aviary testAviary = new Aviary(99);
        Owl testOwl = new Owl("Test Owl", false,
                Arrays.asList(FoodType.INSECTS, FoodType.SMALL_MAMMALS));
        Parrot testParrot = new Parrot("Test Parrot", false,
                Arrays.asList(FoodType.SEEDS, FoodType.FRUIT), 10, "Hello!");
        Waterfowl testDuck = new Waterfowl("Test Duck", false,
                Arrays.asList(FoodType.SEEDS, FoodType.VEGETATION),
                WaterBody.FRESHWATER);

        System.out.println("  Adding Owl to empty aviary 99          -> " + testAviary.addBird(testOwl));
        System.out.println("  Adding Parrot (open type, compatible)  -> " + testAviary.addBird(testParrot));
        System.out.println("  Adding Waterfowl (restricted type)     -> " + testAviary.addBird(testDuck)
                + "  (expected: false)");

        // ── Aviary signs — calls printSign() on each aviary ───────────────────
        printBanner("Aviary Signs");
        for (Aviary aviary : conservatory.getAviaries()) {
            if (!aviary.getBirds().isEmpty()) {
                System.out.println(aviary.printSign());
            }
        }

        // ── Guest bird lookup — calls lookupBird() ────────────────────────────
        printBanner("Guest Bird Lookup");
        String[] lookups = {
                "Mallard Duck",
                "Gray Parrot",
                "Barn Owl",
                "Passenger Pigeon",   // extinct, not in any aviary
                "Dodo"                // never added
        };
        for (String name : lookups) {
            System.out.println("  " + conservatory.lookupBird(name));
        }

        // ── Conservatory map ──────────────────────────────────────────────────
        printBanner("Conservatory Map");
        System.out.println(conservatory.printMap());

        // ── Alphabetical index ────────────────────────────────────────────────
        printBanner("Bird Index (Alphabetical)");
        System.out.println(conservatory.printIndex());

        // ── Food supply ───────────────────────────────────────────────────────
        printBanner("Food Supply Required");
        Map<FoodType, Integer> foodMap = conservatory.calculateFood();
        foodMap.entrySet().stream()
                .sorted(Map.Entry.<FoodType, Integer>comparingByValue().reversed())
                .forEach(e -> System.out.printf("  %-30s : %d serving(s)%n",
                        e.getKey(), e.getValue()));

        System.out.println("\n" + "=".repeat(60));
        System.out.println("  Conservatory tour complete. Thank you for visiting!");
        System.out.println("=".repeat(60) + "\n");
    }

    /**
     * Prints a formatted section banner to stdout.
     *
     * @param title the section title to display
     */
    private static void printBanner(String title) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  " + title);
        System.out.println("=".repeat(60));
    }
}