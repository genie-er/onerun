package io.github.genieer.onerun.domain.world.generator;

import io.github.genieer.onerun.domain.world.GameMap;
import io.github.genieer.onerun.domain.world.Room;
import java.util.List;
import java.util.random.RandomGenerator;

public interface RoomGenerator {
  List<Room> generate(GameMap map, int levelNumber, RandomGenerator random);
}
