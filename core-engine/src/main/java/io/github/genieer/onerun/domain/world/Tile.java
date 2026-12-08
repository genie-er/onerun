package io.github.genieer.onerun.domain.world;

public sealed interface Tile permits Tile.Empty, Tile.Floor, Tile.Wall, Tile.Door, Tile.LevelExit {

  boolean isWalkable();

  boolean isTransparent();

  record Empty() implements Tile {
    @Override
    public boolean isWalkable() {
      return false;
    }

    @Override
    public boolean isTransparent() {
      return false;
    }
  }

  record Floor() implements Tile {
    @Override
    public boolean isWalkable() {
      return true;
    }

    @Override
    public boolean isTransparent() {
      return true;
    }
  }

  record Wall() implements Tile {
    @Override
    public boolean isWalkable() {
      return false;
    }

    @Override
    public boolean isTransparent() {
      return false;
    }
  }

  record Door(boolean isOpen) implements Tile {
    @Override
    public boolean isWalkable() {
      return isOpen;
    }

    @Override
    public boolean isTransparent() {
      return isOpen;
    }

    public Door open() {
      return new Door(true);
    }
  }

  record LevelExit() implements Tile {
    @Override
    public boolean isWalkable() {
      return true;
    }

    @Override
    public boolean isTransparent() {
      return true;
    }
  }
}
