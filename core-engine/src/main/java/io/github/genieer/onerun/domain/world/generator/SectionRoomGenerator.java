package io.github.genieer.onerun.domain.world.generator;

import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.world.GameMap;
import io.github.genieer.onerun.domain.world.Room;
import io.github.genieer.onerun.domain.world.RoomRole;
import io.github.genieer.onerun.domain.world.Tile;
import java.util.*;
import java.util.random.RandomGenerator;

/** Grid-Based Room Placement O(N) */
public class SectionRoomGenerator implements RoomGenerator {
  private final GeneratorConfig config;

  public SectionRoomGenerator(GeneratorConfig config) {
    this.config = Objects.requireNonNull(config, "config cannot be null");
  }

  public List<Room> generate(GameMap map, int levelNumber, RandomGenerator random) {
    Objects.requireNonNull(map, "Map cannot be null");
    Objects.requireNonNull(random, "RandomGenerator cannot be null");

    int totalSections = config.totalSections();
    int roomCount = Math.min(totalSections, config.baseRoomsCount() + levelNumber);

    List<Integer> sectionIndices = new ArrayList<>(totalSections);
    for (int i = 0; i < totalSections; i++) {
      sectionIndices.add(i);
    }
    Collections.shuffle(sectionIndices, Random.from(random));
    List<Integer> selectedSections = sectionIndices.subList(0, roomCount);

    int cellWidth = map.width() / config.gridCols();
    int cellHeight = map.height() / config.gridRows();
    int padding = config.sectionPadding();

    List<Room> rawRooms = new ArrayList<>(roomCount);
    int roomId = 0;

    for (int section : selectedSections) {
      int gridX = section % config.gridCols();
      int gridY = section / config.gridCols();

      int sectionLeft = gridX * cellWidth;
      int sectionBottom = gridY * cellHeight;

      int maxRoomW = cellWidth - padding * 2;
      int maxRoomH = cellHeight - padding * 2;
      int minRoomW = Math.max(4, maxRoomW / 2);
      int minRoomH = Math.max(4, maxRoomH / 2);

      int roomW = random.nextInt(minRoomW, maxRoomW + 1);
      int roomH = random.nextInt(minRoomH, maxRoomH + 1);

      int roomX = sectionLeft + random.nextInt(padding, cellWidth - roomW - padding + 1);
      int roomY = sectionBottom + random.nextInt(padding, cellHeight - roomH - padding + 1);

      rawRooms.add(new Room(roomId++, section, roomX, roomY, roomW, roomH, RoomRole.NORMAL));
    }

    List<Room> roomsWithRoles = assignRoles(rawRooms);
    roomsWithRoles.forEach(
        room -> room.forEachPoint(point -> map.setTile(point, new Tile.Floor())));
    return List.copyOf(roomsWithRoles);
  }

  private List<Room> assignRoles(List<Room> rooms) {
    if (rooms.size() < 2) {
      throw new IllegalStateException(
          "At least 2 rooms are required to assign START and EXIT roles");
    }

    int startIdx = 0;
    int exitIdx = 1;
    int maxDist = -1;

    for (int i = 0; i < rooms.size(); i++) {
      Point centerI = rooms.get(i).center();
      for (int j = i + 1; j < rooms.size(); j++) {
        int dist = centerI.manhattanDistanceTo(rooms.get(j).center());
        if (dist > maxDist) {
          maxDist = dist;
          startIdx = i;
          exitIdx = j;
        }
      }
    }

    List<Room> result = new ArrayList<>(rooms);
    result.set(startIdx, result.get(startIdx).withRole(RoomRole.START));
    result.set(exitIdx, result.get(exitIdx).withRole(RoomRole.EXIT));
    return result;
  }
}
