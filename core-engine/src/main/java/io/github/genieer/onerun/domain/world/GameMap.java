package io.github.genieer.onerun.domain.world;

import io.github.genieer.onerun.domain.model.Point;
import java.util.Arrays;
import java.util.Objects;

public class GameMap {
  private final int width;
  private final int height;
  private final Tile[][] tiles;

  public GameMap(int width, int height) {
    if (width <= 0 || height <= 0) {
      throw new IllegalArgumentException("Map dimensions must be positive");
    }
    this.width = width;
    this.height = height;
    this.tiles = new Tile[width][height];
    for (Tile[] column : tiles) {
      Arrays.fill(column, new Tile.Empty());
    }
  }

  public boolean isInBounds(Point point) {
    Objects.requireNonNull(point, "Point cannot be null");
    return point.x() >= 0 && point.x() < width && point.y() >= 0 && point.y() < height;
  }

  public Tile getTile(Point point) {
    if (!isInBounds(point)) {
      throw new IndexOutOfBoundsException("Point out of map bounds: " + point);
    }
    return tiles[point.x()][point.y()];
  }

  public void setTile(Point point, Tile tile) {
    Objects.requireNonNull(tile, "Tile cannot be null");
    if (!isInBounds(point)) {
      throw new IndexOutOfBoundsException("Point out of map bounds: " + point);
    }
    tiles[point.x()][point.y()] = tile;
  }

  public boolean isWalkable(Point point) {
    return isInBounds(point) && getTile(point).isWalkable();
  }

  public boolean isTransparent(Point point) {
    return isInBounds(point) && getTile(point).isTransparent();
  }

  public int width() {
    return width;
  }

  public int height() {
    return height;
  }
}
