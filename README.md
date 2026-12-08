# OneRun — Turn-Based 2D Roguelike in Java

> A modular, turn-based 2D roguelike built with **Java 21** and **LibGDX**, designed with a strict separation between
> pure business logic (`core-engine`) and graphical presentation (`desktop-client`).

[![Java CI with Gradle](https://github.com/genie-er/onerun/actions/workflows/ci.yml/badge.svg)](https://github.com/genie-er/onerun/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-21-orange)
![Gradle](https://img.shields.io/badge/Gradle-Kotlin%20DSL-blue)
![LibGDX](https://img.shields.io/badge/Renderer-LibGDX-red)
[![License](https://img.shields.io/badge/License-MIT-green)](LICENSE)

## Overview

This project demonstrates clean backend engineering principles applied to game development:

* **Decoupled Architecture:** The `:core-engine` module contains zero UI/graphics dependencies and can be tested
  headlessly.
* **Event-Driven Design:** Internal `EventBus` decouples combat mechanics, logging, achievements, and UI animations.
* **Algorithms & Data Structures:** Procedural dungeon generation (BSP trees), A* pathfinding, Shadowcasting FOV, and a
  `PriorityQueue`-based turn/energy scheduler.
* **Data-Driven Configuration:** Enemies, items, and loot tables are loaded from external JSON/YAML definitions.

## Project Structure

* `core-engine` — Pure Java 21 domain logic, turn loop, pathfinding, and persistence.
* `desktop-client` — LibGDX-based 2D pixel-art renderer and input handler.

## Getting Started

```bash
git clone https://github.com/genie-er/onerun.git
cd onerun
./gradlew run
```

## License

Distributed under the MIT License. See `LICENSE` for more information.
