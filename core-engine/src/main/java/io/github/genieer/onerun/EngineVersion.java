package io.github.genieer.onerun;

public record EngineVersion(String name, String version) {
  public static EngineVersion current() {
    return new EngineVersion("OneRun Core Engine", "0.1.0");
  }
}
