package io.github.genieer.onerun.domain.model;

import java.util.List;

public enum Direction {
  NORTH(0, 1),
  SOUTH(0, -1),
  EAST(1, 0),
  WEST(-1, 0),
  NORTH_EAST(1, 1),
  NORTH_WEST(-1, 1),
  SOUTH_EAST(1, -1),
  SOUTH_WEST(-1, -1);

  private static final List<Direction> CARDINALS = List.of(NORTH, SOUTH, EAST, WEST);
  private static final List<Direction> DIAGONALS =
      List.of(NORTH_EAST, NORTH_WEST, SOUTH_EAST, SOUTH_WEST);

  private final int dx;
  private final int dy;

  Direction(int dx, int dy) {
    this.dx = dx;
    this.dy = dy;
  }

  public int dx() {
    return dx;
  }

  public int dy() {
    return dy;
  }

  public static List<Direction> cardinals() {
    return CARDINALS;
  }

  public static List<Direction> diagonals() {
    return DIAGONALS;
  }
}
