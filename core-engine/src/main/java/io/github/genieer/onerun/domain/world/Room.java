package io.github.genieer.onerun.domain.world;

import io.github.genieer.onerun.domain.model.Point;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * @param id Unique room identifier within the level
 * @param sectionIndex Section in level map [0...8]
 * @param x Room start x position
 * @param y Room start y position
 * @param width Room width
 * @param height Room height
 * @param role Room role [START, NORMAL, EXIT]
 */
public record Room(int id, int sectionIndex, int x, int y, int width, int height, RoomRole role) {
  public Room {
    if (width <= 0 || height <= 0) {
      throw new IllegalArgumentException("Room dimensions must be positive");
    }
  }

  public Room withRole(RoomRole roomRole) {
    return new Room(id, sectionIndex, x, y, width, height, roomRole);
  }

  public int left() {
    return x;
  }

  public int right() {
    return x + width - 1;
  }

  public int bottom() {
    return y;
  }

  public int top() {
    return y + height - 1;
  }

  public Point center() {
    return new Point(x + width / 2, y + height / 2);
  }

  public boolean contains(Point p) {
    Objects.requireNonNull(p, "Point p cannot be null");
    return p.x() >= left() && p.x() <= right() && p.y() >= bottom() && p.y() <= top();
  }

  public boolean isOnPerimeterWall(Point p) {
    boolean inOuterBox =
        p.x() >= left() - 1 && p.x() <= right() + 1 && p.y() >= bottom() - 1 && p.y() <= top() + 1;
    return inOuterBox && !contains(p);
  }

  public boolean intersects(Room other, int padding) {
    Objects.requireNonNull(other, "Room cannot be null");
    return this.left() - padding <= other.right()
        && this.right() + padding >= other.left()
        && this.bottom() - padding <= other.top()
        && this.top() + padding >= other.bottom();
  }

  public void forEachPoint(Consumer<Point> action) {
    for (int x = left(); x <= right(); x++) {
      for (int y = bottom(); y <= top(); y++) {
        action.accept(new Point(x, y));
      }
    }
  }
}
