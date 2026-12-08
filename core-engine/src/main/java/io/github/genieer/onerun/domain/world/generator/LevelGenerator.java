package io.github.genieer.onerun.domain.world.generator;

import io.github.genieer.onerun.domain.world.Level;

public interface LevelGenerator {
  Level generate(int width, int height, int levelNumber, long seed);
}
