package io.github.genieer.onerun.domain.model;

public record Point(int x, int y) {

  public Point translate(int dx, int dy) {
    return new Point(x + dx, y + dy);
  }

  public Point move(Direction direction) {
    return translate(direction.dx(), direction.dy());
  }

  public int manhattanDistanceTo(Point other) {
    return Math.abs(this.x - other.x) + Math.abs(this.y - other.y);
  }

  public double euclideanDistanceTo(Point other) {
    int dx = this.x - other.x;
    int dy = this.y - other.y;
    return Math.hypot(dx, dy);
  }

  public boolean isOrthogonallyAdjacentTo(Point other) {
    return manhattanDistanceTo(other) == 1;
  }
}
