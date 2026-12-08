package io.github.genieer.onerun.domain.world;

import io.github.genieer.onerun.domain.model.Point;
import java.util.List;
import java.util.Objects;

public record Level(
    int levelNumber,
    GameMap map,
    List<Room> rooms,
    List<Corridor> corridors,
    Point playerSpawn,
    Point exitPosition) {
  public Level {
    Objects.requireNonNull(map, "GameMap cannot be null");
    Objects.requireNonNull(rooms, "List of rooms cannot be null");
    Objects.requireNonNull(corridors, "List of corridors cannot be null");
    Objects.requireNonNull(playerSpawn, "Point playerSpawn cannot be null");
    Objects.requireNonNull(exitPosition, "Point exitPosition cannot be null");
    rooms = List.copyOf(rooms);
    corridors = List.copyOf(corridors);
  }
}
