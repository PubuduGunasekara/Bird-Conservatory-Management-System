<div align="center">

# Bird Conservatory Management System

### A Java application that models a bird conservatory: seven kinds of birds, rules for which birds can be housed, food tracking across the whole conservatory, and a guest directory

[![Java](https://img.shields.io/badge/Java-OOP_Design-ED8B00?style=flat-square&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![JUnit](https://img.shields.io/badge/Tested_with-JUnit-25A162?style=flat-square&logo=junit5&logoColor=white)](https://junit.org/)
[![Course](https://img.shields.io/badge/CS5010-Northeastern_University-C8102E?style=flat-square)](https://www.khoury.northeastern.edu/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=flat-square)](LICENSE)

</div>

---

## Demo

This is a console application, so there is no website to visit. `Main` rescues a few birds, assigns them to aviaries, and prints the food tally and guest directory.

<!-- ADD A SAMPLE RUN HERE.
     Take a screenshot of your terminal running Main, save it in docs/screenshots/,
     and uncomment the line below. -->

<!-- ![Sample output](docs/screenshots/conservatory-run.png) -->

---

## What is this, in plain English?

Imagine running a small bird conservatory. Birds get rescued and need to be housed, but not all birds are the same: a hawk, an owl, a penguin, and a duck have different traits and eat different things. Some rules apply too, like never housing a species that is extinct.

This program models all of that. It knows about seven kinds of birds, decides which aviary a rescued bird can go into, tallies up how much of each food type the whole conservatory needs, and can print a directory so a visitor can find where each bird lives.

---

## What it does

- Models **seven bird types**: Bird of Prey, Flightless Bird, Owl, Parrot, Pigeon, Shorebird, and Waterfowl.
- Each bird automatically knows its own defining characteristic and wing count (a flightless bird has zero wings, for example).
- **Rescues birds into aviaries**, and refuses to house any bird marked as extinct.
- **Tracks food** by adding up the preferred foods of every bird currently housed, so you know what to stock.
- Prints a **guest directory**: an index of which bird is in which aviary, and a simple map.
- Validates input, for example requiring each bird to have between two and four preferred foods.

---

## Design at a glance

```mermaid
classDiagram
    class Bird {
        <<abstract>>
        +getType() String
        +getCharacteristic() String
        +isExtinct() boolean
        +getNumberOfWings() int
        +getPreferredFood() List~FoodType~
    }
    class BirdOfPrey
    class FlightlessBird
    class Owl
    class Parrot {
        +getVocabularySize() int
        +getFavoriteSaying() String
    }
    class Pigeon
    class WaterBird {
        <<abstract>>
        +getBodyOfWater() WaterBody
    }
    class Shorebird
    class Waterfowl
    class Aviary {
        +addBird(Bird) boolean
        +getBirds() List~Bird~
        +printSign() String
    }
    class Conservatory {
        +rescueBird(Bird) boolean
        +calculateFood() Map
        +printIndex() String
        +printMap() String
    }

    Bird <|-- BirdOfPrey
    Bird <|-- FlightlessBird
    Bird <|-- Owl
    Bird <|-- Parrot
    Bird <|-- Pigeon
    Bird <|-- WaterBird
    WaterBird <|-- Shorebird
    WaterBird <|-- Waterfowl
    Aviary o-- Bird : houses
    Conservatory o-- Aviary : manages
```

The interesting design choices:

- **A two-level inheritance hierarchy.** `Bird` is an abstract base for all birds. `WaterBird` is itself abstract and extends `Bird`, then `Shorebird` and `Waterfowl` extend that, so shared water-bird behavior lives in one place.
- **Each subclass sets its own traits.** A bird's characteristic and wing count are set inside the subclass, so the rest of the program never hard-codes them.
- **Enums instead of loose strings.** `FoodType` and `WaterBody` are enums, which makes invalid values impossible to pass in.
- **Rules live with the right objects.** The "no extinct birds" rule lives in the aviary, and food tallying lives in the conservatory, which keeps responsibilities clear.

---

## Tech Stack

| Area | Choice |
|---|---|
| Language | Java |
| Testing | JUnit (BirdTest, ParrotTest, WaterBirdTest, AviaryTest, ConservatoryTest) |
| Concepts | Multi-level inheritance, abstract classes, polymorphism, enums, input validation |

---

## Getting Started

### Prerequisites
- A Java Development Kit (JDK 17 or newer)

### Compile and run
```bash
javac -d out src/model/*.java src/management/*.java src/Main.java
java -cp out Main
```

### Run the tests
The tests under `test/` use JUnit. The easiest way to run them is to open the project in IntelliJ IDEA and run the test classes, or add JUnit to your classpath and run them from the command line.

---

## Project Structure

```
.
├── src/
│   ├── model/
│   │   ├── Bird.java          # Abstract base for all birds
│   │   ├── BirdOfPrey.java    # } the five land birds
│   │   ├── FlightlessBird.java
│   │   ├── Owl.java
│   │   ├── Parrot.java
│   │   ├── Pigeon.java
│   │   ├── WaterBird.java     # Abstract base for water birds
│   │   ├── Shorebird.java     # } the two water birds
│   │   ├── Waterfowl.java
│   │   ├── FoodType.java      # enum of food types
│   │   └── WaterBody.java     # enum of water bodies
│   ├── management/
│   │   ├── Aviary.java        # Houses birds, rejects extinct ones
│   │   └── Conservatory.java  # Rescues birds, tallies food, prints directory
│   └── Main.java
└── test/
    ├── model/        # BirdTest, ParrotTest, WaterBirdTest
    └── management/   # AviaryTest, ConservatoryTest
```

---

## What I Learned

This project was a study in modeling a real domain with object-oriented design: deciding what belongs in a base class versus a subclass, using a second abstract layer for water birds so shared behavior is not repeated, replacing error-prone strings with enums, and putting each business rule on the object responsible for it. The JUnit suite covers the bird types, the housing rules, and the food calculation.

---

## Author

**Pubudu Gunasekara**
M.S. Computer Science, Northeastern University (Silicon Valley)
Backend and distributed systems. Open to a software engineering co-op (Jan to Aug 2027).

[![Portfolio](https://img.shields.io/badge/Portfolio-Visit-0A0A0A?style=flat-square&logo=googlechrome&logoColor=white)](https://pubudugunasekara.github.io/)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-Connect-0A66C2?style=flat-square&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/pubudugunasekera/)
[![GitHub](https://img.shields.io/badge/GitHub-Follow-181717?style=flat-square&logo=github&logoColor=white)](https://github.com/PubuduGunasekara)

---

<div align="center">

**Thanks for checking out this project.**
If you found it useful or interesting, consider leaving a star, and feel free to reach out about backend, distributed systems, or co-op opportunities.

Built by Pubudu Gunasekara · MIT License

</div>
