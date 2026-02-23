# 🦅 Bird Conservatory Management System

A Java OOP application that models a bird conservatory capable of housing, tracking, and managing multiple bird classifications across a set of aviaries. Built as part of **CS5010 – Program Design Paradigms (Lab 1)**.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Project Structure](#project-structure)
- [Class Hierarchy](#class-hierarchy)
- [Features](#features)
- [Aviary Assignment Rules](#aviary-assignment-rules)
- [Enums](#enums)
- [How to Run](#how-to-run)
- [Running Tests](#running-tests)
- [Building a JAR](#building-a-jar)
- [Tech Stack](#tech-stack)

---

## Overview

The conservatory tracks **7 bird classifications**:

| Classification | Defining Characteristic |
|---|---|
| Bird of Prey | Sharp, hooked beaks with visible nostrils |
| Flightless Bird | Lives on the ground; 0 wings |
| Owl | Facial disks that frame the eyes and bill |
| Parrot | Short curved beak; can mimic sounds |
| Pigeon | Feeds young "bird milk" similar to mammal milk |
| Shorebird | Lives near wetlands, freshwater, saltwater, or ocean |
| Waterfowl | Lives near fresh or saltwater sources |

Each bird tracks its **type**, **characteristic**, **extinction status**, **number of wings**, and **preferred foods (2–4 items)**. Water birds additionally track their **body of water**, and parrots track their **vocabulary size** and **favorite saying**.

---

## Project Structure

```
BirdConservatory/
├── src/
│   ├── Main.java                        # Entry point / driver
│   ├── model/
│   │   ├── Bird.java                    # Abstract base class
│   │   ├── BirdOfPrey.java
│   │   ├── FlightlessBird.java
│   │   ├── Owl.java
│   │   ├── Parrot.java
│   │   ├── Pigeon.java
│   │   ├── WaterBird.java               # Abstract water bird base
│   │   ├── Shorebird.java
│   │   ├── Waterfowl.java
│   │   ├── FoodType.java                # Enum: 13 food types
│   │   └── WaterBody.java               # Enum: 4 water body types
│   └── management/
│       ├── Aviary.java                  # Single aviary (max 5 birds)
│       └── Conservatory.java            # Full conservatory (max 20 aviaries)
├── test/
│   ├── model/
│   │   ├── BirdTest.java
│   │   ├── ParrotTest.java
│   │   └── WaterBirdTest.java
│   └── management/
│       ├── AviaryTest.java
│       └── ConservatoryTest.java
└── res/
    └── UML_Class_Diagram.pdf
```

---

## Class Hierarchy

```
Bird  (abstract)
├── BirdOfPrey
├── FlightlessBird
├── Owl
├── Parrot
├── Pigeon
└── WaterBird  (abstract)
    ├── Shorebird
    └── Waterfowl

Conservatory  →  has many  →  Aviary  →  houses  →  Bird
```

---

## Features

- **Rescue birds** into the conservatory — automatically assigned to the first compatible aviary
- **Aviary signs** — detailed per-aviary description including species info, food, and classification-specific details (parrot sayings, water body, etc.)
- **Bird lookup** — guests can look up which aviary any bird is in by name
- **Conservatory map** — lists all occupied aviaries and their birds
- **Alphabetical index** — all housed birds listed A–Z with their aviary location
- **Food calculator** — tallies total food quantities needed across all housed birds

---

## Aviary Assignment Rules

| Rule | Detail |
|---|---|
| Max aviaries | 20 |
| Max birds per aviary | 5 |
| Extinct birds | Never admitted to any aviary |
| Restricted mixing | **FlightlessBird**, **BirdOfPrey**, and **Waterfowl** may only share an aviary with their own type |
| Open mixing | **Owls**, **Parrots**, **Pigeons**, and **Shorebirds** may freely share an aviary with each other |

---

## Enums

**`FoodType`**
```
BERRIES, SEEDS, FRUIT, INSECTS, OTHER_BIRDS, EGGS,
SMALL_MAMMALS, FISH, BUDS, LARVAE, AQUATIC_INVERTEBRATES,
NUTS, VEGETATION
```

**`WaterBody`**
```
WETLANDS, FRESHWATER, SALTWATER, OCEAN
```

---

## How to Run

### Prerequisites
- Java 11 or higher
- IntelliJ IDEA (recommended) or any Java IDE

### Clone the repo
```bash
git clone https://github.com/<your-username>/Bird-Conservatory-Management-System
.git
cd Bird-Conservatory-Management-System

```

### Run from IntelliJ
1. Open the project in IntelliJ IDEA
2. Mark `src/` as the **Sources Root**
3. Mark `test/` as the **Test Sources Root**
4. Run `Main.java`

### Run from the command line
```bash
# Compile
javac -d out $(find src -name "*.java")

# Run
java -cp out Main
```

### Expected output includes
- Rescue log (which birds were admitted / rejected)
- Mixing rule demonstration
- Per-aviary signs with full bird details
- Guest bird lookup results
- Conservatory map
- Alphabetical bird index
- Food supply summary

---

## Running Tests

The project uses **JUnit 4**. To run tests in IntelliJ:

1. Add JUnit 4 to your project dependencies (via Maven/Gradle or download the JAR)
2. Right-click the `test/` folder → **Run All Tests**

Tests cover:
- All bird subclass constructors and field validation
- `preferredFood` boundary cases (exactly 2, exactly 4, too few, too many)
- Aviary rules (add valid bird, reject extinct bird)
- Conservatory rescue and food calculation
- Polymorphism (subclasses stored as `Bird` references)

---

## Building a JAR

1. Go to **File → Project Structure → Artifacts → + → JAR → From modules with dependencies**
2. Set **Main Class** to `Main`
3. Click **OK**, then **Build → Build Artifacts → Build**
4. The JAR will be in `out/artifacts/`

```bash
java -jar BirdConservatory.jar
```

---

## Tech Stack

- **Language:** Java 11+
- **Testing:** JUnit 4
- **IDE:** IntelliJ IDEA
- **Design:** OOP — inheritance, polymorphism, encapsulation, enums

---

*CS5010 – Program Design Paradigms | Lab 1 | Pubudu Praneeth Gunasekara*
