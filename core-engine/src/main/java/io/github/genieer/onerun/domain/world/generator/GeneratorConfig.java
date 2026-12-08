package io.github.genieer.onerun.domain.world.generator;

public record GeneratorConfig(
    int gridCols,
    int gridRows,
    int baseRoomsCount,
    int sectionPadding,
    double extraCorridorChance,
    int maxGenerationAttempts) {
  public GeneratorConfig {
    if (gridCols < 2 || gridRows < 2) {
      throw new IllegalArgumentException("Grid must be at least 2x2");
    }
    if (baseRoomsCount < 1) {
      throw new IllegalArgumentException("baseRoomsCount must be >= 1");
    }
    if (sectionPadding < 2) {
      throw new IllegalArgumentException("sectionPadding must be >= 2 to fit walls and doors");
    }
    if (extraCorridorChance < 0.0 || extraCorridorChance > 1.0) {
      throw new IllegalArgumentException("extraCorridorChance must be between 0.0 and 1.0");
    }
    if (maxGenerationAttempts < 1) {
      throw new IllegalArgumentException("maxGenerationAttempts must be >= 1");
    }
  }

  public static GeneratorConfig defaults() {
    return new GeneratorConfig(3, 3, 4, 2, 0.35, 20);
  }

  public int totalSections() {
    return gridCols * gridRows;
  }
}
