package io.github.genieer.onerun.domain.world;

import io.github.genieer.onerun.domain.model.Point;
import java.util.List;
import java.util.Objects;

public record Corridor(int fromRoomId, int toRoomId, List<Point> path) {
  public Corridor {
    Objects.requireNonNull(path, "path cannot be null");
    path = List.copyOf(path);
  }
}
