package io.github.genieer.onerun.domain.world.generator;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.world.GameMap;
import io.github.genieer.onerun.domain.world.Room;
import io.github.genieer.onerun.domain.world.RoomRole;
import io.github.genieer.onerun.domain.world.Tile;
import java.util.List;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;
import org.junit.jupiter.api.Test;

class SectionRoomGeneratorTest {

  private final GeneratorConfig config = GeneratorConfig.defaults();
  private final SectionRoomGenerator placer = new SectionRoomGenerator(config);

  @Test
  void shouldPlaceRoomsScaledByLevelNumberWithUniqueSections() {
    GameMap map = new GameMap(60, 45);
    RandomGenerator random = RandomGeneratorFactory.of("L64X128MixRandom").create(42L);

    List<Room> rooms = placer.generate(map, 2, random);

    // baseRoomsCount (4) + levelNumber (2) = 6 комнат
    assertThat(rooms).hasSize(6);

    // Все комнаты находятся в разных секциях сетки 3x3
    assertThat(rooms).extracting(Room::sectionIndex).doesNotHaveDuplicates();

    // Ровно одна START и одна EXIT комната
    assertThat(rooms).filteredOn(r -> r.role() == RoomRole.START).hasSize(1);
    assertThat(rooms).filteredOn(r -> r.role() == RoomRole.EXIT).hasSize(1);
  }

  @Test
  void shouldCarveFloorTilesInsideRoomsAndLeavePaddingEmpty() {
    GameMap map = new GameMap(60, 45);
    RandomGenerator random = RandomGeneratorFactory.of("L64X128MixRandom").create(123L);

    List<Room> rooms = placer.generate(map, 1, random);

    for (Room room : rooms) {
      // Внутри комнаты везде пол
      for (int x = room.left(); x <= room.right(); x++) {
        for (int y = room.bottom(); y <= room.top(); y++) {
          assertThat(map.getTile(new Point(x, y))).isInstanceOf(Tile.Floor.class);
        }
      }
      // Вокруг комнаты в пределах 1 тайла пока пустота (стены добавит декоратор позже)
      for (int x = room.left() - 1; x <= room.right() + 1; x++) {
        for (int y = room.bottom() - 1; y <= room.top() + 1; y++) {
          Point p = new Point(x, y);
          if (!room.contains(p)) {
            assertThat(map.getTile(p)).isInstanceOf(Tile.Empty.class);
          }
        }
      }
    }
  }
}
