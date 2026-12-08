package io.github.genieer.onerun.domain.world.generator;

import io.github.genieer.onerun.domain.world.Corridor;
import io.github.genieer.onerun.domain.world.GameMap;
import io.github.genieer.onerun.domain.world.Room;
import java.util.List;
import java.util.random.RandomGenerator;

public interface CorridorGenerator {
  List<Corridor> generate(GameMap map, List<Room> rooms, RandomGenerator random);
}
