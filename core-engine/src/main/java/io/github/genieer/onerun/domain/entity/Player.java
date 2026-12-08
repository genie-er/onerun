package io.github.genieer.onerun.domain.entity;

import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.model.Stats;

public class Player extends Entity {
  public Player(String name, Point position, Stats stats) {
    super(name, position, stats);
  }
}
