package io.github.genieer.onerun.domain.world.generator;

import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.world.Corridor;
import io.github.genieer.onerun.domain.world.GameMap;
import io.github.genieer.onerun.domain.world.Room;
import io.github.genieer.onerun.domain.world.Tile;
import java.util.*;
import java.util.random.RandomGenerator;

public class PrimCorridorGenerator implements CorridorGenerator {
  private final GeneratorConfig config;

  public PrimCorridorGenerator(GeneratorConfig config) {
    this.config = Objects.requireNonNull(config, "config cannot be null");
  }

  @Override
  public List<Corridor> generate(GameMap map, List<Room> rooms, RandomGenerator random) {
    Objects.requireNonNull(map, "Map cannot be null");
    Objects.requireNonNull(rooms, "Rooms cannot be null");
    Objects.requireNonNull(random, "RandomGenerator cannot be null");

    if (rooms.size() < 2) {
      return List.of();
    }

    List<Corridor> corridors = new ArrayList<>();
    Set<Integer> connectedIndices = new HashSet<>();
    Set<String> existingEdges = new HashSet<>();

    connectedIndices.add(0);

    // 1. Минимальное остовное дерево (алгоритм Прима)
    while (connectedIndices.size() < rooms.size()) {
      Room bestFrom = null;
      Room bestTo = null;
      int bestDist = Integer.MAX_VALUE;
      int bestToIdx = -1;

      for (int fromIdx : connectedIndices) {
        Point fromCenter = rooms.get(fromIdx).center();
        for (int toIdx = 0; toIdx < rooms.size(); toIdx++) {
          if (connectedIndices.contains(toIdx)) {
            continue;
          }
          int dist = fromCenter.manhattanDistanceTo(rooms.get(toIdx).center());
          if (dist < bestDist) {
            bestDist = dist;
            bestFrom = rooms.get(fromIdx);
            bestTo = rooms.get(toIdx);
            bestToIdx = toIdx;
          }
        }
      }

      if (bestFrom != null && bestTo != null) {
        corridors.add(carveCorridorBetween(map, bestFrom, bestTo, random));
        connectedIndices.add(bestToIdx);
        existingEdges.add(edgeKey(bestFrom.id(), bestTo.id()));
      }
    }

    // 2. Дополнительные коридоры между соседними секциями для создания циклов
    for (int i = 0; i < rooms.size(); i++) {
      for (int j = i + 1; j < rooms.size(); j++) {
        Room roomA = rooms.get(i);
        Room roomB = rooms.get(j);
        String key = edgeKey(roomA.id(), roomB.id());

        if (!existingEdges.contains(key)
            && areSectionsAdjacent(roomA.sectionIndex(), roomB.sectionIndex())
            && random.nextDouble() < config.extraCorridorChance()) {
          corridors.add(carveCorridorBetween(map, roomA, roomB, random));
          existingEdges.add(key);
        }
      }
    }

    return List.copyOf(corridors);
  }

  private Corridor carveCorridorBetween(GameMap map, Room from, Room to, RandomGenerator random) {
    Point start = from.center();
    Point end = to.center();
    List<Point> fullPath = new ArrayList<>();

    Point corner =
        random.nextBoolean() ? new Point(end.x(), start.y()) : new Point(start.x(), end.y());

    carveStraightSegment(map, start, corner, fullPath);
    carveStraightSegment(map, corner, end, fullPath);

    List<Point> externalPath =
        fullPath.stream().filter(p -> !from.contains(p) && !to.contains(p)).distinct().toList();

    return new Corridor(from.id(), to.id(), externalPath);
  }

  private void carveStraightSegment(GameMap map, Point from, Point to, List<Point> path) {
    int dx = Integer.compare(to.x(), from.x());
    int dy = Integer.compare(to.y(), from.y());

    Point current = from;
    while (true) {
      if (map.getTile(current) instanceof Tile.Empty) {
        map.setTile(current, new Tile.Floor());
      }
      path.add(current);
      if (current.equals(to)) {
        break;
      }
      current = current.translate(dx, dy);
    }
  }

  private boolean areSectionsAdjacent(int sectionA, int sectionB) {
    return sectionCoordinates(sectionA).isOrthogonallyAdjacentTo(sectionCoordinates(sectionB));
  }

  private Point sectionCoordinates(int sectionIndex) {
    int cols = config.gridCols();
    return new Point(sectionIndex % cols, sectionIndex / cols);
  }

  private String edgeKey(int idA, int idB) {
    return Math.min(idA, idB) + ":" + Math.max(idA, idB);
  }
}
