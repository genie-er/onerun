package io.github.genieer.onerun;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class EngineVersionTest {

  @Test
  void shouldReturnCurrentEngineVersion() {
    EngineVersion current = EngineVersion.current();

    assertThat(current.name()).isEqualTo("OneRun Core Engine");
    assertThat(current.version()).isNotBlank();
  }
}
