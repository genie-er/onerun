package io.github.genieer.onerun.domain.algo;

import io.github.genieer.onerun.domain.model.Direction;
import io.github.genieer.onerun.domain.model.Point;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.function.Predicate;

public final class GridBfs {

  private GridBfs() {}

  /**
   * Находит все точки, достижимые из start по 4 основным направлениям, при условии, что каждая
   * точка удовлетворяет предикату isPassable.
   */
  public static Set<Point> findReachable(Point start, Predicate<Point> isPassable) {
    Objects.requireNonNull(start, "Start point cannot be null");
    Objects.requireNonNull(isPassable, "Passable predicate cannot be null");

    if (!isPassable.test(start)) {
      return Set.of();
    }

    Set<Point> visited = new HashSet<>();
    Queue<Point> queue = new ArrayDeque<>();

    visited.add(start);
    queue.add(start);

    while (!queue.isEmpty()) {
      Point current = queue.poll();
      for (Direction dir : Direction.cardinals()) {
        Point neighbor = current.move(dir);
        if (isPassable.test(neighbor) && visited.add(neighbor)) {
          queue.add(neighbor);
        }
      }
    }

    return Collections.unmodifiableSet(visited);
  }

  /** Вычисляет карту кратчайших расстояний (в шагах) от start до всех достижимых точек. */
  public static Map<Point, Integer> computeDistances(Point start, Predicate<Point> isPassable) {
    Objects.requireNonNull(start, "Start point cannot be null");
    Objects.requireNonNull(isPassable, "Passable predicate cannot be null");

    if (!isPassable.test(start)) {
      return Map.of();
    }

    Map<Point, Integer> distances = new HashMap<>();
    Queue<Point> queue = new ArrayDeque<>();

    distances.put(start, 0);
    queue.add(start);

    while (!queue.isEmpty()) {
      Point current = queue.poll();
      int nextDistance = distances.get(current) + 1;

      for (Direction dir : Direction.cardinals()) {
        Point neighbor = current.move(dir);
        if (isPassable.test(neighbor) && !distances.containsKey(neighbor)) {
          distances.put(neighbor, nextDistance);
          queue.add(neighbor);
        }
      }
    }

    return Collections.unmodifiableMap(distances);
  }
}
