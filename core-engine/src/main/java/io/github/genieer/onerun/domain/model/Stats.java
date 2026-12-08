package io.github.genieer.onerun.domain.model;

public record Stats(int maxHp, int currentHp, int attack, int defense, int speed) {

  public Stats {
    if (maxHp <= 0) throw new IllegalArgumentException("maxHp must be positive");
    if (speed <= 0) throw new IllegalArgumentException("speed must be positive");
    currentHp = Math.clamp(currentHp, 0, maxHp);
  }

  public static Stats of(int maxHp, int attack, int defense, int speed) {
    return new Stats(maxHp, maxHp, attack, defense, speed);
  }

  public Stats withDamage(int rawDamage) {
    int actualDamage = Math.max(1, rawDamage - defense);
    return new Stats(maxHp, currentHp - actualDamage, attack, defense, speed);
  }

  public Stats withHeal(int amount) {
    if (amount < 0) throw new IllegalArgumentException("Heal amount cannot be negative");
    return new Stats(maxHp, currentHp + amount, attack, defense, speed);
  }

  public boolean isDead() {
    return currentHp <= 0;
  }
}
