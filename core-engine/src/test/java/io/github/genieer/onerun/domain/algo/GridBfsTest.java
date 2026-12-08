package io.github.genieer.onerun.domain.algo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.world.GameMap;
import io.github.genieer.onerun.domain.world.Tile;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

class GridBfsTest {

  @Test
  void shouldReturnEmptyCollectionsWhenStartIsNotPassable() {
    GameMap map = new GameMap(5, 5); // По умолчанию вся карта из Tile.Empty (непроходима)
    Point start = new Point(2, 2);

    assertThat(GridBfs.findReachable(start, map::isWalkable)).isEmpty();
    assertThat(GridBfs.computeDistances(start, map::isWalkable)).isEmpty();
  }

  @Test
  void shouldFindAllReachableTilesAroundObstaclesAndExcludeIsolatedOnes() {
    GameMap map = createMap();

    Point start = new Point(0, 0);
    Set<Point> reachable = GridBfs.findReachable(start, map::isWalkable);

    // Клетка за стеной, но доступная через верхний проход, должна быть найдена
    assertThat(reachable).contains(new Point(3, 1));
    // Замурованная клетка и сами стены не должны попасть в результат
    assertThat(reachable).doesNotContain(new Point(4, 0), new Point(2, 0));
  }

  private static GameMap createMap() {
    GameMap map = new GameMap(5, 5);
    // Заполняем всю карту полом
    for (int x = 0; x < 5; x++) {
      for (int y = 0; y < 5; y++) {
        map.setTile(new Point(x, y), new Tile.Floor());
      }
    }

    // Ставим вертикальную стену на x = 2, оставляя проход только наверху (2, 4)
    for (int y = 0; y < 4; y++) {
      map.setTile(new Point(2, y), new Tile.Wall());
    }

    // Полностью замуровываем правый нижний угол (4, 0)
    map.setTile(new Point(3, 0), new Tile.Wall());
    map.setTile(new Point(4, 1), new Tile.Wall());
    return map;
  }

  @Test
  void shouldComputeShortestStepDistancesAroundWall() {
    GameMap map = new GameMap(4, 3);
    for (int x = 0; x < 4; x++) {
      for (int y = 0; y < 3; y++) {
        map.setTile(new Point(x, y), new Tile.Floor());
      }
    }
    // Препятствие прямо между (0, 0) и (2, 0)
    map.setTile(new Point(1, 0), new Tile.Wall());

    Point start = new Point(0, 0);
    Map<Point, Integer> distances = GridBfs.computeDistances(start, map::isWalkable);

    assertThat(distances.get(start)).isZero();
    assertThat(distances.get(new Point(0, 1))).isEqualTo(1);
    // Чтобы попасть из (0, 0) в (2, 0), нужно обойти стену сверху:
    // (0,0)->(0,1)->(1,1)->(2,1)->(2,0) = 4 шага
    assertThat(distances.get(new Point(2, 0))).isEqualTo(4);
  }

  @Test
  void shouldThrowNullPointerExceptionForNullArguments() {
    Point start = new Point(0, 0);

    assertThatThrownBy(() -> GridBfs.findReachable(null, p -> true))
        .isInstanceOf(NullPointerException.class);
    assertThatThrownBy(() -> GridBfs.findReachable(start, null))
        .isInstanceOf(NullPointerException.class);
    assertThatThrownBy(() -> GridBfs.computeDistances(null, p -> true))
        .isInstanceOf(NullPointerException.class);
    assertThatThrownBy(() -> GridBfs.computeDistances(start, null))
        .isInstanceOf(NullPointerException.class);
  }
}
