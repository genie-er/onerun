package io.github.genieer.onerun.domain.entity;

import io.github.genieer.onerun.domain.model.Point;
import io.github.genieer.onerun.domain.model.Stats;
import java.util.Objects;
import java.util.UUID;

public abstract class Entity {
  private final UUID id;
  private final String name;
  private Point position;
  private Stats stats;
  private int energy;

  protected Entity(String name, Point position, Stats stats) {
    this.id = UUID.randomUUID();
    this.name = Objects.requireNonNull(name, "Name cannot be null");
    this.position = Objects.requireNonNull(position, "Position cannot be null");
    this.stats = Objects.requireNonNull(stats, "Stats cannot be null");
    this.energy = 0;
  }

  public void moveTo(Point newPosition) {
    this.position = Objects.requireNonNull(newPosition);
  }

  public void takeDamage(int rawDamage) {
    this.stats = this.stats.withDamage(rawDamage);
  }

  public void heal(int amount) {
    this.stats = this.stats.withHeal(amount);
  }

  public void addEnergy(int amount) {
    this.energy += amount;
  }

  public void consumeEnergy(int cost) {
    this.energy -= cost;
  }

  public boolean isAlive() {
    return !stats.isDead();
  }

  public UUID id() {
    return id;
  }

  public String name() {
    return name;
  }

  public Point position() {
    return position;
  }

  public Stats stats() {
    return stats;
  }

  public int energy() {
    return energy;
  }
}
