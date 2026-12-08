package io.github.genieer.onerun.domain;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.genieer.onerun.domain.entity.Player;
import io.github.genieer.onerun.domain.model.Direction;
import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.model.Stats;
import io.github.genieer.onerun.domain.world.GameMap;
import io.github.genieer.onerun.domain.world.Tile;
import org.junit.jupiter.api.Test;

class DomainModelTest {

  @Test
  void playerShouldMoveAndTakeMitigatedDamage() {
    Stats stats = Stats.of(20, 5, 2, 100);
    Player player = new Player("Hero", new Point(2, 2), stats);

    player.moveTo(player.position().move(Direction.SOUTH_WEST));
    assertThat(player.position()).isEqualTo(new Point(3, 3));

    // 6 входящего урона - 2 защиты = 4 фактического урона
    player.takeDamage(6);
    assertThat(player.stats().currentHp()).isEqualTo(16);
    assertThat(player.isAlive()).isTrue();
  }

  @Test
  void gameMapShouldRespectTileWalkabilityAndBounds() {
    GameMap map = new GameMap(10, 10);
    Point floorPos = new Point(5, 5);
    Point wallPos = new Point(0, 0);

    map.setTile(floorPos, new Tile.Floor());

    assertThat(map.isWalkable(floorPos)).isTrue();
    assertThat(map.isWalkable(wallPos)).isFalse();
    assertThat(map.isWalkable(new Point(-1, 5))).isFalse();
  }
}
