package management;

import model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single aviary inside the conservatory.
 *
 * An aviary can hold up to 5 non-extinct birds. The following mixing
 * restrictions are enforced per the assignment specification:
 *   - Flightless birds may only be housed with other flightless birds.
 *   - Birds of prey may only be housed with other birds of prey.
 *   - Waterfowl may only be housed with other waterfowl.
 *   - All other types (Owls, Parrots, Pigeons, Shorebirds) may freely
 *     share an aviary with one another.
 */
public class Aviary {

    /** Maximum number of birds allowed in one aviary. */
    private static final int MAX_BIRDS = 5;

    private int id;
    private List<Bird> birds;

    /**
     * Constructs an empty aviary with the given unique identifier.
     *
     * @param id the aviary number (1–20)
     */
    public Aviary(int id) {
        this.id = id;
        this.birds = new ArrayList<>();
    }

    /**
     * Attempts to add a bird to this aviary.
     *
     * A bird is rejected if:
     *   - It is extinct.
     *   - The aviary is already full (5 birds).
     *   - Adding it would violate the mixing rules: flightless birds,
     *     birds of prey, and waterfowl must not share an aviary with
     *     any other type.
     *
     * Does not modify this aviary if the bird is rejected.
     *
     * @param bird the bird to add; must not be null
     * @return true if the bird was successfully added, false otherwise
     */
    public boolean addBird(Bird bird) {

        if (bird.isExtinct()) {
            return false;
        }

        if (birds.size() >= MAX_BIRDS) {
            return false;
        }

        if (!birds.isEmpty() && !isCompatible(bird)) {
            return false;
        }

        birds.add(bird);
        return true;
    }

    /**
     * Determines whether a bird is compatible with the birds already
     * in this aviary according to the mixing rules.
     *
     * Flightless birds, birds of prey, and waterfowl are each considered
     * "restricted" types. A restricted bird may only share an aviary with
     * birds of the exact same restricted type. All other types (Owls,
     * Parrots, Pigeons, Shorebirds) are "open" and may mix freely.
     *
     * @param incoming the bird being evaluated for compatibility
     * @return true if the bird may be added, false if it would violate
     *         the mixing rules
     */
    private boolean isCompatible(Bird incoming) {
        boolean incomingRestricted = isRestricted(incoming);

        for (Bird existing : birds) {
            boolean existingRestricted = isRestricted(existing);

            // If either bird is restricted, they must be the exact same class.
            if (incomingRestricted || existingRestricted) {
                if (!existing.getClass().equals(incoming.getClass())) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Returns whether a bird belongs to one of the three restricted
     * classifications: FlightlessBird, BirdOfPrey, or Waterfowl.
     *
     * @param bird the bird to check
     * @return true if the bird is a restricted type
     */
    private boolean isRestricted(Bird bird) {
        return bird instanceof FlightlessBird
                || bird instanceof BirdOfPrey
                || bird instanceof Waterfowl;
    }

    /**
     * Returns the list of birds currently housed in this aviary.
     *
     * @return the list of birds in this aviary
     */
    public List<Bird> getBirds() {
        return birds;
    }

    /**
     * Returns the unique identifier of this aviary.
     *
     * @return the aviary id
     */
    public int getId() {
        return id;
    }

    /**
     * Produces a descriptive sign for this aviary suitable for display
     * to conservatory guests. For each bird the sign includes its type,
     * defining characteristic, preferred foods, and any additional
     * interesting information specific to its classification (vocabulary
     * and favorite saying for parrots; body of water for water birds).
     *
     * @return a formatted multi-line string describing the aviary's
     *         contents, or a message indicating the aviary is empty
     */
    public String printSign() {

        if (birds.isEmpty()) {
            return "Aviary " + id + " is empty.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== Aviary ").append(id).append(" ===\n");

        for (Bird bird : birds) {
            sb.append("\n  ").append(bird.getType()).append("\n");
            sb.append("    Characteristic : ").append(bird.getCharacteristic()).append("\n");
            sb.append("    Wings           : ").append(bird.getNumberOfWings()).append("\n");
            sb.append("    Preferred foods : ").append(bird.getPreferredFood()).append("\n");

            // Parrot-specific interesting information
            if (bird instanceof Parrot) {
                Parrot parrot = (Parrot) bird;
                sb.append("    Vocabulary size : ").append(parrot.getVocabularySize()).append(" words\n");
                sb.append("    Favorite saying : \"").append(parrot.getFavoriteSaying()).append("\"\n");
            }

            // Water bird-specific interesting information
            if (bird instanceof WaterBird) {
                WaterBird wb = (WaterBird) bird;
                sb.append("    Body of water   : ").append(wb.getBodyOfWater()).append("\n");
            }
        }

        return sb.toString();
    }
}