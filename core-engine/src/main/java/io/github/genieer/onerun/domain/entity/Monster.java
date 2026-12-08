package io.github.genieer.onerun.domain.entity;

import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.model.Stats;

public class Monster extends Entity {
  private final String archetypeId; // Например: "goblin", "skeleton" для маппинга спрайтов и JSON

  public Monster(String archetypeId, String name, Point position, Stats stats) {
    super(name, position, stats);
    this.archetypeId = archetypeId;
  }

  public String archetypeId() {
    return archetypeId;
  }
}
