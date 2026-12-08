package io.github.genieer.onerun.domain.world.generator;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.genieer.onerun.domain.algo.GridBfs;
import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.world.Corridor;
import io.github.genieer.onerun.domain.world.GameMap;
import io.github.genieer.onerun.domain.world.Room;
import io.github.genieer.onerun.domain.world.RoomRole;
import io.github.genieer.onerun.domain.world.Tile;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.random.RandomGenerator;
import java.util.random.RandomGeneratorFactory;
import org.junit.jupiter.api.Test;

class PrimCorridorGeneratorTest {

  private final GeneratorConfig config = GeneratorConfig.defaults();
  private final RoomGenerator roomGenerator = new SectionRoomGenerator(config);
  private final CorridorGenerator corridorGenerator = new PrimCorridorGenerator(config);

  @Test
  void shouldReturnEmptyCorridorsWhenLessThanTwoRoomsProvided() {
    GameMap map = new GameMap(40, 30);
    RandomGenerator random = RandomGeneratorFactory.of("L64X128MixRandom").create(1L);
    Room singleRoom = new Room(0, 0, 5, 5, 4, 4, RoomRole.START);

    assertThat(corridorGenerator.generate(map, List.of(), random)).isEmpty();
    assertThat(corridorGenerator.generate(map, List.of(singleRoom), random)).isEmpty();
  }

  @Test
  void shouldConnectAllRoomsCarveFloorsAndExcludeRoomInteriorFromCorridorPath() {
    GameMap map = new GameMap(60, 45);
    RandomGenerator random = RandomGeneratorFactory.of("L64X128MixRandom").create(42L);

    List<Room> rooms = roomGenerator.generate(map, 2, random);
    List<Corridor> corridors = corridorGenerator.generate(map, rooms, random);

    // В связном графе из N вершин минимум N - 1 ребер
    assertThat(corridors).hasSizeGreaterThanOrEqualTo(rooms.size() - 1);

    Set<String> uniqueEdges = new HashSet<>();
    for (Corridor corridor : corridors) {
      assertThat(corridor.fromRoomId()).isNotEqualTo(corridor.toRoomId());

      // Проверяем отсутствие дублирующихся коридоров между одной парой комнат
      String edgeKey =
          Math.min(corridor.fromRoomId(), corridor.toRoomId())
              + ":"
              + Math.max(corridor.fromRoomId(), corridor.toRoomId());
      assertThat(uniqueEdges.add(edgeKey)).isTrue();

      assertThat(corridor.path()).isNotEmpty();
      for (Point p : corridor.path()) {
        // Точки коридора лежат вне полов комнат и помечены как Tile.Floor
        assertThat(rooms).noneMatch(room -> room.contains(p));
        assertThat(map.getTile(p)).isInstanceOf(Tile.Floor.class);
      }
    }

    // Проверяем через BFS, что центры всех комнат достижимы друг из друга по карте
    Set<Point> visited = GridBfs.findReachable(rooms.getFirst().center(), map::isWalkable);

    assertThat(rooms).extracting(Room::center).allMatch(visited::contains);
  }
}
